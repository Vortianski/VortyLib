package xox.labvorty.vortylib.mixins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.vortylib.data.overlay.ItemOverlayRenderer;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    private static final String RENDER = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V";

    @Inject(method = RENDER, at = @At("HEAD"))
    private void vortylib$itemOverlayBegin(
            ItemStack stack,
            ItemDisplayContext ctx,
            boolean left,
            PoseStack pose,
            MultiBufferSource buf,
            int light,
            int overlay,
            BakedModel model,
            CallbackInfo ci
    ) {
        ItemOverlayRenderer.begin(stack, buf);
    }

    @Inject(method = RENDER, at = @At("RETURN"))
    private void vortylib$itemOverlayEnd(
            ItemStack stack,
            ItemDisplayContext ctx,
            boolean left,
            PoseStack pose,
            MultiBufferSource buf,
            int light,
            int overlay,
            BakedModel model,
            CallbackInfo ci
    ) {
        ItemOverlayRenderer.end();
    }

    @ModifyArg(method = RENDER,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderModelLists(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;IILcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V"
            ),
            index = 5
    )
    private VertexConsumer vortylib$itemOverlayQuads(VertexConsumer vc) {
        return ItemOverlayRenderer.quads(vc);
    }

}
