package xox.labvorty.vortylib.neoforge.init;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import xox.labvorty.vortylib.VortyLib;
import xox.labvorty.vortylib.data.network.FloatingTextPacket;
import xox.labvorty.vortylib.data.network.FloatingTextPacketHandler;

@EventBusSubscriber
public class VortyLibNetworking {
    @SubscribeEvent
    public static void register(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            VortyLib.addNetworkMessage(
                    FloatingTextPacket.TYPE,
                    FloatingTextPacket.CODEC,
                    FloatingTextPacketHandler::handle
            );
        });
    }
}
