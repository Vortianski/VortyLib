package xox.labvorty.vortylib.platform.neoforge;

import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import xox.labvorty.vortylib.platform.DataAttachment;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class AttachmentRegistrarImpl {
    private static final Map<ResourceLocation, Supplier<AttachmentType<?>>> ATTACHMENTS = new LinkedHashMap<>();
    private static boolean registered = false;

    public static <T> DataAttachment<T> register(
            ResourceLocation id,
            Supplier<T> initializer,
            Codec<T> codec,
            StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec,
            boolean copyOnDeath
    ) {
        if (registered) {
            throw new IllegalStateException(
                    "Cannot register attachment after registration: " + id
            );
        }

        if (ATTACHMENTS.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Attachment already registered: " + id
            );
        }

        ATTACHMENTS.put(id, () -> {
            AttachmentType.Builder<T> builder = AttachmentType.builder(initializer);

            if (codec != null) {
                builder.serialize(codec);
            }

            if (streamCodec != null) {
                builder.sync(
                        (holder, player) -> holder == player,
                        streamCodec
                );
            }

            if (copyOnDeath) {
                builder.copyOnDeath();
            }

            return builder.build();
        });

        DeferredHolder<AttachmentType<?>, AttachmentType<T>> type =
                DeferredHolder.create(
                        NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                        id
                );

        return new DataAttachment<T>() {

            @Override
            public T get(Entity entity) {
                return entity.getData(type.get());
            }

            @Override
            public void set(Entity entity, T value) {
                entity.setData(type.get(), value);
            }

            @Override
            public boolean has(Entity entity) {
                return entity.hasData(type.get());
            }

            @Override
            public void remove(Entity entity) {
                entity.removeData(type.get());
            }
        };
    }

    private static void registerAttachments(RegisterEvent event) {
        if (!event.getRegistryKey().equals(
                NeoForgeRegistries.Keys.ATTACHMENT_TYPES
        )) {
            return;
        }

        registered = true;

        ATTACHMENTS.forEach((id, supplier) ->
                event.register(
                        NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                        id,
                        supplier
                )
        );

        ATTACHMENTS.clear();
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(
                AttachmentRegistrarImpl::registerAttachments
        );
    }
}