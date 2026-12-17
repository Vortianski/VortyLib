package xox.labvorty.vortylib.data.overlay;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor.ABGR32;
import org.jetbrains.annotations.Nullable;
import xox.labvorty.vortylib.mixins.client.SpriteContentsAccessor;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ItemOverlayTextures {
    private static final int MAX_DIMENSION = 512;
    private static final int MAX_TEXTURES = 256;
    private static final long MAX_PIXELS = 4L * 1024 * 1024;
    private static final Map<Key, CachedTexture> CACHE = new LinkedHashMap<>();
    private static long pixels;
    private static long serial;

    public static void clear() {
        for (CachedTexture texture : CACHE.values()) {
            Minecraft.getInstance().getTextureManager().release(texture.location());
        }
        CACHE.clear();
        pixels = 0;
    }

    @Nullable
    static ResourceLocation sprite(TextureAtlasSprite sprite, ItemTextureOverlay overlay) {
        int width = sprite.contents().width();
        int height = sprite.contents().height();
        if (width <= 0 || height <= 0 || width > MAX_DIMENSION || height > MAX_DIMENSION) {
            return null;
        }

        Key key = new Key(sprite.contents().name(), width, height, overlay);
        CachedTexture cached = CACHE.get(key);
        if (cached != null) {
            return cached.location();
        }

        long size = (long) width * height;
        if (CACHE.size() >= MAX_TEXTURES || pixels + size > MAX_PIXELS) {
            return null;
        }

        NativeImage source = ((SpriteContentsAccessor)(Object)sprite.contents()).vortylib$getOriginalImage();
        if (source.getWidth() != width || source.getHeight() != height) {
            return null;
        }

        var resource = Minecraft.getInstance().getResourceManager().getResource(overlay.texture());
        if (resource.isEmpty()) {
            return null;
        }

        try (InputStream stream = resource.get().open(); NativeImage mask = NativeImage.read(stream)) {
            NativeImage output = blend(source, mask, overlay);
            ResourceLocation location = ResourceLocation.fromNamespaceAndPath("vortylib", "dynamic/item_overlay/" + serial++);
            Minecraft.getInstance().getTextureManager().register(location, new DynamicTexture(output));
            CACHE.put(key, new CachedTexture(location));
            pixels += size;
            return location;
        } catch (IOException exception) {
            return null;
        }
    }

    public static NativeImage blend(NativeImage source, NativeImage mask, ItemTextureOverlay overlay) {
        int width = source.getWidth();
        int height = source.getHeight();
        NativeImage output = new NativeImage(width, height, false);
        int color = overlay.color();
        float red = (color >> 16 & 255) / 255.0F;
        float green = (color >> 8 & 255) / 255.0F;
        float blue = (color & 255) / 255.0F;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int base = source.getPixelRGBA(x, y);
                int sample = mask.getPixelRGBA(
                        x * mask.getWidth() / width,
                        y * mask.getHeight() / height
                );
                float alpha = ABGR32.alpha(sample) / 255.0F * overlay.opacity();
                if (ABGR32.alpha(base) == 0 || alpha == 0) {
                    output.setPixelRGBA(x, y, base);
                    continue;
                }

                int r = Math.round(ABGR32.red(base) * (1 - alpha) + ABGR32.red(sample) * red * alpha);
                int g = Math.round(ABGR32.green(base) * (1 - alpha) + ABGR32.green(sample) * green * alpha);
                int b = Math.round(ABGR32.blue(base) * (1 - alpha) + ABGR32.blue(sample) * blue * alpha);
                output.setPixelRGBA(x, y, ABGR32.color(ABGR32.alpha(base), b, g, r));
            }
        }

        return output;
    }

    private record Key(ResourceLocation sprite, int width, int height, ItemTextureOverlay overlay) {}

    private record CachedTexture(ResourceLocation location) {}
}
