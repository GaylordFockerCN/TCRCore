package com.p1nero.crcore.entity.custom.fake_npc.fake_end_golem;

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

public class FakeEndGolem extends FakeNPCEntity {
    public FakeEndGolem(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public FakeEndGolem(ServerPlayer serverPlayer) {
        super(CREntities.FAKE_END_GOLEM.get(), serverPlayer.level());
        this.setOwner(serverPlayer);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float value) {
        return super.hurt(source, 999999);
    }

    public boolean shouldRender(Player player) {
        return player.getUUID().equals(this.getOwnerUUID()) || (player.isCreative() && !FMLEnvironment.production);
    }

    @Override
    public @NotNull Component getName() {
        return  BTEntityType.END_GOLEM.get().getDescription().copy().append("?");
    }

}
