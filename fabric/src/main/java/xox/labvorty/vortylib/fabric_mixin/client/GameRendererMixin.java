
package xox.labvorty.vortylib.fabric_mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Pair;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.vortylib.fabric.compat.iris.CompatibleShaderInstance;
import xox.labvorty.vortylib.fabric.compat.iris.CompatibleShaderRegistrationCallback;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(
            method = "reloadShaders",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/GameRenderer;loadBlurEffect(Lnet/minecraft/server/packs/resources/ResourceProvider;)V"
            )
    )
    private void vortylib$registerShaders(
            ResourceProvider resourceProvider,
            CallbackInfo ci,
            @Local(ordinal = 1) List<Pair<ShaderInstance, Consumer<ShaderInstance>>> programs
    ) throws IOException {
        CompatibleShaderRegistrationCallback.RegistrationContext context =
                (id, vertexFormat, callback) -> {
                    ShaderInstance shader = new CompatibleShaderInstance(
                            resourceProvider,
                            id.toString(),
                            vertexFormat
                    );

                    programs.add(Pair.of(shader, callback));
                };

        CompatibleShaderRegistrationCallback.EVENT.invoker().registerShaders(context);
    }
}
