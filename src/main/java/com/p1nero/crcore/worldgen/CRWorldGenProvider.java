package com.p1nero.crcore.worldgen;

import com.p1nero.crcore.CRCoreMod;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;

public class CRWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.NOISE_SETTINGS, CRNoiseSettings::bootstrap)
            .add(Registries.BIOME, CRBiomes::boostrap)
            .add(Registries.DIMENSION_TYPE, CRDimensions::bootstrapType)
            .add(Registries.LEVEL_STEM, CRDimensions::bootstrapStem);

    public CRWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(CRCoreMod.MOD_ID));
    }
}
