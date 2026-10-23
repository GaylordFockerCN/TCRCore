package com.p1nero.crcore.client;

import com.p1nero.battle_field1.worldgen.PBF1Dimensions;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.network.CRPacketHandler;
import com.p1nero.crcore.network.packet.serverbound.ExecuteRiptidePacket;
import com.p1nero.crcore.network.packet.serverbound.ExitSpectatorPacket;
import com.p1nero.fast_tpa.network.PacketRelay;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class CRKeyMappings {
	public static final KeyMapping RIPTIDE = new KeyMapping(buildKey("riptide"), GLFW.GLFW_KEY_LEFT_ALT, "key.categories." + CRCoreMod.MOD_ID);

    public static final KeyMapping EXIT_SPECTATOR = new KeyMapping(buildKey("exit_spectator"), GLFW.GLFW_KEY_ESCAPE, "key.categories." + CRCoreMod.MOD_ID);

	public static String buildKey(String name){
		return "key." + CRCoreMod.MOD_ID + "." + name;
	}

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(RIPTIDE);

        event.register(EXIT_SPECTATOR);
	}

	@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID, value = Dist.CLIENT)
	public static class KeyPressHandler {
		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if(event.phase == TickEvent.Phase.END) {
                while (RIPTIDE.consumeClick()) {
                    if(Minecraft.getInstance().player != null && Minecraft.getInstance().player.isUnderWater()) {
                        PacketRelay.sendToServer(CRPacketHandler.INSTANCE, new ExecuteRiptidePacket());
                    }
                }

                while (EXIT_SPECTATOR.consumeClick()) {
                    if(Minecraft.getInstance().player != null && Minecraft.getInstance().player.level().dimension() == PBF1Dimensions.SANCTUM_OF_THE_BATTLE_LEVEL_KEY) {
                        PacketRelay.sendToServer(CRPacketHandler.INSTANCE, new ExitSpectatorPacket());
                    }
                }
			}
		}

	}

}
