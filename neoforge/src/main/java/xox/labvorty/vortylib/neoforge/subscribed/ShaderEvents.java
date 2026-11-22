package xox.labvorty.vortylib.neoforge.subscribed;

import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import xox.labvorty.vortylib.init.VortyLibShaders;
import xox.labvorty.vortylib.neoforge.compat.iris.CompatibleShaderInstance;

import java.io.IOException;

@EventBusSubscriber
public class ShaderEvents {
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void register(RegisterShadersEvent event) {
        try {
            VortyLibShaders.ENTITY_END_PORTAL = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_end_portal"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_END_PORTAL, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");
                Uniform layers = shaderInstance.getUniform("EndPortalLayers");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                if (layers != null) {
                    layers.set(15);
                }

                VortyLibShaders.ENTITY_END_PORTAL.apply();
            });

            VortyLibShaders.ENTITY_TRANSLUCENT_MASK = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_translucent_mask"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_TRANSLUCENT_MASK, shaderInstance -> {
                VortyLibShaders.ENTITY_TRANSLUCENT_MASK.apply();
            });

            VortyLibShaders.ENTITY_NEGATIVE = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_negative"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_NEGATIVE, shaderInstance -> {
                VortyLibShaders.ENTITY_NEGATIVE.apply();
            });

            VortyLibShaders.ENTITY_TRUE_NEGATIVE = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_true_negative"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_TRUE_NEGATIVE, shaderInstance -> {
                VortyLibShaders.ENTITY_TRUE_NEGATIVE.apply();
            });

            VortyLibShaders.ENTITY_CRYSTAL = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_crystal"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_CRYSTAL, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("Time");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                VortyLibShaders.ENTITY_CRYSTAL.apply();
            });

            VortyLibShaders.ENTITY_STATIC_NOISE = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_static_noise"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_STATIC_NOISE, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");
                Uniform layers = shaderInstance.getUniform("StaticLayers");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                if (layers != null) {
                    layers.set(15);
                }

                VortyLibShaders.ENTITY_STATIC_NOISE.apply();
            });

            VortyLibShaders.ENTITY_POLYCHROMATIC = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_polychromatic"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_POLYCHROMATIC, shaderInstance -> {
                VortyLibShaders.ENTITY_POLYCHROMATIC.apply();
            });

            VortyLibShaders.ENTITY_NEBULA = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_nebula"),
                    DefaultVertexFormat.NEW_ENTITY);
            event.registerShader(VortyLibShaders.ENTITY_NEBULA, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                VortyLibShaders.ENTITY_NEBULA.apply();
            });

            VortyLibShaders.ENTITY_CHROMATIC_ABERRATION = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_chromatic_aberration"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_CHROMATIC_ABERRATION, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                VortyLibShaders.ENTITY_CHROMATIC_ABERRATION.apply();
            });

            VortyLibShaders.ENTITY_PARALLAX = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_translucent_parallax"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_PARALLAX, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");
                Uniform screenSize = shaderInstance.getUniform("ScreenSize");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                if (VortyLibShaders.window != null) {
                    if (screenSize != null) {
                        screenSize.set((float)VortyLibShaders.window.getWidth(), (float)VortyLibShaders.window.getHeight());
                    }
                }

                VortyLibShaders.ENTITY_PARALLAX.apply();
            });

            VortyLibShaders.ENTITY_COLORED_GLINT = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_colored_glint"),
                    DefaultVertexFormat.POSITION_TEX
            );
            event.registerShader(VortyLibShaders.ENTITY_COLORED_GLINT, shaderInstance -> {
                Uniform alpha = shaderInstance.GLINT_ALPHA;

                if (alpha != null) {
                    alpha.set(RenderSystem.getShaderGlintAlpha());
                }

                VortyLibShaders.ENTITY_COLORED_GLINT.apply();
            });

            VortyLibShaders.ENTITY_SPIRAL = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_spiral"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_SPIRAL, shaderInstance -> {
                Uniform gameTime = VortyLibShaders.ENTITY_SPIRAL.GAME_TIME;
                Uniform screenSize = VortyLibShaders.ENTITY_SPIRAL.getUniform("ScreenSize");

                if (gameTime != null) {
                    gameTime.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                if (screenSize != null && VortyLibShaders.window != null) {
                    screenSize.set((float)VortyLibShaders.window.getWidth(), (float)VortyLibShaders.window.getHeight());
                }

                VortyLibShaders.ENTITY_SPIRAL.apply();
            });

            VortyLibShaders.ENTITY_TIE_DYE = new CompatibleShaderInstance(
                    event.getResourceProvider(),
                    ResourceLocation.fromNamespaceAndPath("vortylib", "entity_tie_dye"),
                    DefaultVertexFormat.NEW_ENTITY
            );
            event.registerShader(VortyLibShaders.ENTITY_TIE_DYE, shaderInstance -> {
                Uniform time = shaderInstance.getUniform("GameTime");

                if (time != null) {
                    time.set((float)VortyLibShaders.renderTime + VortyLibShaders.renderFrame);
                }

                shaderInstance.apply();
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @SubscribeEvent
    public static void clientTick(ClientTickEvent.Post event) {
        if (!Minecraft.getInstance().isPaused() ) {
            ++VortyLibShaders.renderTime;
        }
    }

    @SubscribeEvent
    public static void renderTick(RenderFrameEvent.Pre event) {
        if (!Minecraft.getInstance().isPaused()) {
            VortyLibShaders.renderFrame = event.getPartialTick().getGameTimeDeltaTicks();
            VortyLibShaders.window = Minecraft.getInstance().getWindow();
        }
    }
}
