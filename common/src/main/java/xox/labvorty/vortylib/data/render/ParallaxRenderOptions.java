package xox.labvorty.vortylib.data.render;

import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;
import oshi.util.tuples.Pair;

public record ParallaxRenderOptions(ResourceLocation main, ResourceLocation mask, Pair<Float, Float> speed, float rotation, float rotationSpeed, float scale, Vector4f color) {
    public ParallaxRenderOptions(
            ResourceLocation resourceLocation,
            ResourceLocation maskLocation,
            Pair<Float, Float> speed,
            float rotation,
            float rotationSpeed,
            float scale
    ) {
        this(resourceLocation, maskLocation, speed, rotation, rotationSpeed, scale, new Vector4f(1, 1, 1, 1));
    }
}