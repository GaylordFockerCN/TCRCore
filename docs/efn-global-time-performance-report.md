# EpicFight Nightfall global time replacement performance report

## Suggested issue title

`Global Util.getMillis() override causes server scheduler polling overhead and misleading TPS`

## Environment

- Minecraft: 1.20.1
- Forge: 47.4.4
- EpicFight Nightfall (EFN): 3.4.0
- KillCam: 1.0.3
- Java: Oracle JDK 17.0.16, aarch64
- Operating system: macOS 26.5.2
- Spark: 1.10.53, 4 ms sampling interval
- Profile: <https://spark.lucko.me/3QIsF9mJ7h>
- Profile duration: 17.652 s

## Summary

EFN injects into Minecraft's global monotonic clock, `Util.getMillis()`, and replaces its return value with a clock maintained by a separate scheduled executor. After the updater has run once, the replacement remains active even at the normal `PERCENT = 20` speed because `millisF > 0` remains true.

This changes the clock used by the integrated server scheduler and every other Minecraft or mod subsystem that calls `Util.getMillis()`. In the supplied profile, EFN's injected clock handler accounts for 2.356 s inclusive and approximately 2.032 s self time on the server thread. Server game work itself is healthy, with a 3.30 ms median MSPT and 6.40 ms p95 MSPT, while reported TPS is about 12.03. The low TPS is therefore primarily consistent with a deliberately slowed/replaced scheduling clock rather than an overloaded server tick.

The defect is not that the updater thread consumes several seconds of CPU. Most samples attributed to `EFN-Tick-Updater-Thread` are parked in native condition waits; the updater lambda itself accounts for only about 4 ms. The expensive behavior is the server thread repeatedly consulting a coarse, externally updated virtual clock from its wait/poll loop.

## Implementation evidence

The following behavior was verified from the production file `EpicFight Nightfall-3.4.0.jar`.

`com.hm.efn.mixin.UtilMixin` is registered as a common Mixin and injects a cancellable handler at the head of `Util.getMillis()`:

```java
private static void efn$modifyTime(CallbackInfoReturnable<Long> cir) {
    if (TickChange.PERCENT != 20.0F || TickChange.millisF > 0.0D) {
        cir.setReturnValue(TickChange.millis);
    }
}
```

`com.hm.efn.event.TickChange` owns three global volatile fields and a dedicated executor:

```java
public static volatile float PERCENT = 20.0F;
public static volatile double millisF = 0.0D;
public static volatile long millis = 0L;

service.scheduleAtFixedRate(TickChange::update, 1L, 1L, TimeUnit.MILLISECONDS);

private static void update() {
    float scale = PERCENT / 20.0F;
    millisF += scale;
    millis = (long) millisF;
}
```

There are two important consequences:

1. `millisF` is never reset when normal speed is restored. Once it becomes positive, `UtilMixin` keeps replacing `Util.getMillis()` permanently, including while `PERCENT == 20`.
2. Scheduled executors do not provide a precise 1 ms hardware clock. Delays, coalescing, JVM scheduling, and system load alter how often `update()` actually runs. The resulting value is stepwise and its rate depends on executor scheduling rather than elapsed monotonic time.

Vanilla `Util.getMillis()` is derived directly from a monotonic nanosecond source:

```java
public static long getMillis() {
    return getNanos() / 1_000_000L;
}
```

The server uses that clock for tick deadlines and task polling:

```java
private boolean haveTime() {
    return runningTask()
        || Util.getMillis() < (mayHaveDelayedTasks
            ? delayedTasksMaxNextTickTime
            : nextTickTime);
}

protected void waitUntilNextTick() {
    runAllTasks();
    managedBlock(() -> !haveTime());
}
```

Replacing `Util.getMillis()` therefore changes infrastructure timing, not only EFN animation timing.

## Spark evidence

The profile metadata reports:

| Metric | Value |
| --- | ---: |
| Profile duration | 17.652 s |
| Render-thread sampled activity | 11.780 s |
| Server-thread sampled activity | 12.928 s |
| Last-minute TPS | 12.03 |
| Last-minute mean MSPT | 3.72 ms |
| Last-minute median MSPT | 3.30 ms |
| Last-minute p95 MSPT | 6.40 ms |

Two server-thread occurrences of `net.minecraft.Util.handler$...$efn$modifyTime` have these inclusive times:

