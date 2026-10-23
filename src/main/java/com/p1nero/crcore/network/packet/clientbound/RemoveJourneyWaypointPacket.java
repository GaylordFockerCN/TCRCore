package com.p1nero.crcore.network.packet.clientbound;

import com.p1nero.crcore.compat.xaero.XaeroWaypointUtils;
import com.p1nero.crcore.network.packet.BasePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public record RemoveJourneyWaypointPacket(String name, BlockPos pos) implements BasePacket {
    @Override
    public void encode(FriendlyByteBuf buf) {
        buf.writeUtf(name);
        buf.writeBlockPos(pos);
    }

    public static RemoveJourneyWaypointPacket decode(FriendlyByteBuf buf) {
        String name = buf.readUtf();
        BlockPos blockPos = buf.readBlockPos();
        return new RemoveJourneyWaypointPacket(name, blockPos);
    }

    @Override
    public void execute(@Nullable Player playerEntity) {
        if (Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
            XaeroWaypointUtils.removeWayPoint(pos, name);
        }
    }
}
