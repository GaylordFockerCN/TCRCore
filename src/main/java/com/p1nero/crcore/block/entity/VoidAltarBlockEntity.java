package com.p1nero.crcore.block.entity;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class VoidAltarBlockEntity extends AbstractAltarBlockEntity {
    public VoidAltarBlockEntity(BlockPos pos, BlockState blockState) {
        super(CRBlockEntities.VOID_ALTAR_BLOCK_ENTITY.get(), pos, blockState, ModItems.VOID_EYE.get());
    }

    @Override
    public void setActivated(Player player, boolean activated) {
        PlayerDataManager.voidEyeActivated.put(player, activated);
    }

    @Override
    public boolean isActivated(Player player) {
        return PlayerDataManager.voidEyeActivated.get(player);
    }

    @Override
    protected ParticleOptions getSpawnerParticle() {
        return ParticleTypes.DRAGON_BREATH;
    }

    @Override
    public boolean checkBossKilled(Player player) {
        return PlayerDataManager.voidEyeKilled.get(player);
    }

    @Override
    public boolean checkEyeFound(Player player) {
        return PlayerDataManager.voidEyeGotten.get(player);
    }

    protected void playUseEyeTip(Player player) {
        player.displayClientMessage(CRCoreMod.getInfo("use_true_eye_tip", ModItems.VOID_EYE.get().getDescription().copy().withStyle(ChatFormatting.GOLD)), true);
    }

    @Override
    public int getColor() {
        return ChatFormatting.LIGHT_PURPLE.getColor();
    }
}