| Occurrence | Inclusive | Direct children | Estimated self |
| --- | ---: | ---: | ---: |
| Server scheduler path 1 | 212 ms | 176 ms | 36 ms |
| Server scheduler path 2 | 2,144 ms | 148 ms | 1,996 ms |
| Total | 2,356 ms | 324 ms | 2,032 ms |

The representative deobfuscated call path is:

```text
MinecraftServer.runServer / waitUntilNextTick / pollTaskInternal
  -> MinecraftServer.haveTime
    -> Util.getMillis
      -> EFN UtilMixin.efn$modifyTime
```

Approximately 2.032 s of self time is about 15.7% of the server thread's 12.928 s sampled activity. This is large for a handler that only reads volatile fields and returns a `long`, and is consistent with the handler being reached at very high frequency from the scheduler loop.

MSPT measures the duration of work performed inside a server tick. It does not by itself show the wall-clock delay introduced between ticks. A server can consequently show healthy MSPT but low TPS when the clock used to determine the next tick deadline advances slowly. That is what this profile indicates.

## KillCam interaction

KillCam 1.0.3 contains an almost identical `TickChange` executor and `UtilMixin`. Its handler first checks `KillCamCompatManager.isEfnInstalled`, so the supplied environment does not currently apply two return-value overrides at the same time when EFN is present.

However, Spark confirms that `KillCam-Tick-Updater-Thread` still exists. Its updater lambda accounts for only about 4 ms and is not a meaningful CPU hotspot, but maintaining two implementations of a global virtual clock creates an integration risk. Any redesign should define one explicit time-control API or make KillCam delegate to EFN when EFN is installed.

## Recommended fix

### 1. Do not override `Util.getMillis()` globally

Remove `UtilMixin` and expose a clock owned by EFN. Camera, animation, particles, and other visual effects that require slowed time should call that clock explicitly. Minecraft server scheduling, networking, timeouts, resource reloads, and unrelated mods must continue using the real monotonic clock.

### 2. Calculate virtual time from elapsed monotonic time

A virtual clock does not require a 1 ms updater thread. It can calculate the current value on demand:

```java
public final class EFNClock {
    private static long realBaseNanos = System.nanoTime();
    private static double virtualBaseNanos;
    private static double scale = 1.0D;

    public static synchronized void setScale(double newScale) {
        virtualBaseNanos = nowNanos();
        realBaseNanos = System.nanoTime();
        scale = newScale;
    }

    public static synchronized double nowNanos() {
        return virtualBaseNanos
            + (System.nanoTime() - realBaseNanos) * scale;
    }
}
```

Production code may use an immutable snapshot or another thread-safe representation to avoid synchronization on render-hot paths. The essential properties are that elapsed real time is measured with `System.nanoTime()`, scale transitions preserve continuity, and no scheduled executor approximates the clock.

### 3. Separate visual slow motion from server tick rate

If the intended effect is only cinematic slow motion, keep the server at 20 TPS and scale EFN animation/camera/VFX progress.

If gameplay and world simulation must also slow down, change the server tick deadline through a narrowly scoped tick-rate controller. Do not alter the global utility clock. The controller should explicitly own its target tick interval, keep overload detection and task/network timeouts on real monotonic time, and synchronize the chosen rate to clients.

### 4. Coordinate with KillCam

Keep KillCam's existing EFN guard while migrating, then replace duplicated global-clock logic with a shared or delegated time-scale API. The compatibility path should ensure exactly one owner controls gameplay time and that neither mod changes `Util.getMillis()`.

## Verification plan

1. Record a 60-120 second Spark profile at normal speed with no cinematic effect active.
2. Confirm there is no EFN or KillCam handler below `Util.getMillis()` on the server thread.
3. Confirm the updater threads no longer exist, or remain fully inactive during normal play.
4. Compare TPS and MSPT before and after the change. At normal speed, TPS should remain near 20 when MSPT is below 50 ms.
5. Activate each EFN slow-motion effect and verify animation, camera, particles, cooldowns, networking, and server task execution independently.
6. Repeat with KillCam installed and removed.
7. Test integrated server and dedicated server separately, including multiple clients with different latency.

## Conclusion

The profile and production bytecode identify EFN's global `Util.getMillis()` replacement as the owner of the server scheduler timing distortion. The low reported TPS is not explained by server tick workload, and the scheduled updater thread itself is not the CPU hotspot. The appropriate upstream correction is to scope virtual time to the systems that need it and leave Minecraft's global monotonic scheduling clock untouched.
