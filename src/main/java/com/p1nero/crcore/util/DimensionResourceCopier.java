package com.p1nero.crcore.util;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.worldgen.CRDimensions;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.fml.loading.FMLEnvironment;

public final class DimensionResourceCopier {
    public static void copyDimensionToSaves(MinecraftServer server) {
        Path presets = FMLPaths.CONFIGDIR.get().resolve(CRCoreMod.MOD_ID).resolve("dim_presets");
        if (!FMLEnvironment.production && !Files.isDirectory(presets)) {
            presets = FMLPaths.GAMEDIR.get().resolve("../modpack_override/config/cr_core/dim_presets").normalize();
        }
        Path root = server.getWorldPath(LevelResource.ROOT).normalize();
        for (String name : CRDimensions.PRESETS) {
            try {
                if (DimensionPresetSync.install(presets.resolve(name), root, name)) {
                    CRCoreMod.LOGGER.info("Installed dimension preset {} in {}", name, root);
                }
            } catch (IOException failure) {
                throw new IllegalStateException("Failed to install dimension preset " + presets.resolve(name), failure);
            }
        }
    }
}
