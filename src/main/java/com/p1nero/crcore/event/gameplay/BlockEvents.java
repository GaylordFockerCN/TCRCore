package com.p1nero.crcore.event.gameplay;

import com.brass_amber.ba_bt.block.block.BTSpawnerBlock;
import com.brass_amber.ba_bt.init.BTItems;
import com.github.L_Ender.cataclysm.init.ModBlocks;
import com.p1nero.cataclysm_dimension.worldgen.CataclysmDimensions;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.util.ItemUtils;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.crcore.world.data.CRDimSaveData;
import net.mehvahdjukaar.supplementaries.common.block.blocks.BookPileBlock;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.violetmoon.quark.content.mobs.entity.Forgotten;
import org.violetmoon.quark.content.mobs.module.ForgottenModule;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID)
public class BlockEvents {
    @SubscribeEvent
    public static void onBreakBlock(BlockEvent.BreakEvent event) {
        if(event.getPlayer() == null || event.getPlayer().isCreative()) {
            return;
        }
        if(event.getPlayer().level() instanceof ServerLevel serverLevel) {
            //主城不可破坏，除了书堆= =
            if(WorldUtils.inMainLand(event.getPlayer()) || WorldUtils.inReal(event.getPlayer())) {
                if(event.getState().getBlock() instanceof BookPileBlock) {
                    return;
                }
                event.setCanceled(true);
            }
            //不可破坏神像
            if(event.getState().is(ModBlocks.GODDESS_STATUE.get()) && WorldUtils.inMainLand(event.getPlayer())) {
                EntityType.LIGHTNING_BOLT.spawn(serverLevel, event.getPos(), MobSpawnType.MOB_SUMMONED);
                event.setCanceled(true);
                return;
            }
            if(CataclysmDimensions.LEVELS.contains(event.getPlayer().level().dimension())) {
                if(!CRDimSaveData.get(serverLevel).isBossKilled()) {
                    event.getPlayer().displayClientMessage(CRCoreMod.getInfo("dim_block_no_interact_no_drop"), true);
                    event.setCanceled(true);
                    serverLevel.destroyBlock(event.getPos(), false);
                }
                return;
            }
            //在呱呱村庄打爆紫水晶块概率出遗忘者
            if(WorldUtils.isInStructure(event.getPlayer(), WorldUtils.RIBBIT_VILLAGE) && serverLevel.isDay()){
                if(event.getState().is(Blocks.AMETHYST_BLOCK)) {
                    if(serverLevel.random.nextInt(serverLevel.isDay() ? 5 : 100) == 1) {
                        Forgotten forgotten = ForgottenModule.forgottenType.spawn(serverLevel, event.getPos(), MobSpawnType.SPAWNER);
                        if(forgotten != null) {
                            forgotten.setTarget(event.getPlayer());
                            forgotten.setGlowingTag(true);
                        }
                    }
                }
            }

            //挖刷怪笼直接得钥匙，防止坏掉
            if(event.getState().getBlock() instanceof BTSpawnerBlock) {
                if(WorldUtils.isInStructure(serverLevel, event.getPos().getCenter(), WorldUtils.LAND_GOLEM)) {
                    ItemUtils.addItemEntity(serverLevel, event.getPos(), BTItems.LAND_MONOLITH_KEY.get().getDefaultInstance());
                }
                if(WorldUtils.isInStructure(serverLevel, event.getPos().getCenter(), WorldUtils.OCEAN_GOLEM)) {
                    ItemUtils.addItemEntity(serverLevel, event.getPos(), BTItems.OCEAN_MONOLITH_KEY.get().getDefaultInstance());
                }
                if(WorldUtils.isInStructure(serverLevel, event.getPos().getCenter(), WorldUtils.CORE_GOLEM)) {
                    ItemUtils.addItemEntity(serverLevel, event.getPos(), BTItems.CORE_MONOLITH_KEY.get().getDefaultInstance());
                }
            }

        }
    }

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if(event.getEntity() instanceof Player player && player.isCreative()) {
            return;
        }
        if(event.getEntity() != null) {
            //主城保护，除了书堆= =
            if(WorldUtils.inMainLand(event.getEntity()) || WorldUtils.inReal(event.getEntity())) {
                if(event.getState().getBlock() instanceof BookPileBlock) {
                    return;
                }
                event.setCanceled(true);
                if(event.getEntity() instanceof Player player) {
                    player.containerMenu.broadcastFullState();
                }
            }
            //幻境禁止摆放
            if(event.getEntity().level() instanceof ServerLevel serverLevel) {
                if(CataclysmDimensions.LEVELS.contains(serverLevel.dimension())) {
                    if(!CRDimSaveData.get(serverLevel).isBossKilled()) {
                        event.setCanceled(true);
                    }
                }
            }
        }
    }

}
