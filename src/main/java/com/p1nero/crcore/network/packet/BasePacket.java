package com.p1nero.crcore.network.packet;

import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

public interface BasePacket {
    void encode(FriendlyByteBuf buffer);

    void execute(Player player);

    default boolean handle(Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> execute(context.getSender()));
        context.setPacketHandled(true);
        return true;
    }
}
