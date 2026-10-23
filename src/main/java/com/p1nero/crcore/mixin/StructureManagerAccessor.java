package com.p1nero.crcore.mixin;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.StructureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({StructureManager.class})
public interface StructureManagerAccessor {
    @Accessor("level")
    LevelAccessor getLevel();
}
