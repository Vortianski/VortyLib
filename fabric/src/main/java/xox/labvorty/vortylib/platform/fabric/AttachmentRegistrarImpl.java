package xox.labvorty.vortylib.platform.fabric;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import xox.labvorty.vortylib.platform.DataAttachment;

import java.util.function.Supplier;

public final class AttachmentRegistrarImpl {
    @SuppressWarnings({"UnstableApiUsage", "deprecation"})
    public static <T> DataAttachment<T> register(
            ResourceLocation id,
            Supplier<T> initializer,
            Codec<T> codec,
            StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec,
            boolean copyOnDeath
    ) {
        AttachmentRegistry.Builder<T> builder = AttachmentRegistry.<T>builder().initializer(initializer);

        if (codec != null) {
            builder.persistent(codec);
        }

        if (streamCodec != null) {
            builder.syncWith(
                    streamCodec,
                    AttachmentSyncPredicate.targetOnly()
            );
        }

        if (copyOnDeath) {
            builder.copyOnDeath();
        }

        AttachmentType<T> type = builder.buildAndRegister(id);

        return new DataAttachment<T>() {
            @Override
            public T get(Entity entity) {
                return entity.getAttachedOrCreate(type);
            }

            @Override
            public void set(Entity entity, T value) {
                entity.setAttached(type, value);
            }

            @Override
            public boolean has(Entity entity) {
                return entity.hasAttached(type);
            }

            @Override
            public void remove(Entity entity) {
                entity.removeAttached(type);
            }
        };
    }
}