package xox.labvorty.vortylib.neoforge.init;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import xox.labvorty.vortylib.entity.renderer.SeatEntityRenderer;
import xox.labvorty.vortylib.init.VortyLibEntities;

@EventBusSubscriber
public class VortyLibRenderers {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(VortyLibEntities.SEAT_ENTITY.get(), SeatEntityRenderer::new);
    }
}
