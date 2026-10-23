package com.p1nero.crcore.event.server;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.util.DimensionResourceCopier;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.crcore.world.data.CRMainLevelSaveData;
import com.p1nero.crcore.worldgen.CRDimensions;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Random;
import java.util.stream.Stream;
import net.blay09.mods.waystones.block.ModBlocks;
import net.blay09.mods.waystones.block.WaystoneBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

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
//        copyDuelDirectory(event.getServer());
        DimensionResourceCopier.copyDimensionToSaves(event.getServer());
    }

    public static void copyDuelDirectory(MinecraftServer server) {
        Path gameDir = FMLPaths.GAMEDIR.get();
        Path sourceDir = gameDir.resolve("mainland");
        Path savesDir = gameDir.resolve("saves");

        if (!Files.isDirectory(sourceDir)) {
            System.err.println("源目录不存在: " + sourceDir);
            return;
        }

        if(server.isDedicatedServer()) {
            copyToDimensions(gameDir.resolve(server.getWorldData().getLevelName()), sourceDir);
        } else {
            try (Stream<Path> saveFolders = Files.list(savesDir)) {
                saveFolders.filter(Files::isDirectory)
                        .forEach(saveFolder -> copyToDimensions(saveFolder, sourceDir));
            } catch (IOException e) {
                CRCoreMod.LOGGER.error("TCR: Failed to copy dimension!", e);
            }
        }
    }

    private static void copyToDimensions(Path saveFolder, Path sourceDir) {
        Path markDir = saveFolder.resolve("mark");

        // 若已处理，则跳过
        if (Files.exists(markDir)) {
            return;
        }

        try {
            // 递归复制目录
            copyDirectoryRecursive(sourceDir, saveFolder);
            // 标记存在
            Files.createDirectories(markDir);
        } catch (IOException e) {
            CRCoreMod.LOGGER.error("TCR: Failed to copy dimension! 复制到 {} 失败！", markDir, e);
        }
    }

    private static void copyDirectoryRecursive(Path source, Path target) throws IOException {
        Files.walkFileTree(source, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Path relativePath = source.relativize(dir);
                Path destPath = target.resolve(relativePath);
                Files.createDirectories(destPath); // 创建目标目录
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Path destFile = target.resolve(source.relativize(file));
                Files.copy(file, destFile, StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }
        });
    }
}
