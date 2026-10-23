package com.p1nero.crcore.capability.player;

import com.p1nero.crcore.CRCoreMod;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID)
public class CRCapabilityProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<CRPlayer> CR_PLAYER = CapabilityManager.get(new CapabilityToken<>() {});

    private final Player original;

    private CRPlayer crPlayer = null;

    public static CRPlayer EMPTY = new CRPlayer(null);

    private LazyOptional<CRPlayer> optional = LazyOptional.of(this::createCRPlayer);
    private boolean optionalInvalidated;

    public CRCapabilityProvider(Player player) {
        original = player;
    }

    public void invalidate() {
        optionalInvalidated = true;
        optional.invalidate();
    }

    private LazyOptional<CRPlayer> getOptional() {
        if (optionalInvalidated) {
            optional = LazyOptional.of(this::createCRPlayer);
            optionalInvalidated = false;
        }
        return optional;
    }

    private CRPlayer createCRPlayer() {
        if(this.crPlayer == null){
            this.crPlayer = new CRPlayer(original);
        }

        return this.crPlayer;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction direction) {
        if(capability == CR_PLAYER){
            return getOptional().cast();
        }

        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        createCRPlayer().saveNBTData(tag);
        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        createCRPlayer().loadNBTData(tag);
    }

    @SubscribeEvent
    public static void attachEntityCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player player) {
            if(!player.getCapability(CRCapabilityProvider.CR_PLAYER).isPresent()){
                CRCapabilityProvider provider = new CRCapabilityProvider(player);
                event.addCapability(ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, "cr_player"), provider);
                event.addListener(provider::invalidate);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event) {
        if (!event.isWasDeath()) {
            return;
        }

        event.getOriginal().reviveCaps();
        try {
            event.getOriginal().getCapability(CRCapabilityProvider.CR_PLAYER).ifPresent(oldStore -> {
                event.getEntity().getCapability(CRCapabilityProvider.CR_PLAYER).ifPresent(newStore -> {
                    newStore.copyFrom(oldStore);
                    if(event.getEntity() instanceof ServerPlayer serverPlayer) {
                        newStore.updateHealth(serverPlayer, false, 0);
                        newStore.syncToClient(serverPlayer);
                    }
                });
            });
        } finally {
            event.getOriginal().invalidateCaps();
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if(event.phase.equals(TickEvent.Phase.END)) {
            getCRPlayer(event.player).tick(event.player);
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(CRPlayer.class);
    }

    public static CRPlayer getCRPlayer(Player player) {
        if(player == null) {
            return EMPTY;
        }
        return player.getCapability(CRCapabilityProvider.CR_PLAYER).orElse(EMPTY);
    }

    /**
     * 返回轮回次数，保持血量，能否装备徽章不变
     */
    public static int clearPlayerData(ServerPlayer serverPlayer) {
        CRPlayer crPlayer = getCRPlayer(serverPlayer);
        int newSardine = crPlayer.getSardine() + 1;
        double healthAdder = crPlayer.getHealthAdder();
        boolean oldBossRushFinished = PlayerDataManager.bossRushFinished.get(serverPlayer);
        boolean isAllEyeKilled = PlayerDataManager.isAllEyeKilled.get(serverPlayer);
        boolean oldIsAllHumanoidKilled = PlayerDataManager.isAllHumanoidKilled.get(serverPlayer);
        crPlayer.clear();
        crPlayer.setSardine(newSardine);
        crPlayer.setHealthAdder(healthAdder);
        PlayerDataManager.bossRushFinished.put(serverPlayer, oldBossRushFinished);
        PlayerDataManager.isAllEyeKilled.put(serverPlayer, isAllEyeKilled);
        PlayerDataManager.isAllHumanoidKilled.put(serverPlayer, oldIsAllHumanoidKilled);
        syncPlayerDataToClient(serverPlayer);
        return newSardine;
    }

    public static void syncPlayerDataToClient(ServerPlayer serverPlayer) {
        getCRPlayer(serverPlayer).syncToClient(serverPlayer);
    }

}
