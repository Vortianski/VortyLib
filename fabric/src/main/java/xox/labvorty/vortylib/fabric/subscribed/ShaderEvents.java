package xox.labvorty.vortylib.fabric.subscribed;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.vortylib.VortyLibMod;
import xox.labvorty.vortylib.fabric.compat.iris.CompatibleShaderRegistrationCallback;
import xox.labvorty.vortylib.init.VortyLibShaders;

import java.io.IOException;

public class ShaderEvents {
    private static boolean registered = false;

    public static void register() {
        if (registered) return;
        registered = true;
        CompatibleShaderRegistrationCallback.EVENT.register(context -> {
            try {
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID,"entity_end_portal"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_END_PORTAL = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_translucent_mask"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_TRANSLUCENT_MASK = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_negative"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_NEGATIVE = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_true_negative"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_TRUE_NEGATIVE = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_crystal"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_CRYSTAL = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_static_noise"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_STATIC_NOISE = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_polychromatic"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_POLYCHROMATIC = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_nebula"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_NEBULA = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_chromatic_aberration"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_CHROMATIC_ABERRATION = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_translucent_parallax"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_PARALLAX = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_colored_glint"), DefaultVertexFormat.POSITION_TEX, shaderInstance -> VortyLibShaders.ENTITY_COLORED_GLINT = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_spiral"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_SPIRAL = shaderInstance);
                context.register(ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, "entity_tie_dye"), DefaultVertexFormat.NEW_ENTITY, shaderInstance -> VortyLibShaders.ENTITY_TIE_DYE = shaderInstance);
            } catch (IOException e) {
                throw new IllegalStateException("Unable to register core shaders for WeaversParadise", e);
            }
        });
    }
}
