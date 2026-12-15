# LocalPlayer memory leak in Epic Fight client lifecycle

## Suggested issue title

`LocalPlayerPatch instances leak after respawn/dimension change and logout through cloth simulation tracking and ControlEngine`

## Environment

- Minecraft: 1.20.1
- Forge: 47.4.4
- Epic Fight: 20.14.17
- AllTheLeaks: 1.1.1+1.20.1-forge
- Java: 17
- Reproduced in singleplayer

## Summary

Epic Fight retains obsolete `LocalPlayer` instances after player cloning and after leaving a world. Live heap dumps show two independent strong-reference paths owned by Epic Fight:

1. Every obsolete `LocalPlayerPatch` created by a client player clone remains in `SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS`.
2. The last player and patch remain in `ControlEngine.player` and `ControlEngine.playerPatch` after logout.

This causes the number of retained `LocalPlayer` instances to grow with deaths and dimension changes. Returning to the title screen does not release the final player either.

A second reproduction also showed why removing the old patch only once from a low-priority `ClientPlayerNetworkEvent.Clone` listener is insufficient: an asynchronous EpicSkins response can register that same obsolete patch again after the clone listener has already removed it.

## Reproduction

1. Start a singleplayer world.
2. Die and respawn several times, or perform dimension changes that cause `ClientPlayerNetworkEvent.Clone`.
3. Return to the title screen.
4. Force a full GC. For example, use `/atl force_refresh` before leaving and/or `jcmd <pid> GC.class_histogram` after leaving.
5. Inspect retained `LocalPlayer` instances in a live heap dump.

The observed event and leak counts from one longer test were:

```text
World join: 1
Client Level Updates: 4
Client Player Logout: 1
Client Player Clone: 6
Server Player Clone: 5

LocalPlayer (minecraft): 6
ClientLevel (minecraft): 2
```

A separate heap-dump reproduction retained five `LocalPlayer` objects while only one `ClientLevel` existed. Four players were obsolete clone instances and one was the player from the world that had just been closed.

## Heap dump evidence

All four obsolete clone instances had the same nearest path to a GC root:

```text
SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS  (static ArrayList)
  -> Object[] element
  -> LocalPlayerPatch
  -> EntityPatch.original
  -> LocalPlayer
```

Representative path reported by the heap analyzer:

```text
net.minecraft.client.player.LocalPlayer
  <- yesman.epicfight.world.capabilities.entitypatch.EntityPatch.original
yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch
  <- java.util.ArrayList.elementData[index]
yesman.epicfight.api.client.model.SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS
  <- static GC root
```

The remaining player had this path after the title screen was already open:

```text
ControlEngine.player
  -> LocalPlayer

ControlEngine.playerPatch
  -> LocalPlayerPatch
  -> EntityPatch.original
  -> LocalPlayer
```

`ControlEngine` itself is retained by the static `ControlEngine.Events.controlEngine` reference, so its player fields must be cleared explicitly when the client disconnects.

### Evidence after applying clone/logout cleanup

The downstream clone and logout cleanup was deployed and the reproduction was repeated. After returning to the title screen and forcing a full GC, the heap contained:

```text
LocalPlayer: 6
LocalPlayerPatch: 6
ClientLevel: 4
```

Four obsolete players still had `SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS` as their nearest GC root. This proves that the clone listener did execute but was not the final writer to the list. `EpicSkins.initEpicSkins(...)` captures each patch in an asynchronous web-server callback, and both its default-cape path and remote-mesh completion path can add the captured patch later.

One further player was retained independently by Mowzie's Mobs:

```text
GeckoFirstPersonRenderer.GECKO_PLAYER_FIRST_PERSON
  -> GeckoPlayer.player
  -> LocalPlayer
```

That root is a separate Mowzie's Mobs lifecycle bug and is not attributed to Epic Fight. The sixth `LocalPlayer` was an entity in one of the `ClientLevel` instances already retained through the Epic Fight root, not another independent static root.

## Why Epic Fight is the retaining owner

The heap paths go directly from Epic Fight static/global client state to Epic Fight patch objects and then to the Minecraft player. No TCRCore object, capability, event object, or old `ClientLevel` occurs between the GC root and these players.

The clone leak originates from the following lifecycle imbalance:

