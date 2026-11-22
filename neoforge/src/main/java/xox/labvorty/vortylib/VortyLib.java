package xox.labvorty.vortylib;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import xox.labvorty.vortylib.neoforge.VortyLibModNeoForge;

//Compatibility layer with older versions
public class VortyLib {
    public static <T extends CustomPacketPayload> void addNetworkMessage(CustomPacketPayload.Type<T> id, StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
        VortyLibModNeoForge.addNetworkMessage(id, reader, handler);
    }
}
