package xox.labvorty.vortylib.fabric_mixin_helpers;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public interface CompatibleShaderInstance {

    void vortylib$setShaderId(ResourceLocation id);

    @Nullable
    ResourceLocation vortylib$getShaderId();

    boolean vortylib$shouldSkipIris();
}