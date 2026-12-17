package xox.labvorty.vortylib.data.overlay;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class ItemOverlayRenderer {
    private static final ThreadLocal<Deque<RenderContext>> CONTEXTS = ThreadLocal.withInitial(ArrayDeque::new);

    public static void begin(ItemStack stack, MultiBufferSource buffers) {
        ItemTextureOverlay overlay = stack.hasFoil() ? null : ItemTextureOverlayRegistry.resolve(stack);
        CONTEXTS.get().push(new RenderContext(buffers, overlay, new ArrayList<>()));
    }

    public static VertexConsumer quads(VertexConsumer original) {
        RenderContext context = CONTEXTS.get().peek();
        if (context == null || context.overlay() == null) {
            return original;
        }
        return new OverlayConsumer(original, context);
    }

    public static void end() {
        Deque<RenderContext> contexts = CONTEXTS.get();
        RenderContext context = contexts.poll();
        if (contexts.isEmpty()) {
            CONTEXTS.remove();
        }
        if (context == null) {
            return;
        }

        for (PendingQuad quad : context.pending()) {
            VertexConsumer target = context.buffers().getBuffer(
                    RenderType.itemEntityTranslucentCull(quad.texture())
            );

            new LocalUvConsumer(target, quad.quad().getSprite()).putBulkData(
                    quad.pose(), quad.quad(), quad.brightness(), quad.red(), quad.green(),
                    quad.blue(), quad.alpha(), quad.lights(), quad.overlay(), quad.readAlpha()
            );
        }
    }

    private record RenderContext(MultiBufferSource buffers, ItemTextureOverlay overlay, List<PendingQuad> pending) {
    }

    private record PendingQuad(
            ResourceLocation texture,
            PoseStack.Pose pose,
            BakedQuad quad,
            float[] brightness,
            float red,
            float green,
            float blue,
            float alpha,
            int[] lights,
            int overlay,
            boolean readAlpha
    ) {}

    private static class ForwardingConsumer implements VertexConsumer {
        protected final VertexConsumer target;

        private ForwardingConsumer(VertexConsumer target) {
            this.target = target;
        }

        @Override
        public @NotNull VertexConsumer addVertex(float x, float y, float z) {
            target.addVertex(x, y, z);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setColor(int red, int green, int blue, int alpha) {
            target.setColor(red, green, blue, alpha);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv(float u, float v) {
            target.setUv(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv1(int u, int v) {
            target.setUv1(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setUv2(int u, int v) {
            target.setUv2(u, v);
            return this;
        }

        @Override
        public @NotNull VertexConsumer setNormal(float x, float y, float z) {
            target.setNormal(x, y, z);
            return this;
        }
    }

    private static final class OverlayConsumer extends ForwardingConsumer {
        private final RenderContext context;

        private OverlayConsumer(VertexConsumer original, RenderContext context) {
            super(original);
            this.context = context;
        }

        @Override
        public void putBulkData(
                PoseStack.Pose pose,
                BakedQuad quad,
                float[] brightness,
                float red,
                float green,
                float blue,
                float alpha,
                int[] lights,
                int overlay,
                boolean readAlpha
        ) {
            ResourceLocation texture = ItemOverlayTextures.sprite(quad.getSprite(), context.overlay());
            if (texture == null) {
                target.putBulkData(pose, quad, brightness, red, green, blue, alpha, lights, overlay, readAlpha);
                return;
            }

            context.pending().add(new PendingQuad(texture, pose.copy(), quad, brightness.clone(),
                    red, green, blue, alpha, lights.clone(), overlay, readAlpha));
        }
    }

    private static final class LocalUvConsumer extends ForwardingConsumer {
        private final float u0;
        private final float v0;
        private final float du;
        private final float dv;

        private LocalUvConsumer(VertexConsumer target, TextureAtlasSprite sprite) {
            super(target);
            u0 = sprite.getU0();
            v0 = sprite.getV0();
            du = Math.max(1.0E-6F, sprite.getU1() - u0);
            dv = Math.max(1.0E-6F, sprite.getV1() - v0);
        }

        @Override
        public @NotNull VertexConsumer setUv(float u, float v) {
            target.setUv((u - u0) / du, (v - v0) / dv);
            return this;
        }

        @Override
        public void addVertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float nx, float ny, float nz) {
            target.addVertex(x, y, z, color, (u - u0) / du, (v - v0) / dv, overlay, light, nx, ny, nz);
        }
    }
}
