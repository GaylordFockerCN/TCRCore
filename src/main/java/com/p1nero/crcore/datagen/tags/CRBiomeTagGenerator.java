package com.p1nero.crcore.datagen.tags;

import com.p1nero.crcore.CRCoreMod;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

public class CRBiomeTagGenerator extends BiomeTagsProvider {
    public CRBiomeTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper helper) {
        super(output, provider, CRCoreMod.MOD_ID, helper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
    }

    @Override
    public @NotNull String getName() {
        return "TCR Biome Tags";
    }
}
