package com.p1nero.crcore.entity.custom.fake_npc.fake_sky_golem;

import com.brass_amber.ba_bt.init.BTEntityType;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.entity.custom.fake_npc.FakeNPCEntity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.jetbrains.annotations.NotNull;

public class FakeSkyGolem extends FakeNPCEntity {
    public FakeSkyGolem(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public FakeSkyGolem(ServerPlayer serverPlayer) {
        super(CREntities.FAKE_SKY_GOLEM.get(), serverPlayer.level());
        this.setOwner(serverPlayer);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float value) {
        return super.hurt(source, 999999);
    }

    /**
     * 太抽象了，这个对话lib还是适合自用= =
     * 做两个选项对应同一个对话的这种对话还是太麻烦了，用这个lib
     * 但是目前懒得去升级一下
     */

    /**
     * 只对对应的玩家可见，以免串了进度，或者同时出现很多个
     */
    public boolean shouldRender(Player player) {
        return player.getUUID().equals(this.getOwnerUUID()) || (player.isCreative() && !FMLEnvironment.production);
    }

    @Override
    public @NotNull Component getName() {
        return  BTEntityType.SKY_GOLEM.get().getDescription().copy().append("?");
    }

}
