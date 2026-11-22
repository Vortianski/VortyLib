
package xox.labvorty.vortylib.data.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import xox.labvorty.vortylib.data.text.ClientFloatingTexts;

public class FloatingTextPacketHandler {
    public static void handleServer(final FloatingTextPacket payload, final ServerPlayNetworking.Context context) {
        ServerPlayer player = context.player();

        if (!FloatingTextPacket.canBroadcast(player)) {
            return;
        }

        for (ServerPlayer target : player.server.getPlayerList().getPlayers()) {
            if (ServerPlayNetworking.canSend(target, FloatingTextPacket.TYPE)) {
                ServerPlayNetworking.send(target, payload);
            }
        }
    }

    public static void handleClient(final FloatingTextPacket payload, final ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            ClientFloatingTexts.add(payload);
        });
    }
}
