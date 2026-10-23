package com.p1nero.crcore.network.packet.clientbound;

import com.p1nero.crcore.client.network.CRClientHandler;
import com.p1nero.crcore.network.packet.BasePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;

public record SetThirdPersonPacket() implements BasePacket {
    @Override
    public void encode(FriendlyByteBuf buf) {
    }

    public static SetThirdPersonPacket decode(FriendlyByteBuf buf){
        return new SetThirdPersonPacket();
    }

    @Override
    public void execute(Player player) {
        if(Minecraft.getInstance().player != null && Minecraft.getInstance().level != null){
            CRClientHandler.setThirdPerson();
        }
    }
}
