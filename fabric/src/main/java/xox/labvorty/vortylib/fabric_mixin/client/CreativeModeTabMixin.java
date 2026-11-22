
package xox.labvorty.vortylib.fabric_mixin.client;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.vortylib.data.creative_tab.ExpandableCreativeTab;
import xox.labvorty.vortylib.data.creative_tab.ExpandableGroup;
import xox.labvorty.vortylib.data.creative_tab.ExpandableTabHolder;
import xox.labvorty.vortylib.data.creative_tab.ExpansionHelpers;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mixin(CreativeModeTab.class)
public class CreativeModeTabMixin implements ExpandableTabHolder {
    @Unique
    private Map<String, ExpandableGroup> wp$groups = new LinkedHashMap<>();

    @Unique
    private List<ExpandableCreativeTab.TabEntry> wp$entries = List.of();

    @Override
    public Map<String, ExpandableGroup> wp$getGroups() {
        if (this.wp$groups == null) {
            this.wp$groups = new LinkedHashMap<>();
        }

        return this.wp$groups;
    }

    @Override
    public List<ExpandableCreativeTab.TabEntry> wp$getEntries() {
        if (this.wp$entries == null) {
            this.wp$entries = List.of();
        }

        return this.wp$entries;
    }

    @Override
    public void wp$setGroups(Map<String, ExpandableGroup> groups) {
        this.wp$groups = new LinkedHashMap<>(groups);
    }

    @Override
    public void wp$setEntries(List<ExpandableCreativeTab.TabEntry> entries) {
        this.wp$entries = List.copyOf(entries);
    }

    @Inject(method = "getDisplayItems", at = @At("RETURN"), cancellable = true)
    private void wp$expandableDisplayItems(CallbackInfoReturnable<Collection<ItemStack>> cir) {
        List<ExpandableCreativeTab.TabEntry> entries = this.wp$getEntries();

        if (entries.isEmpty()) {
            return;
        }

        List<ItemStack> items = new ArrayList<>();

        for (ExpandableCreativeTab.TabEntry entry : entries) {
            if (entry instanceof ExpandableCreativeTab.TabEntry.Single single) {
                items.add(single.stack().copy());
            } else if (entry instanceof ExpandableCreativeTab.TabEntry.Group groupEntry) {
                ExpandableGroup group = this.wp$getGroups().get(groupEntry.id());

                if (group == null) {
                    continue;
                }

                items.add(group.icon.copy());

                if (ExpansionHelpers.isExpanded(group.icon)) {
                    for (ItemStack stack : group.items) {
                        items.add(stack.copy());
                    }
                }
            }
        }

        items.addAll(cir.getReturnValue());
        cir.setReturnValue(items);
    }

    @Inject(method = "hasAnyItems", at = @At("RETURN"), cancellable = true)
    private void wp$expandableHasAnyItems(CallbackInfoReturnable<Boolean> cir) {
        if (!this.wp$entries.isEmpty()) {
            cir.setReturnValue(true);
        }
    }
}
