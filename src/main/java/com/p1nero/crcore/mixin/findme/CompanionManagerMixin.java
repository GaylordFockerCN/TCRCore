package com.p1nero.crcore.mixin.findme;

import com.kuzhi.findme.server.CompanionManager;
import com.p1nero.crcore.compat.findme.FindMeDragonCompat;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CompanionManager.class)
public abstract class CompanionManagerMixin {
    @Inject(method = "forceFlyingAnimationPose", at = @At("HEAD"), remap = false)
    private static void cr$setDragonFlightMode(LivingEntity living, CallbackInfo ci) {
        FindMeDragonCompat.forceCinematicFlightPose(living);
    }
}
