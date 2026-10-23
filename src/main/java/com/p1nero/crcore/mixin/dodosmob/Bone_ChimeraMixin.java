package com.p1nero.crcore.mixin.dodosmob;

import com.github.dodo.dodosmobs.entity.InternalAnimationMonster.IABossMonsters.Bone_Chimera_Entity;
import com.github.dodo.dodosmobs.entity.InternalAnimationMonster.IABossMonsters.IABoss_monster;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import static com.p1nero.crcore.event.gameplay.ForgeEvents.BOSS_BAR_MANAGER;

/**
 * 改数值
 */
@Mixin(Bone_Chimera_Entity.class)
public abstract class Bone_ChimeraMixin extends IABoss_monster {
    @Unique
    private ServerBossEvent cr$bossBar;
    public Bone_ChimeraMixin(EntityType entity, Level world) {
        super(entity, world);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void cr$init(EntityType<?> entity, Level world, CallbackInfo ci) {
        if(!world.isClientSide) {
            cr$bossBar = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.YELLOW, BossEvent.BossBarOverlay.PROGRESS);
            BOSS_BAR_MANAGER.put(this, cr$bossBar);
        }
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void cr$die(DamageSource source, CallbackInfo ci) {
        if(!level().isClientSide) {
            cr$bossBar.removeAllPlayers();
        }
    }

    @Inject(method = "aptrgangr", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cr$aptrgangr(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.setReturnValue(Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 30.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.28F)
                .add(Attributes.ATTACK_DAMAGE, 3.0F)
                .add(Attributes.MAX_HEALTH, 100.0F)
                .add(Attributes.ARMOR, 8.0F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0F));
    }

}
