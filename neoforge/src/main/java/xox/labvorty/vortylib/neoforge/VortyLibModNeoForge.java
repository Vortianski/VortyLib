package xox.labvorty.vortylib.neoforge;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import xox.labvorty.vortylib.VortyLibMod;
import xox.labvorty.vortylib.configs.ClientConfig;
import xox.labvorty.vortylib.neoforge.init.VortyLibDataComponents;
import xox.labvorty.vortylib.neoforge.init.VortyLibEntities;
import xox.labvorty.vortylib.platform.neoforge.AttachmentRegistrarImpl;

import java.util.HashMap;
import java.util.Map;

@Mod(VortyLibMod.MOD_ID)
public final class VortyLibModNeoForge {
    public VortyLibModNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        VortyLibMod.init();
        modEventBus.addListener(this::registerNetworking);
        VortyLibEntities.register(modEventBus);
        VortyLibDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
        AttachmentRegistrarImpl.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
    }

    private static boolean networkingRegistered = false;
    private static final Map<CustomPacketPayload.Type<?>, NetworkMessage<?>> MESSAGES = new HashMap<>();

    private record NetworkMessage<T extends CustomPacketPayload>(StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
    }

    public static <T extends CustomPacketPayload> void addNetworkMessage(CustomPacketPayload.Type<T> id, StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
        if (networkingRegistered) throw new IllegalStateException("Cannot register new network messages after networking has been registered!");
        MESSAGES.put(id, new NetworkMessage<>(reader, handler));
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private void registerNetworking(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(VortyLibMod.MOD_ID);
        MESSAGES.forEach((id, networkMessage) -> registrar.playBidirectional(id, ((NetworkMessage) networkMessage).reader(), ((NetworkMessage) networkMessage).handler()));
        networkingRegistered = true;
    }
}
