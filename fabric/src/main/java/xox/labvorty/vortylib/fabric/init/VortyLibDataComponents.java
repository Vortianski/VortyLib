package xox.labvorty.vortylib.fabric.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.vortylib.VortyLibMod;

public class VortyLibDataComponents {
    public static DataComponentType<String> GROUP_COMPONENT = register(
            "group_component",
            DataComponentType.<String>builder()
                    .persistent(Codec.STRING)
    );
    public static DataComponentType<String> GROUP_ITEM_COMPONENT = register(
            "group_item_component",
            DataComponentType.<String>builder()
                    .persistent(Codec.STRING)
    );

    private static <T extends Object> DataComponentType<T> register(String name, DataComponentType.Builder<T> builder) {
        return Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                ResourceLocation.fromNamespaceAndPath(VortyLibMod.MOD_ID, name),
                builder.build()
        );
    }

    public static void register() {}
}
