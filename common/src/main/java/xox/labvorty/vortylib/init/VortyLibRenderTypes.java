package xox.labvorty.vortylib.init;

import net.minecraft.Util;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;
import org.joml.Vector4f;
import oshi.util.tuples.Pair;
import xox.labvorty.vortylib.data.render.EndRenderOptions;
import xox.labvorty.vortylib.data.render.MaskRenderOptions;
import xox.labvorty.vortylib.data.render.ParallaxRenderOptions;
import xox.labvorty.vortylib.data.render.TieDyeRenderOptions;

import java.util.function.Function;

public class VortyLibRenderTypes {
    public static Function<EndRenderOptions, RenderType> ENTITY_END_PORTAL;
    public static Function<MaskRenderOptions, RenderType> ENTITY_TRANSLUCENT_MASK;
    public static Function<ParallaxRenderOptions, RenderType> ENTITY_PARALLAX;
    public static Function<TieDyeRenderOptions, RenderType> ENTITY_TIE_DYE;
    public static Function<ResourceLocation, RenderType> ENTITY_NEGATIVE;
    public static Function<ResourceLocation, RenderType> ENTITY_TRUE_NEGATIVE;
    public static Function<ResourceLocation, RenderType> ENTITY_CRYSTAL;
    public static Function<ResourceLocation, RenderType> ENTITY_STATIC_NOISE;
    public static Function<ResourceLocation, RenderType> ENTITY_POLYCHROMATIC;
    public static Function<ResourceLocation, RenderType> ENTITY_POLYCHROMATIC_CULL;
    public static Function<ResourceLocation, RenderType> ENTITY_NEBULA;
    public static Function<ResourceLocation, RenderType> ENTITY_TRANSLUCENT_EMISSIVE_CULL;
    public static Function<ResourceLocation, RenderType> ENTITY_CHROMATIC_ABERRATION;
    public static Function<ResourceLocation, RenderType> ENTITY_SPIRAL;
    public static Function<ResourceLocation, RenderType> TEXT_NO_CULL;

    public static RenderType getEntityEndPortal(ResourceLocation textureOne, ResourceLocation textureTwo, ResourceLocation textureThree) {
        if (ENTITY_END_PORTAL != null) {
            return ENTITY_END_PORTAL.apply(new EndRenderOptions(textureOne, textureTwo, textureThree));
        }

        return RenderType.entityTranslucent(textureTwo);
    }

    public static RenderType getEntityTranslucentMask(ResourceLocation textureOne, ResourceLocation textureTwo) {
        if (ENTITY_TRANSLUCENT_MASK != null) {
            return ENTITY_TRANSLUCENT_MASK.apply(new MaskRenderOptions(textureOne, textureTwo));
        }

        return RenderType.entityTranslucent(textureOne);
    }

    public static RenderType getEntityNegative(ResourceLocation resourceLocation) {
        if (ENTITY_NEGATIVE != null) {
            return ENTITY_NEGATIVE.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityTrueNegative(ResourceLocation resourceLocation) {
        if (ENTITY_TRUE_NEGATIVE != null) {
            return ENTITY_TRUE_NEGATIVE.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityCrystal(ResourceLocation resourceLocation) {
        if (ENTITY_CRYSTAL != null) {
            return ENTITY_CRYSTAL.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityStaticNoise(ResourceLocation resourceLocation) {
        if (ENTITY_STATIC_NOISE != null) {
            return ENTITY_STATIC_NOISE.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityPolychromatic(ResourceLocation resourceLocation) {
        if (ENTITY_POLYCHROMATIC != null) {
            return ENTITY_POLYCHROMATIC.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityPolychromaticCull(ResourceLocation resourceLocation) {
        if (ENTITY_POLYCHROMATIC_CULL != null) {
            return ENTITY_POLYCHROMATIC_CULL.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityNebula(ResourceLocation resourceLocation) {
        if (ENTITY_NEBULA != null) {
            return ENTITY_NEBULA.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityTranslucentEmissiveCull(ResourceLocation resourceLocation) {
        if (ENTITY_TRANSLUCENT_EMISSIVE_CULL != null) {
            return ENTITY_TRANSLUCENT_EMISSIVE_CULL.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityChromaticAberration(ResourceLocation resourceLocation) {
        if (ENTITY_CHROMATIC_ABERRATION != null) {
            return ENTITY_CHROMATIC_ABERRATION.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityParallax(ResourceLocation resourceLocation, ResourceLocation resourceLocation0, Pair<Float, Float> speed, float rotation, float rotationSpeed, float scale) {
        if (ENTITY_PARALLAX != null) {
            return ENTITY_PARALLAX.apply(new ParallaxRenderOptions(resourceLocation, resourceLocation0, speed, rotation, rotationSpeed, scale));
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityParallax(ResourceLocation resourceLocation, ResourceLocation resourceLocation0, Pair<Float, Float> speed, float rotation, float rotationSpeed, float scale, Vector4f vector4f) {
        if (ENTITY_PARALLAX != null) {
            return ENTITY_PARALLAX.apply(new ParallaxRenderOptions(resourceLocation, resourceLocation0, speed, rotation, rotationSpeed, scale, vector4f));
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntitySpiral(ResourceLocation resourceLocation) {
        if (ENTITY_SPIRAL != null) {
            return ENTITY_SPIRAL.apply(resourceLocation);
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getEntityTieDye(ResourceLocation resourceLocation, int size, Vector3f colorOne, Vector3f colorTwo, Vector3f colorThree, Vector3f colorFour, Vector3f colorFive, Vector3f colorSix, Vector3f colorSeven, Vector3f colorEight) {
        if (ENTITY_TIE_DYE != null) {
            return ENTITY_TIE_DYE.apply(new TieDyeRenderOptions(resourceLocation, size, colorOne, colorTwo, colorThree, colorFour, colorFive, colorSix, colorSeven, colorEight));
        }

        return RenderType.entityTranslucent(resourceLocation);
    }

    public static RenderType getTextNoCull(ResourceLocation resourceLocation) {
        if (TEXT_NO_CULL != null) {
            return TEXT_NO_CULL.apply(resourceLocation);
        }

        return RenderType.text(resourceLocation);
    }
}