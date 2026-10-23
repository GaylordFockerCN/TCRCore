package com.p1nero.crcore.block.entity;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.github.L_Ender.cataclysm.init.ModParticle;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class AbyssAltarBlockEntity extends AbstractAltarBlockEntity {
    public AbyssAltarBlockEntity(BlockPos pos, BlockState blockState) {
        super(CRBlockEntities.ABYSS_ALTAR_BLOCK_ENTITY.get(), pos, blockState, ModItems.ABYSS_EYE.get());
    }

    @Override
    public void setActivated(Player player, boolean activated) {
        PlayerDataManager.abyssEyeActivated.put(player, activated);
    }

    @Override
    public boolean isActivated(Player player) {
        return PlayerDataManager.abyssEyeActivated.get(player);
    }

    @Override
    protected ParticleOptions getSpawnerParticle() {
        return ModParticle.SOUL_LAVA.get();
    }

    @Override
    public boolean checkBossKilled(Player player) {
        return PlayerDataManager.abyssEyeKilled.get(player);
    }

    @Override
    public boolean checkEyeFound(Player player) {
        return PlayerDataManager.abyssEyeGotten.get(player);
    }

    @Override
    public int getColor() {
        return ChatFormatting.BLUE.getColor();
    }
}
