package xox.labvorty.vortylib.fabric_mixin.client;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.vortylib.data.creative_tab.ExpandableGroup;
import xox.labvorty.vortylib.data.creative_tab.ExpandableTabHolder;
import xox.labvorty.vortylib.data.creative_tab.ExpansionHelpers;

import java.util.Collection;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin {
    @Shadow
    private static CreativeModeTab selectedTab;

    @Shadow
    protected abstract void refreshCurrentTabContents(Collection<ItemStack> items);

    @Inject(method = "slotClicked", at = @At("HEAD"), cancellable = true)
    private void wp$onSlotClicked(Slot slot, int slotId, int mouseButton, ClickType clickType, CallbackInfo ci) {
        if (selectedTab == null || !((Object) selectedTab instanceof ExpandableTabHolder holder)) {
            return;
        }

        if (slot == null || clickType != ClickType.PICKUP || mouseButton != 0) {
            return;
        }

        ItemStack itemStack = slot.getItem();
        String groupId = ExpansionHelpers.getGroupID(itemStack);

        if (groupId == null) {
            return;
        }

        ExpandableGroup expandableGroup = holder.wp$getGroups().get(groupId);

        if (expandableGroup != null) {
            ExpansionHelpers.toggleExpanded(expandableGroup.icon);
            refreshCurrentTabContents(selectedTab.getDisplayItems());
            ci.cancel();
        }
    }
}
