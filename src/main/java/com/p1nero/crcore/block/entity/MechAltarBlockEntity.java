package com.p1nero.crcore.block.entity;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.github.L_Ender.cataclysm.init.ModParticle;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class MechAltarBlockEntity extends AbstractAltarBlockEntity {
    public MechAltarBlockEntity(BlockPos pos, BlockState blockState) {
        super(CRBlockEntities.MECH_ALTAR_BLOCK_ENTITY.get(), pos, blockState, ModItems.MECH_EYE.get());
    }

    @Override
    public void setActivated(Player player, boolean activated) {
        PlayerDataManager.mechEyeActivated.put(player, activated);
    }

    @Override
    public boolean isActivated(Player player) {
        return PlayerDataManager.mechEyeActivated.get(player);
    }

    @Override
    protected ParticleOptions getSpawnerParticle() {
        return ModParticle.FLAME_JET.get();
    }

    @Override
    public boolean checkBossKilled(Player player) {
        return PlayerDataManager.mechEyeKilled.get(player);
    }

    @Override
    public boolean checkEyeFound(Player player) {
        return PlayerDataManager.mechEyeGotten.get(player);
    }

    @Override
    public int getColor() {
        return ChatFormatting.GOLD.getColor();
    }
}
