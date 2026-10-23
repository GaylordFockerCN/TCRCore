package com.p1nero.crcore.event.client;

import com.bobmowzie.mowziesmobs.client.render.entity.player.GeckoFirstPersonRenderer;
import com.github.L_Ender.cataclysm.init.ModEffect;
import com.mojang.blaze3d.vertex.PoseStack;
import com.p1nero.battle_field1.worldgen.PBF1Dimensions;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.client.CRKeyMappings;
import com.p1nero.crcore.client.gui.BTSpawnerBlockIndicatorRenderer;
import com.p1nero.crcore.mixin.epicfight.ControlEngineAccessor;
import java.util.*;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.shelmarow.combat_evolution.api.event.ShowExecutionIconEvent;
import yesman.epicfight.api.client.model.SoftBodyTranslatable;
import yesman.epicfight.client.ClientEngine;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID, value = Dist.CLIENT)
public class ClientForgeEvents {
    public static Set<Button> buttonsInCreateWorldScreen = new HashSet<>();

    public static MutableComponent component = null, component2 = null, component3 = null;
    public static List<FormattedCharSequence> component2Lines = null;

    public static void initSamsaraTip() {
        if (component == null) {
            Font font = Minecraft.getInstance().font;
            component = CRCoreMod.getInfo("exit_spectator_in_pbf1", CRKeyMappings.EXIT_SPECTATOR.getTranslatedKeyMessage().copy().withStyle(ChatFormatting.GOLD));
            component2 = CRCoreMod.getInfo("use_command_to_modify_limit1");
            component3 = CRCoreMod.getInfo("use_command_to_modify_limit2", "/gamerule maxInfiniteSamsaraPlayerCount <count>");
            int wrapWidth = font.width(component);

            if (wrapWidth < 100) {
                wrapWidth = 100;
            }

            component2Lines = font.split(component2, wrapWidth);
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event){
        if(event.phase == TickEvent.Phase.END) {
            removeStaleEpicFightPlayerPatches();
            if (Minecraft.getInstance().player == null && Minecraft.getInstance().level == null) {
                clearMowzieFirstPersonPlayer(null);
            }

            BTSpawnerBlockIndicatorRenderer.tick();
            if(!buttonsInCreateWorldScreen.isEmpty()) {
                buttonsInCreateWorldScreen.forEach(button -> {
                    if(button.isHovered()) {
                        int dx = (int)(Math.random() * 100) - 50;
                        int dy = (int)(Math.random() * 100) - 50;
                        button.setPosition(button.getX() + dx, button.getY() + dy);
                    }
                });
            }
        }
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Pre event) {
        if(!Minecraft.getInstance().isPaused() && Minecraft.getInstance().screen == null && Minecraft.getInstance().player != null) {
            if(Minecraft.getInstance().player.level().dimension() == PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY && Minecraft.getInstance().player.isSpectator()) {
                if (component == null) {
                    initSamsaraTip();
                }

                GuiGraphics guiGraphics = event.getGuiGraphics();
                Font font = Minecraft.getInstance().font;
                PoseStack poseStack = guiGraphics.pose();
                poseStack.pushPose();

                int x = 10;
                int y = 10;

                guiGraphics.drawString(font, component, x, y, 0xFFFFFF, true);
                y += font.lineHeight + 2;
                guiGraphics.drawString(font, component2, x, y, 0xFFFFFF, true);
                y += font.lineHeight + 2;
                guiGraphics.drawString(font, component3, x, y, 0xFFFFFF, true);//忽然不是很想提示如何破解
                //未知bug，拆不了= =，只能手动拆了
//                y += font.lineHeight + 2;
//                for (FormattedCharSequence line : component2Lines) {
//                    guiGraphics.drawString(font, line, x, y, 0xFFFFFF, true);
//                    y += font.lineHeight + 2;
//                }

                poseStack.popPose();
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onClientPlayerClone(ClientPlayerNetworkEvent.Clone event) {
        invalidateOldClientPlayer(event.getOldPlayer());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onClientPlayerLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        LocalPlayer player = event.getPlayer();
        if (player != null) {
            clearMowzieFirstPersonPlayer(player);
            invalidateOldClientPlayer(player);
        }
        ControlEngineAccessor controlEngine = (ControlEngineAccessor) ClientEngine.getInstance().controlEngine;
        controlEngine.cr$setPlayer(null);
        controlEngine.cr$setPlayerPatch(null);
    }

    private static void removeStaleEpicFightPlayerPatches() {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer currentPlayer = minecraft.player;
        if (currentPlayer == null && minecraft.level != null) {
            return;
        }

        try {
            SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS.removeIf(subject ->
                    subject instanceof LocalPlayerPatch playerPatch && playerPatch.getOriginal() != currentPlayer);
        } catch (ConcurrentModificationException ignored) {
            // EpicSkins can add a patch from an asynchronous cosmetic callback; retry next tick.
        }
    }

    private static void clearMowzieFirstPersonPlayer(LocalPlayer expectedPlayer) {
        if (GeckoFirstPersonRenderer.GECKO_PLAYER_FIRST_PERSON != null
                && (expectedPlayer == null
                || GeckoFirstPersonRenderer.GECKO_PLAYER_FIRST_PERSON.getPlayer() == expectedPlayer)) {
            GeckoFirstPersonRenderer.GECKO_PLAYER_FIRST_PERSON = null;
        }
    }

    private static void invalidateOldClientPlayer(LocalPlayer player) {
        LocalPlayerPatch playerPatch = EpicFightCapabilities.getEntityPatch(player, LocalPlayerPatch.class);
        if (playerPatch != null) {
            try {
                SoftBodyTranslatable.TRACKING_SIMULATION_SUBJECTS.removeIf(subject -> subject == playerPatch);
            } catch (ConcurrentModificationException ignored) {
                // The identity-based tick cleanup will retry after the EpicSkins callback completes.
            }
        }
        player.getCapability(EpicFightCapabilities.CAPABILITY_SKILL).invalidate();
        player.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).invalidate();
        player.invalidateCaps();
    }

    @SubscribeEvent
    public static void onShowExecutionIcon(ShowExecutionIconEvent event) {
        LivingEntity livingEntity = event.getTarget().getOriginal();
        if (livingEntity.hasEffect(ModEffect.EFFECTSTUN.get())) {
            event.setCanceled(true);
        }
    }

}
