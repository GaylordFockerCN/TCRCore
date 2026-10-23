package com.p1nero.crcore.mixin.epicfight;

import com.p1nero.crcore.CRCoreMod;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.client.events.engine.ControlEngine;
import yesman.epicfight.client.input.EpicFightKeyMappings;

/**
 * 禁止武器在原版模式下攻击
 */
@Mixin(ControlEngine.Events.class)
public class ControlEngineMixin {
    @Inject(method = "interactionEvent", at = @At("RETURN"), remap = false)
    private static void cr$interactionEvent(InputEvent.InteractionKeyMappingTriggered event, CallbackInfo ci) {
        if(event.isCanceled() && !CRCoreMod.isWorldEditLoad()) {
            Minecraft.getInstance().player.displayClientMessage(CRCoreMod.getInfo("weapon_no_interact", EpicFightKeyMappings.SWITCH_MODE.getTranslatedKeyMessage()).withStyle(ChatFormatting.GOLD), true);
        }
    }

}
