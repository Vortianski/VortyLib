package xox.labvorty.vortylib.mixins;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagLoader;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.vortylib.utilities.VortyLibUtilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Mixin(TagLoader.class)
public class TagLoaderMixin {
    @Shadow
    @Final
    private String directory;

    @Inject(method = "load", at = @At("RETURN"))
    private void vortylib$load(
            ResourceManager resourceManager,
            CallbackInfoReturnable<Map<ResourceLocation, List<TagLoader.EntryWithSource>>> cir
    ) {
        Map<ResourceLocation, List<TagLoader.EntryWithSource>> tags = cir.getReturnValue();

        VortyLibUtilities.collect(directory).forEach((tag, entries) -> {
            List<TagLoader.EntryWithSource> tagEntries =
                    tags.computeIfAbsent(tag, key -> new ArrayList<>());

            for (ResourceLocation entry : entries) {
                tagEntries.add(new TagLoader.EntryWithSource(
                        TagEntry.element(entry),
                        "vortylib"
                ));
            }
        });
    }
}
