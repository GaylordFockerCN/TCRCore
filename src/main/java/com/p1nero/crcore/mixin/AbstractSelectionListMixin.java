package com.p1nero.crcore.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.p1nero.crcore.client.gui.CRMenuBackgroundRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSelectionList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractSelectionList.class)
public abstract class AbstractSelectionListMixin {
    @WrapOperation(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIFFIIII)V"
            )
    )
    private void cr$replaceDirtBackground(GuiGraphics guiGraphics,
                                            ResourceLocation texture,
                                            int x, int y,
                                            float uOffset, float vOffset,
                                            int width, int height,
                                            int textureWidth, int textureHeight,
                                            Operation<Void> original) {
        if (!CRMenuBackgroundRenderer.isDirtBackground(texture)) {
            original.call(guiGraphics, texture, x, y, uOffset, vOffset,
                    width, height, textureWidth, textureHeight);
            return;
        }

        Screen screen = Minecraft.getInstance().screen;
        if (screen == null || screen instanceof SelectWorldScreen) {
            return;
        }

        CRMenuBackgroundRenderer.renderRegion(
                guiGraphics, screen.width, screen.height, x, y, width, height);
    }
}
