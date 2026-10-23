package com.p1nero.crcore.mixin.mimic;

import com.p1nero.crcore.entity.custom.mimic.CRMimic;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import org.merlin204.mimic.event.ForgeEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ForgeEvents.class)
public class MimicForgeEventsMixin {
    @Inject(method = "onLivingDrops", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cr$onLivingDrop(LivingDropsEvent event, CallbackInfo ci) {
        if(event.getEntity() instanceof CRMimic) {
            ci.cancel();
        }
    }

}
