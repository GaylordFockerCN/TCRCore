package com.p1nero.crcore.mixin.epicfight;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.skill.guard.GuardSkill;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;

@Mixin(value = GuardSkill.class)
public class GuardSkillMixin {
    @Inject(method = "isBlockableSource", at = @At("HEAD"), cancellable = true, remap = false)
    private void cr$isBlockableSource(DamageSource damageSource, boolean advanced, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(!damageSource.is(EpicFightDamageTypeTags.UNBLOCKALBE) && !damageSource.is(DamageTypeTags.IS_FALL) && !damageSource.is(DamageTypes.FELL_OUT_OF_WORLD)&& !damageSource.is(DamageTypes.IN_WALL));
    }
}
