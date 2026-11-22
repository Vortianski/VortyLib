package xox.labvorty.vortylib.fabric.compat.iris;

import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceProvider;

import java.io.IOException;

public class CompatibleShaderInstance extends ShaderInstance {
    public CompatibleShaderInstance(ResourceProvider resourceProvider, String string, VertexFormat vertexFormat) throws IOException {
        super(resourceProvider, string, vertexFormat);
    }

    public static ResourceLocation rewriteAsId(String input, String containedId) {
        ResourceLocation contained = ResourceLocation.parse(containedId);
        String path = input.replace(containedId, contained.getPath());
        ResourceLocation parsed = ResourceLocation.tryParse(path);

        if (parsed != null && path.indexOf(ResourceLocation.NAMESPACE_SEPARATOR) >= 0) {
            return parsed;
        }

        return ResourceLocation.fromNamespaceAndPath(
                contained.getNamespace(),
                path
        );
    }

    public boolean iris$shouldSkipThis() {
        return false;
    }
}
