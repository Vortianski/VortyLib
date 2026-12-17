package xox.labvorty.vortylib.data.overlay;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public final class ItemTextureOverlayRegistry {
    private static final Map<ResourceLocation, Function<ItemStack, ItemTextureOverlay>> PROVIDERS = new LinkedHashMap<>();

    public static void register(ResourceLocation id, Function<ItemStack, ItemTextureOverlay> provider) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(provider, "provider");
        if (PROVIDERS.putIfAbsent(id, provider) != null) {
            throw new IllegalArgumentException("Duplicate item overlay provider: " + id);
        }
    }

    @Nullable
    public static ItemTextureOverlay resolve(ItemStack stack) {
        if (stack.isEmpty()) {
            return null;
        }

        for (Function<ItemStack, ItemTextureOverlay> provider : PROVIDERS.values()) {
            ItemTextureOverlay overlay = provider.apply(stack);
            if (overlay != null && overlay.opacity() > 0) {
                return overlay;
            }
        }

        return null;
    }
}
