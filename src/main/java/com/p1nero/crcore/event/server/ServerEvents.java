package com.p1nero.crcore.event.server;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.util.DimensionResourceCopier;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.crcore.world.data.CRMainLevelSaveData;
import com.p1nero.crcore.worldgen.CRDimensions;
import java.util.Random;
import net.blay09.mods.waystones.block.ModBlocks;
import net.blay09.mods.waystones.block.WaystoneBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID)
public class ServerEvents {
    /**
     * 默认出生在主城特定位置
     */
    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.CreateSpawnPosition e) {
        if (e.getLevel() instanceof ServerLevel serverLevel && serverLevel.dimension() == CRDimensions.SANCTUM_LEVEL_KEY) {
            serverLevel.setDefaultSpawnPos(new BlockPos(WorldUtils.START_POS), 1.0F);
            e.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLevelLoad(LevelEvent.Load event) {
        if(event.getLevel() instanceof ServerLevel serverLevel && serverLevel.dimension() == CRDimensions.SANCTUM_LEVEL_KEY) {
            //懒得重新搞地图了
            CRMainLevelSaveData crMainLevelSaveData = CRMainLevelSaveData.get(serverLevel);
            if(!crMainLevelSaveData.isNPCPlaced()) {
                CREntities.FERRY_GIRL.get().spawn(serverLevel, new BlockPos(WorldUtils.FERRY_GIRL_POS), MobSpawnType.SPAWNER);
                CREntities.CHRONOS_SOL.get().spawn(serverLevel, new BlockPos(WorldUtils.CHRONOS_SOL_BLOCK_POS), MobSpawnType.SPAWNER);
                CREntities.AINE.get().spawn(serverLevel, new BlockPos(WorldUtils.AINE_POS), MobSpawnType.SPAWNER);
                CREntities.ORNN.get().spawn(serverLevel, new BlockPos(WorldUtils.ORNN_POS), MobSpawnType.SPAWNER);
                CREntities.TUTORIAL_HUMANOID.get().spawn(serverLevel, new BlockPos(WorldUtils.GOLEM_CENTER_POS_VEC3I).above(5), MobSpawnType.SPAWNER);
                serverLevel.setBlock(new BlockPos(WorldUtils.FERRY_GIRL_PORTAL_POS), ModBlocks.waystone.defaultBlockState(), 3);
                serverLevel.setBlock(new BlockPos(WorldUtils.FERRY_GIRL_PORTAL_POS).above(), ModBlocks.waystone.defaultBlockState().setValue(WaystoneBlock.HALF, DoubleBlockHalf.UPPER), 3);
                tryHandleLight(serverLevel);
                crMainLevelSaveData.setNPCPlaced(true);
            }
        }
    }

    private static void tryHandleLight(ServerLevel level) {
        int minX = -204;
        int maxX = -40;
        int minZ = -208;
        int maxZ = -174;
        Random random = new Random();
        random.setSeed(level.getSeed());
        for(int y = 79; y < 82; y++) {
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState state = level.getBlockState(pos);
                    if(state.is(Blocks.LIGHT)){
                        if(random.nextFloat() < 0.99) {
                            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                        }
                    }
                }
            }
        }
    }

//    @SubscribeEvent
//    public static void onServerStarted(ServerStartedEvent event) {
//        event.getServer().registryAccess().registryOrThrow(Registries.STRUCTURE_SET).keySet().forEach(System.out::println);
//    }

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        DimensionResourceCopier.copyDimensionToSaves(event.getServer());
    }
}
