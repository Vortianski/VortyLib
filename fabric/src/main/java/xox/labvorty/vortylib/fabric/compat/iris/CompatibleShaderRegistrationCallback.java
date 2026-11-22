package xox.labvorty.vortylib.fabric.compat.iris;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.util.function.Consumer;

@FunctionalInterface
public interface CompatibleShaderRegistrationCallback {
    Event<CompatibleShaderRegistrationCallback> EVENT =
            EventFactory.createArrayBacked(
                    CompatibleShaderRegistrationCallback.class,
                    callbacks -> context -> {
                        for (CompatibleShaderRegistrationCallback callback : callbacks) {
                            callback.registerShaders(context);
                        }
                    }
            );

    void registerShaders(RegistrationContext context) throws IOException;

    interface RegistrationContext {
        void register(
                ResourceLocation id,
                VertexFormat vertexFormat,
                Consumer<ShaderInstance> callback
        ) throws IOException;
    }
}