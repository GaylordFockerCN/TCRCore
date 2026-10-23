package com.p1nero.crcore.entity.custom.fake_npc.fake_boss;

import com.p1nero.crcore.entity.custom.fake_npc.FakeNPCEntity;
import com.p1nero.crcore.sound.CRSounds;
import com.p1nero.crcore.util.WorldUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.jetbrains.annotations.NotNull;

/**
 * 只会哦咩爹多，哦完就似
 */
public class FakeBossNpc extends FakeNPCEntity {
    public FakeBossNpc(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();

        this.goalSelector.addGoal(0, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }

    @Override
    public void tick() {
        super.tick();
        if(tickCount % 35 == 0) {
            if(!level().isClientSide) {
                level().playSound(null, getX(), getY(), getZ(), CRSounds.CLAP.get(), SoundSource.PLAYERS, 0.1F, 1.0F);
            }
        }
        if(tickCount < 60) {
            this.getLookControl().setLookAt(new BlockPos(WorldUtils.BED_POS).above(1).getCenter());
        }
    }

    public boolean shouldRender(Player player) {
        return player.getUUID().equals(this.getOwnerUUID()) || (player.isCreative() && !FMLEnvironment.production);
    }

    @Override
    public @NotNull Component getName() {
        return  Component.literal("???");
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
