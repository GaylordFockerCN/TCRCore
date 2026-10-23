package com.p1nero.crcore.datagen.tags;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.item.CRItems;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CRItemTagGenerator extends ItemTagsProvider {
    public CRItemTagGenerator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_,
                               CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, CRCoreMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        this.tag(CRItemTags.CATACLYSM_HUMANOID_BOSS_DROP)
                .add(CRItems.ABYSS_FRAGMENT.get())
                .add(CRItems.SOUL_FRAGMENT.get())
                .add(CRItems.FLAME_FRAGMENT.get())
                .add(CRItems.NETHERITE_FRAGMENT.get())
                .add(CRItems.ENDER_FRAGMENT.get())
                .add(CRItems.DESERT_FRAGMENT.get())
                .add(CRItems.STORM_FRAGMENT.get())
                .add(CRItems.MECH_FRAGMENT.get());
        this.tag(ItemTags.AXES)
                .add(CRItems.MAGMAHEART.get());
    }
}
