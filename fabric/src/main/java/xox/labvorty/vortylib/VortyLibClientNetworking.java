package xox.labvorty.vortylib;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class VortyLibClientNetworking {
    public static <T extends CustomPacketPayload> void addNetworkMessage(
            CustomPacketPayload.Type<T> type,
            ClientPlayNetworking.PlayPayloadHandler<T> handler
    ) {
        ClientPlayNetworking.registerGlobalReceiver(type, handler);
    }
}