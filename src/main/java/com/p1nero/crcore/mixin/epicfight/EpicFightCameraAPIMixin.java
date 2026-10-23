package com.p1nero.crcore.mixin.epicfight;

import com.p1nero.crcore.capability.player.PlayerDataManager;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.api.client.camera.EpicFightCameraAPI;

@Mixin(EpicFightCameraAPI.class)
public class EpicFightCameraAPIMixin {
    @Inject(method = "toggleLockOn", at = @At("HEAD"), remap = false)
    private void cr$setLockOn(CallbackInfo ci) {
        if(Minecraft.getInstance().player != null) {
            PlayerDataManager.locked.put(Minecraft.getInstance().player, true);
        }
    }

}
