package com.p1nero.crcore.block.entity;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class DesertAltarBlockEntity extends AbstractAltarBlockEntity {
    public DesertAltarBlockEntity(BlockPos pos, BlockState blockState) {
        super(CRBlockEntities.DESERT_ALTAR_BLOCK_ENTITY.get(), pos, blockState, ModItems.DESERT_EYE.get());
    }

    @Override
    public void setActivated(Player player, boolean activated) {
        PlayerDataManager.desertEyeActivated.put(player, activated);
    }

    @Override
    public boolean isActivated(Player player) {
        return PlayerDataManager.desertEyeActivated.get(player);
    }

    @Override
    protected ParticleOptions getSpawnerParticle() {
        return ParticleTypes.LAVA;
    }

    @Override
    public boolean checkBossKilled(Player player) {
        return PlayerDataManager.desertEyeKilled.get(player);
    }

    @Override
    public boolean checkEyeFound(Player player) {
        return PlayerDataManager.desertEyeGotten.get(player);
    }

    @Override
    public int getColor() {
        return ChatFormatting.YELLOW.getColor();
    }
}
