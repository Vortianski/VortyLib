package xox.labvorty.vortylib.fabric_mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.shaders.Program;
import net.fabricmc.fabric.impl.client.rendering.FabricShaderProgram;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xox.labvorty.vortylib.fabric.compat.iris.CompatibleShaderInstance;

@Mixin(ShaderInstance.class)
public class ShaderInstanceMixin {
    @Shadow
    @Final
    private String name;

    @WrapOperation(
            method = "<init>",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/resources/ResourceLocation;withDefaultNamespace(Ljava/lang/String;)Lnet/minecraft/resources/ResourceLocation;"),
            allow = 1
    )
    private ResourceLocation vortylib$modifyIdentifier(
            String string,
            Operation<ResourceLocation> original
    ) {
        if ((Object) this instanceof CompatibleShaderInstance) {
            return CompatibleShaderInstance.rewriteAsId(string, name);
        }

        return original.call(string);
    }

    @ModifyVariable(
            method = "getOrCreate",
            at = @At("STORE"),
            ordinal = 1
    )
    private static String vortylib$modifyStageID(
            String id,
            ResourceProvider factory,
            Program.Type type,
            String name
    ) {
        if (id.contains(String.valueOf(ResourceLocation.NAMESPACE_SEPARATOR))) {
            ResourceLocation parsed = ResourceLocation.tryParse(id);

            if (parsed != null) {
                return parsed.toString();
            }
        }

        return id;
    }

    @WrapOperation(
            method = "getOrCreate",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/resources/ResourceLocation;withDefaultNamespace(Ljava/lang/String;)Lnet/minecraft/resources/ResourceLocation;"),
            allow = 1
    )
    private static ResourceLocation vortylib$modifyNonMinecraftID(
            String string,
            Operation<ResourceLocation> original
    ) {
        if (string.contains(String.valueOf(ResourceLocation.NAMESPACE_SEPARATOR))) {
            return ResourceLocation.parse(string);
        }

        return original.call(string);
    }
}
