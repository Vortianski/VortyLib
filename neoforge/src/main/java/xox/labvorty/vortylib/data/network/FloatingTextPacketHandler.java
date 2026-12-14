package xox.labvorty.vortylib.data.network;

import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import xox.labvorty.vortylib.data.network.FloatingTextPacket;
import xox.labvorty.vortylib.data.text.ClientFloatingTexts;

public class FloatingTextPacketHandler {
    public static void handle(final FloatingTextPacket payload, final IPayloadContext payloadContext) {
        if (payloadContext.flow() == PacketFlow.SERVERBOUND) {
            if (payloadContext.player() instanceof ServerPlayer player) {
                boolean allowed = FloatingTextPacket.canBroadcast(player);

                if (allowed) {
                    PacketDistributor.sendToAllPlayers(payload);
                }
            }
            return;
        }

        ClientFloatingTexts.add(payload);
    }
}
