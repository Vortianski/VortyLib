package xox.labvorty.vortylib.neoforge.subscribed;

import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterRenderBuffersEvent;
import org.joml.Vector3f;
import oshi.util.tuples.Pair;
import xox.labvorty.vortylib.init.VortyLibRenderTypes;
import xox.labvorty.vortylib.neoforge.init.RenderTypes;

@EventBusSubscriber(value = Dist.CLIENT)
public class RenderEvents {
    private static final ResourceLocation DEBUG_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png");

    @SubscribeEvent
    public static void register(RegisterRenderBuffersEvent event) {
        VortyLibRenderTypes.ENTITY_END_PORTAL = Util.memoize(RenderTypes::createEntityEndPortal);
        VortyLibRenderTypes.ENTITY_TRANSLUCENT_MASK = Util.memoize(RenderTypes::createEntityTranslucentMask);
        VortyLibRenderTypes.ENTITY_NEGATIVE = Util.memoize(RenderTypes::createEntityNegative);
        VortyLibRenderTypes.ENTITY_TRUE_NEGATIVE = Util.memoize(RenderTypes::createEntityTrueNegative);
        VortyLibRenderTypes.ENTITY_CRYSTAL = Util.memoize(RenderTypes::createEntityCrystal);
        VortyLibRenderTypes.ENTITY_STATIC_NOISE = Util.memoize(RenderTypes::createEntityStaticNoise);
        VortyLibRenderTypes.ENTITY_POLYCHROMATIC = Util.memoize(RenderTypes::createEntityPolychromatic);
        VortyLibRenderTypes.ENTITY_POLYCHROMATIC_CULL = Util.memoize(RenderTypes::createEntityPolychromaticCull);
        VortyLibRenderTypes.ENTITY_NEBULA = Util.memoize(RenderTypes::createEntityNebula);
        VortyLibRenderTypes.ENTITY_TRANSLUCENT_EMISSIVE_CULL = Util.memoize(RenderTypes::createEntityTranslucentEmissiveCull);
        VortyLibRenderTypes.ENTITY_CHROMATIC_ABERRATION = Util.memoize(RenderTypes::createEntityChromaticAberration);
        VortyLibRenderTypes.ENTITY_PARALLAX = Util.memoize(RenderTypes::createEntityParallax);
        VortyLibRenderTypes.ENTITY_SPIRAL = Util.memoize(RenderTypes::createEntitySpiral);
        VortyLibRenderTypes.ENTITY_TIE_DYE = Util.memoize(RenderTypes::createEntityTieDye);
        VortyLibRenderTypes.TEXT_NO_CULL = Util.memoize(RenderTypes::createTextNoCull);

        event.registerRenderBuffer(VortyLibRenderTypes.getTextNoCull(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityEndPortal(DEBUG_TEXTURE, DEBUG_TEXTURE, DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityTranslucentMask(DEBUG_TEXTURE, DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityNegative(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityTrueNegative(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityCrystal(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityStaticNoise(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityPolychromatic(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityPolychromaticCull(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityNebula(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityTranslucentEmissiveCull(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityChromaticAberration(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityParallax(DEBUG_TEXTURE, DEBUG_TEXTURE, new Pair<>(0f, 0f), 0, 0, 0));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntitySpiral(DEBUG_TEXTURE));
        event.registerRenderBuffer(VortyLibRenderTypes.getEntityTieDye(DEBUG_TEXTURE, 1, new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1), new Vector3f(1, 1, 1)));
    }
}