- `EpicSkins.initDefaultCape(AbstractClientPlayerPatch<?>)` unconditionally adds the patch to `SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS`.
- `EpicSkins.initEpicSkins(...)` captures the patch in the web-server response callback. That callback can invoke `initDefaultCape(...)`, or enqueue a remote-mesh callback that adds the patch directly.
- A client respawn creates a new `LocalPlayerPatch` and registers it for cloth simulation.
- `ClientEvents.clientRespawnEvent(...)` transfers state and calls `ControlEngine.setPlayerPatch(newPatch)`, but it does not unregister `oldPatch` from the cloth tracking list.
- Even if another mod unregisters `oldPatch` from the clone event, a pending EpicSkins callback can register it again afterward without checking whether it still belongs to `Minecraft.player`.
- The tracking list is a static, strongly referenced `ArrayList`, so the old patch and its `EntityPatch.original` player cannot be collected.

Epic Fight does prune invalid simulation subjects in the model/layer reload path, but that event is not a player lifecycle event and normally does not run after every death or dimension change. It therefore cannot provide timely cleanup for cloned players.

The logout leak is separate:

- `ClientEvents.clientLogoutEvent(...)` clears item/entity registries, render state, and fracture block state.
- It does not clear `ClientEngine.getInstance().controlEngine.player` or `playerPatch`.
- `ControlEngine` has `setPlayerPatch(...)`, but that method dereferences the argument and cannot be called with `null`.

## Why capability invalidation does not fix it

Calling `oldPlayer.invalidateCaps()` or invalidating Epic Fight capability `LazyOptional` objects does not remove either GC root described above.

The cloth tracking list directly contains the resolved `LocalPlayerPatch`, independent of the player's capability dispatcher. `ControlEngine` also directly stores the player and patch. Invalidating a capability only prevents future capability lookups; it does not remove objects already stored in these Epic Fight collections and fields.

In Forge 1.20.1, `LazyOptional.invalidate()` also does not null its supplier or resolved value. It changes validity and notifies/clears listeners. It should not be treated as a replacement for unregistering an object from an owning collection.

## Recommended upstream fix

The most robust fix is to give cloth simulation subjects a symmetric registration lifecycle and to clear `ControlEngine` on logout.

### 1. Unregister obsolete simulation subjects

Add an explicit API instead of allowing callers to mutate the public list directly:

```java
public interface SoftBodyTranslatable extends SimulationProvider<...> {
    List<ClothSimulatable> TRACKING_SIMULATION_SUBJECTS = Lists.newArrayList();

    static void registerSimulationSubject(ClothSimulatable subject) {
        if (!TRACKING_SIMULATION_SUBJECTS.contains(subject)) {
            TRACKING_SIMULATION_SUBJECTS.add(subject);
        }
    }

    static void unregisterSimulationSubject(ClothSimulatable subject) {
        TRACKING_SIMULATION_SUBJECTS.removeIf(tracked -> tracked == subject);
    }
}
```

Use `registerSimulationSubject(...)` from `EpicSkins`, then unregister the old patch during a client clone after all state has been copied:

```java
public static void clientRespawnEvent(ClientPlayerNetworkEvent.Clone event) {
    LocalPlayerPatch oldPatch = EpicFightCapabilities.getEntityPatch(
        event.getOldPlayer(), LocalPlayerPatch.class
    );
    LocalPlayerPatch newPatch = EpicFightCapabilities.getEntityPatch(
        event.getNewPlayer(), LocalPlayerPatch.class
    );

    // Existing state-copy and ControlEngine update logic...

    if (oldPatch != null) {
        SoftBodyTranslatable.unregisterSimulationSubject(oldPatch);
    }
}
```

Identity removal is intentional. The lifecycle operation must remove exactly the obsolete patch and must not depend on a future `equals()` implementation.

The registration performed by asynchronous cosmetic callbacks must also be marshalled to the Minecraft client thread and revalidate the captured patch immediately before registration:

```java
Minecraft.getInstance().execute(() -> {
    if (playerpatch instanceof LocalPlayerPatch localPatch
        && localPatch.getOriginal() != Minecraft.getInstance().player) {
        return;
    }

    SoftBodyTranslatable.registerSimulationSubject(playerpatch);
    // Initialize the cloth simulator and EpicSkins information here.
});
```

The identity check is required in addition to `invalid()`. A clone event and an asynchronous callback can be ordered such that the patch is obsolete even though the old player has not yet reached a state for which `invalid()` reliably returns `true`.

