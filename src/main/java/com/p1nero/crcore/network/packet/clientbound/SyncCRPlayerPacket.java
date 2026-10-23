package com.p1nero.crcore.network.packet.clientbound;

import com.p1nero.crcore.client.network.CRClientHandler;
import com.p1nero.crcore.network.DistHelper;
import com.p1nero.crcore.network.packet.BasePacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SyncCRPlayerPacket(CompoundTag data) implements BasePacket {
    @Override
    public void encode(FriendlyByteBuf buf) {
        buf.writeNbt(data);
    }

    public static SyncCRPlayerPacket decode(FriendlyByteBuf buf) {
        return new SyncCRPlayerPacket(buf.readNbt());
    }

    @Override
    public void execute(Player playerEntity) {
        DistHelper.runClient(() -> () -> {
            CRClientHandler.syncCRPlayer(data);
        });
    }
}
