package xox.labvorty.vortylib.platform;

import com.mojang.serialization.Codec;
import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

public class AttachmentRegistrar {
    @ExpectPlatform
    public static <T> DataAttachment<T> register(
            ResourceLocation id,
            Supplier<T> initializer,
            Codec<T> codec,
            StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec,
            boolean copyOnDeath
    ) {
        throw new AssertionError();
    }
}
