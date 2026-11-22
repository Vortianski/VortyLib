package xox.labvorty.vortylib.fabric;

import net.fabricmc.api.ModInitializer;

import xox.labvorty.vortylib.VortyLibNetworking;
import xox.labvorty.vortylib.VortyLibMod;
import xox.labvorty.vortylib.data.network.FloatingTextPacket;
import xox.labvorty.vortylib.data.network.FloatingTextPacketHandler;
import xox.labvorty.vortylib.init.VortyLibDataComponents;
import xox.labvorty.vortylib.init.VortyLibEntities;

public final class VortyLibModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        VortyLibDataComponents.register();
        VortyLibMod.init();
        VortyLibEntities.register();
        VortyLibNetworking.addNetworkMessage(
                FloatingTextPacket.TYPE,
                FloatingTextPacket.CODEC,
                FloatingTextPacketHandler::handleServer
        );
        RenderTypes.register();
    }
}
