package com.p1nero.crcore.network;

import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.network.packet.BasePacket;
import com.p1nero.crcore.network.packet.clientbound.AddAvlEntityAfterImageParticle;
import com.p1nero.crcore.network.packet.clientbound.AddJourneyMapWaypointPacket;
import com.p1nero.crcore.network.packet.clientbound.AddXaeroWaypointPacket;
import com.p1nero.crcore.network.packet.clientbound.CSTipPacket;
import com.p1nero.crcore.network.packet.clientbound.PersistentBoolDataSyncPacket;
import com.p1nero.crcore.network.packet.clientbound.PersistentDoubleDataSyncPacket;
import com.p1nero.crcore.network.packet.clientbound.PersistentStringDataSyncPacket;
import com.p1nero.crcore.network.packet.clientbound.PlayItemPickupParticlePacket;
import com.p1nero.crcore.network.packet.clientbound.PlayTitlePacket;
import com.p1nero.crcore.network.packet.clientbound.RemoveJourneyWaypointPacket;
import com.p1nero.crcore.network.packet.clientbound.RemoveXaeroWaypointPacket;
import com.p1nero.crcore.network.packet.clientbound.SetThirdPersonPacket;
import com.p1nero.crcore.network.packet.clientbound.SyncCRPlayerPacket;
import com.p1nero.crcore.network.packet.serverbound.ExecuteRiptidePacket;
import com.p1nero.crcore.network.packet.serverbound.ExitSpectatorPacket;
import java.util.function.Function;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class CRPacketHandler {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, "main"),
            () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals
    );

    private static int index;

    public static synchronized void register() {
        if(CRCoreMod.isXaeroMapLoaded()) {
            register(AddXaeroWaypointPacket.class, AddXaeroWaypointPacket::decode);
            register(RemoveXaeroWaypointPacket.class, RemoveXaeroWaypointPacket::decode);
        }

        if(CRCoreMod.isJourneyMapLoaded()) {
            register(AddJourneyMapWaypointPacket.class, AddJourneyMapWaypointPacket::decode);
            register(RemoveJourneyWaypointPacket.class, RemoveJourneyWaypointPacket::decode);
        }

        register(PlayTitlePacket.class, PlayTitlePacket::decode);
        register(PersistentBoolDataSyncPacket.class, PersistentBoolDataSyncPacket::decode);
        register(PersistentDoubleDataSyncPacket.class, PersistentDoubleDataSyncPacket::decode);
        register(PersistentStringDataSyncPacket.class, PersistentStringDataSyncPacket::decode);

        register(CSTipPacket.class, CSTipPacket::decode);

        register(SyncCRPlayerPacket.class, SyncCRPlayerPacket::decode);
        register(AddAvlEntityAfterImageParticle.class, AddAvlEntityAfterImageParticle::decode);

        register(ExecuteRiptidePacket.class, ExecuteRiptidePacket::decode);
        register(ExitSpectatorPacket.class, ExitSpectatorPacket::decode);

        register(SetThirdPersonPacket.class, SetThirdPersonPacket::decode);

        register(PlayItemPickupParticlePacket.class, PlayItemPickupParticlePacket::decode);
    }

    private static <MSG extends BasePacket> void register(final Class<MSG> packet, Function<FriendlyByteBuf, MSG> decoder) {
        INSTANCE.messageBuilder(packet, index++).encoder(BasePacket::encode).decoder(decoder).consumerMainThread(BasePacket::handle).add();
    }
}
