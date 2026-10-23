package com.p1nero.crcore.network.packet.clientbound;

import com.p1nero.crcore.capability.player.PlayerDataManager;
import com.p1nero.crcore.client.network.CRClientHandler;
import com.p1nero.crcore.network.DistHelper;
import com.p1nero.crcore.network.packet.BasePacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public record PersistentStringDataSyncPacket(String key, boolean isLocked, String value) implements BasePacket {
    @Override
    public void encode(FriendlyByteBuf buf) {
        buf.writeComponent(Component.literal(key));
        buf.writeBoolean(isLocked);
        buf.writeComponent(Component.literal(value));
    }

    public static PersistentStringDataSyncPacket decode(FriendlyByteBuf buf) {
        String key = buf.readComponent().getString();
        boolean isLocked =  buf.readBoolean();
        String value = buf.readComponent().getString();
        return new PersistentStringDataSyncPacket(key, isLocked, value);
    }

    @Override
    public void execute(Player player) {
        if(player != null) {
            if (isLocked) {
                PlayerDataManager.putData(player, key + "isLocked", true);
                return;
            }
            PlayerDataManager.putData(player, key, value);
            PlayerDataManager.putData(player, key + "isLocked", false);
        }
        DistHelper.runClient(() -> () -> {
            CRClientHandler.syncStringData(key, isLocked, value);
        });
    }
}
