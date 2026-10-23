package com.p1nero.crcore.block.entity;

import com.github.L_Ender.cataclysm.init.ModItems;
import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class FlameAltarBlockEntity extends AbstractAltarBlockEntity {
    public FlameAltarBlockEntity(BlockPos pos, BlockState blockState) {
        super(CRBlockEntities.FLAME_ALTAR_BLOCK_ENTITY.get(), pos, blockState, ModItems.FLAME_EYE.get());
    }

    @Override
    public void setActivated(Player player, boolean activated) {
        PlayerDataManager.flameEyeActivated.put(player, activated);
    }

    @Override
    public boolean isActivated(Player player) {
        return PlayerDataManager.flameEyeActivated.get(player);
    }

    @Override
    public boolean checkBossKilled(Player player) {
        return PlayerDataManager.flameEyeKilled.get(player);
    }

    @Override
    public boolean checkEyeFound(Player player) {
        return PlayerDataManager.flameEyeGotten.get(player);
    }

    @Override
    public int getColor() {
        return ChatFormatting.RED.getColor();
    }
}
