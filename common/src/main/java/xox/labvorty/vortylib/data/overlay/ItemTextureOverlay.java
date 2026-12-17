package xox.labvorty.vortylib.data.overlay;

import net.minecraft.resources.ResourceLocation;

import java.util.Objects;

public record ItemTextureOverlay(ResourceLocation texture, int color, float opacity) {
    public ItemTextureOverlay {
        Objects.requireNonNull(texture, "texture");
        color &= 0xFFFFFF;
        if (!Float.isFinite(opacity) || opacity < 0 || opacity > 1) {
            throw new IllegalArgumentException("Opacity must be between 0 and 1");
        }
    }

    public ItemTextureOverlay(ResourceLocation texture, int color) {
        this(texture, color, 1.0F);
    }
}
