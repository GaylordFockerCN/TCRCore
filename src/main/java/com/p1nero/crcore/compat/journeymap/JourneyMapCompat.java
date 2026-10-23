package com.p1nero.crcore.compat.journeymap;

import com.p1nero.crcore.CRCoreMod;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

public class JourneyMapCompat {
    public static void runInJourneyMapLoaded(Supplier<Runnable> handler) {
        if (CRCoreMod.isJourneyMapLoaded()) {
            handler.get().run();
        }
    }

    public static void sendWaypoint(ServerPlayer player, String id, Component display, BlockPos pos, ChatFormatting color) {
        runInJourneyMapLoaded(() -> () -> JourneyMapWaypointHelper.sendWaypoint(player, id, display, pos, color));
    }

    public static void createNewWaypoint(String id, Component name, int color, BlockPos pos, ResourceKey<Level> dimension) {
        runInJourneyMapLoaded(() -> () -> JourneyMapWaypointHelper.createNewWaypoint(id, name, color, pos, dimension));
    }
}
