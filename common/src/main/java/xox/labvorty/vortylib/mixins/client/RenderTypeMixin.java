package xox.labvorty.vortylib.mixins.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xox.labvorty.vortylib.mixin_helpers.RenderTypeAccessor;

@Mixin(RenderType.class)
public class RenderTypeMixin implements RenderTypeAccessor {
    private ResourceLocation textResource;

    @ModifyReturnValue(method = "text", at = @At("RETURN"))
    private static RenderType modifyText(RenderType renderType, ResourceLocation resourceLocation) {
        ((RenderTypeAccessor)renderType).setResourceLocation(resourceLocation);

        return renderType;
    }

    @Override
    public void setResourceLocation(ResourceLocation resourceLocation) {
        this.textResource = resourceLocation;
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return textResource;
    }
}