It would also be useful to remove invalid or obsolete subjects from a regular client lifecycle event, or from `EntityLeaveLevelEvent`, so delayed cosmetic callbacks cannot cause the same leak:

```java
LocalPlayer currentPlayer = Minecraft.getInstance().player;
SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS.removeIf(subject ->
    subject.invalid()
        || subject instanceof LocalPlayerPatch patch
        && patch.getOriginal() != currentPlayer
);
```

All accesses to `TRACKING_SIMULATION_SUBJECTS` should occur on the client thread. In 20.14.17 the default-cape path can be reached from the native web response callback, while the field is a plain `ArrayList`; mutating it from that callback also creates a data race with rendering and cleanup.

This periodic/leave-level cleanup should be a fallback. Explicit unregistering and validation at registration remain preferable because `ClientPlayerNetworkEvent.Clone` fires before the old player is marked removed, so `oldPatch.invalid()` can still be false during the clone callback.

### 2. Clear ControlEngine on logout

Provide a null-safe cleanup method:

```java
public void clearPlayerPatch() {
    this.player = null;
    this.playerPatch = null;
    this.packets.clear();
    this.reservedKey = null;
    this.reservedOrHoldingSkillSlot = null;
    this.currentHoldingKey = null;
}
```

Call it from the Epic Fight logout event:

```java
public static void clientLogoutEvent(ClientPlayerNetworkEvent.LoggingOut event) {
    // Existing cleanup...
    ClientEngine.getInstance().controlEngine.clearPlayerPatch();
}
```

Clearing input reservation fields is included because these fields are session state. The heap dump specifically proves that clearing `player` and `playerPatch` is required; clearing the remaining session fields is defensive lifecycle cleanup.

### 3. Clean the current patch on logout

Before clearing `ControlEngine`, unregister its current patch from cloth simulation as well:

```java
LocalPlayerPatch patch = ClientEngine.getInstance().controlEngine.getPlayerPatch();
if (patch != null) {
    SoftBodyTranslatable.unregisterSimulationSubject(patch);
}
ClientEngine.getInstance().controlEngine.clearPlayerPatch();
```

## Temporary downstream workaround

The original downstream workaround removed the old patch at the lowest Forge event priority so Epic Fight and addons could finish copying data first. The second heap dump proved that this alone is race-prone because a cosmetic callback can add it again later.

The effective workaround validates tracked local-player patches from the client tick:

```java
@SubscribeEvent
public static void onClientTick(TickEvent.ClientTickEvent event) {
    if (event.phase == TickEvent.Phase.END) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer currentPlayer = minecraft.player;
        if (currentPlayer == null && minecraft.level != null) {
            return;
        }

        try {
            SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS.removeIf(subject ->
                subject instanceof LocalPlayerPatch patch
                    && patch.getOriginal() != currentPlayer
            );
        } catch (ConcurrentModificationException ignored) {
            // An EpicSkins callback modified the list; retry next tick.
        }
    }
}
```

The level check avoids removing a newly constructed patch during the brief player handoff inside a world transition. Catching `ConcurrentModificationException` is only a defensive downstream measure around Epic Fight's plain `ArrayList`; the upstream fix should instead marshal every mutation to the client thread.

The direct clone cleanup is still useful for prompt release, while the tick validation closes the delayed-registration race. Because `ControlEngine` has no public clear method in 20.14.17, the downstream workaround must currently use a mixin/accessor to null `player` and `playerPatch` on `ClientPlayerNetworkEvent.LoggingOut`. This is not an ideal public integration point, which is why an upstream cleanup method is recommended.

## Expected result after the fix

After repeated deaths and dimension changes followed by a full GC:

- While inside a world: exactly one `LocalPlayer` and one current `LocalPlayerPatch` should remain.
- After returning to the title screen: no `LocalPlayer` or `LocalPlayerPatch` from that session should remain.
- Repeating the reproduction should not increase retained player counts.

## Notes

- The server-side `ServerPlayer` leak was investigated separately and is not part of this report.
- Mowzie's Mobs also retained one player through `GeckoFirstPersonRenderer.GECKO_PLAYER_FIRST_PERSON`; it is a separate root and is not evidence against Epic Fight.
- The heap dump used for this analysis was a live-object HPROF generated after an explicit full GC.
- The dump was approximately 2.1 GB and was deleted after extracting the root paths because it contained the full process heap.
