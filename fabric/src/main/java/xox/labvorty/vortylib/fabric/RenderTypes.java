package xox.labvorty.vortylib.fabric;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.vortylib.data.render.EndRenderOptions;
import xox.labvorty.vortylib.data.render.MaskRenderOptions;
import xox.labvorty.vortylib.data.render.ParallaxRenderOptions;
import xox.labvorty.vortylib.data.render.TieDyeRenderOptions;
import xox.labvorty.vortylib.init.VortyLibRenderTypes;
import xox.labvorty.vortylib.init.VortyLibShaders;

public class RenderTypes {
    private static ResourceLocation DEBUG_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png");
    public static RenderType createTextNoCull(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(RenderStateShard.RENDERTYPE_TEXT_SHADER)
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderType.TRANSLUCENT_TRANSPARENCY)
                .setLightmapState(RenderType.LIGHTMAP)
                .setCullState(RenderStateShard.NO_CULL)
                .createCompositeState(false);

        return RenderType.create(
                "text_no_cull",
                DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                VertexFormat.Mode.QUADS,
                256,
                false,
                true,
                compositeState
        );
    }

    public static RenderType createEntityEndPortal(EndRenderOptions endRenderOptions) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_END_PORTAL))
                .setTextureState(RenderStateShard.MultiTextureStateShard.builder()
                        .add(endRenderOptions.sky(), false, false)
                        .add(endRenderOptions.main(), false, false)
                        .add(endRenderOptions.stars(), false, false)
                        .add(endRenderOptions.main(), false, false)
                        .build()
                )
                .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setOverlayState(RenderStateShard.OVERLAY)
                .setLayeringState(RenderStateShard.VIEW_OFFSET_Z_LAYERING)
                .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                .createCompositeState(true);

        return RenderType.create(
                "entity_end_portal",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                false,
                false,
                compositeState
        );
    }

    public static RenderType createEntityTranslucentMask(MaskRenderOptions maskRenderOptions) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_TRANSLUCENT_MASK))
                .setTextureState(
                        RenderStateShard.MultiTextureStateShard.builder()
                                .add(maskRenderOptions.main(), false, false)
                                .add(DEBUG_TEXTURE, false, false)
                                .add(DEBUG_TEXTURE, false, false)
                                .add(maskRenderOptions.mask(), false, false)
                                .build()
                )
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_translucent_mask",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityNegative(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_NEGATIVE))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_negative",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityTrueNegative(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_TRUE_NEGATIVE))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_true_negative",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityCrystal(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_CRYSTAL))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);


        return RenderType.create(
                "entity_crystal",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityStaticNoise(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_STATIC_NOISE))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_static_noise",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityPolychromatic(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_POLYCHROMATIC))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);


        return RenderType.create(
                "entity_polychromatic",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityPolychromaticCull(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_POLYCHROMATIC))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);


        return RenderType.create(
                "entity_polychromatic_cull",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityNebula(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_NEBULA))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);


        return RenderType.create(
                "entity_nebula",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityTranslucentEmissiveCull(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER)
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.CULL)
                .setOverlayState(RenderStateShard.OVERLAY)
                .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
                .createCompositeState(false);

        return RenderType.create(
                "entity_translucent_emissive_cull",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityChromaticAberration(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_CHROMATIC_ABERRATION))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_chromatic_aberration",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityParallax(ParallaxRenderOptions parallaxRenderOptions) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> {
                    ShaderInstance shaderInstance = VortyLibShaders.ENTITY_PARALLAX;

                    Uniform speed = shaderInstance.getUniform("ParallaxSpeed");
                    if (speed != null) {
                        speed.set(parallaxRenderOptions.speed().getA(), parallaxRenderOptions.speed().getB());
                    }

                    Uniform rotation = shaderInstance.getUniform("ParallaxRotation");
                    if (rotation != null) {
                        rotation.set(parallaxRenderOptions.rotation());
                    }

                    Uniform rotationSpeed = shaderInstance.getUniform("ParallaxRotationSpeed");
                    if (rotationSpeed != null) {
                        rotationSpeed.set(parallaxRenderOptions.rotationSpeed());
                    }

                    Uniform scale = shaderInstance.getUniform("ParallaxScale");
                    if (scale != null) {
                        scale.set(parallaxRenderOptions.scale());
                    }

                    Uniform color = shaderInstance.getUniform("ParallaxColor");
                    if (color != null) {
                        color.set(parallaxRenderOptions.color().x, parallaxRenderOptions.color().y, parallaxRenderOptions.color().z, parallaxRenderOptions.color().w);
                    }

                    shaderInstance.apply();

                    return shaderInstance;
                }))
                .setTextureState(
                        RenderStateShard.MultiTextureStateShard.builder()
                                .add(parallaxRenderOptions.main(),false,false)
                                .add(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"), false, false)
                                .add(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/block/debug.png"), false, false)
                                .add(parallaxRenderOptions.mask(),false,false)
                                .build()
                )
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_translucent_parallax",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntitySpiral(ResourceLocation resourceLocation) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> VortyLibShaders.ENTITY_SPIRAL))
                .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_spiral",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static RenderType createEntityTieDye(TieDyeRenderOptions renderOptions) {
        RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                .setShaderState(new RenderStateShard.ShaderStateShard(() -> {
                    ShaderInstance shaderInstance = VortyLibShaders.ENTITY_TIE_DYE;

                    Uniform size = shaderInstance.getUniform("PaletteSize");
                    if (size != null) {
                        size.set(renderOptions.size());
                    }
                    Uniform colorOne = shaderInstance.getUniform("PaletteColor0");
                    if (colorOne != null) {
                        colorOne.set(renderOptions.colorOne().x, renderOptions.colorOne().y, renderOptions.colorOne().z);
                    }
                    Uniform colorTwo = shaderInstance.getUniform("PaletteColor1");
                    if (colorTwo != null) {
                        colorTwo.set(renderOptions.colorTwo().x, renderOptions.colorTwo().y, renderOptions.colorTwo().z);
                    }
                    Uniform colorThree = shaderInstance.getUniform("PaletteColor2");
                    if (colorThree != null) {
                        colorThree.set(renderOptions.colorThree().x, renderOptions.colorThree().y, renderOptions.colorThree().z);
                    }
                    Uniform colorFour = shaderInstance.getUniform("PaletteColor3");
                    if (colorFour != null) {
                        colorFour.set(renderOptions.colorFour().x, renderOptions.colorFour().y, renderOptions.colorFour().z);
                    }
                    Uniform colorFive = shaderInstance.getUniform("PaletteColor4");
                    if (colorFive != null) {
                        colorFive.set(renderOptions.colorFive().x, renderOptions.colorFive().y, renderOptions.colorFive().z);
                    }
                    Uniform colorSix = shaderInstance.getUniform("PaletteColor5");
                    if (colorSix != null) {
                        colorSix.set(renderOptions.colorSix().x, renderOptions.colorSix().y, renderOptions.colorSix().z);
                    }
                    Uniform colorSeven = shaderInstance.getUniform("PaletteColor6");
                    if (colorSeven != null) {
                        colorSeven.set(renderOptions.colorSeven().x, renderOptions.colorSeven().y, renderOptions.colorSeven().z);
                    }
                    Uniform colorEight = shaderInstance.getUniform("PaletteColor7");
                    if (colorEight != null) {
                        colorEight.set(renderOptions.colorEight().x, renderOptions.colorEight().y, renderOptions.colorEight().z);
                    }

                    shaderInstance.apply();

                    return shaderInstance;
                }))
                .setTextureState(new RenderStateShard.TextureStateShard(renderOptions.resourceLocation(), false, false))
                .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                .setCullState(RenderStateShard.NO_CULL)
                .setLightmapState(RenderStateShard.LIGHTMAP)
                .setOverlayState(RenderStateShard.OVERLAY)
                .createCompositeState(true);

        return RenderType.create(
                "entity_tie_dye",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                1536,
                true,
                true,
                compositeState
        );
    }

    public static void register() {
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
    }
}
