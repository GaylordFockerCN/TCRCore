package com.p1nero.crcore.command;

import com.mojang.brigadier.CommandDispatcher;
import com.p1nero.crcore.CRCoreMod;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CRCoreMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CRCoreCommands {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        CRDifficultyCommand.register(dispatcher);
    }
}
