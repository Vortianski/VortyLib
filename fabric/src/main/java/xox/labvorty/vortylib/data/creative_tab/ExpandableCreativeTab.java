
package xox.labvorty.vortylib.data.creative_tab;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.vortylib.compat.emi.EmiHelper;
import xox.labvorty.vortylib.fabric.init.VortyLibDataComponents;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class ExpandableCreativeTab {
    public static Builder builder() {
        return new Builder(CreativeModeTab.Row.TOP, 0);
    }

    public static Builder builder(CreativeModeTab.Row row, int column) {
        return new Builder(row, column);
    }

    public sealed interface TabEntry {
        record Single(ItemStack stack) implements TabEntry {}
        record Group(String id) implements TabEntry {}
    }

    public static class Builder {
        private final CreativeModeTab.Builder inner;
        private final List<TabEntry> entries = new ArrayList<>();
        private final Map<String, ExpandableGroup> groups = new LinkedHashMap<>();

        public Builder(CreativeModeTab.Row row, int column) {
            this.inner = CreativeModeTab.builder(row, column);
        }

        public Builder addItem(ItemStack item) {
            entries.add(new TabEntry.Single(item.copy()));
            return this;
        }

        public Builder addItems(List<ItemStack> items) {
            for (ItemStack item : items) {
                addItem(item);
            }

            return this;
        }

        public Builder addItems(ItemStack... items) {
            return addItems(List.of(items));
        }

        public Builder addGroup(String id, ItemStack icon, List<ItemStack> items) {
            if (groups.containsKey(id)) {
                throw new IllegalStateException("Duplicate group id registered on this tab: " + id);
            }

            ItemStack taggedIcon = icon.copy();
            taggedIcon.set(VortyLibDataComponents.GROUP_COMPONENT, id);
            taggedIcon.set(VortyLibDataComponents.GROUP_ITEM_COMPONENT, id);

            List<ItemStack> taggedItems = items.stream()
                    .map(ItemStack::copy)
                    .peek(stack -> stack.set(
                            VortyLibDataComponents.GROUP_ITEM_COMPONENT,
                            id
                    ))
                    .toList();

            EmiHelper.items.addAll(items);

            groups.put(id, new ExpandableGroup(taggedIcon, taggedItems));
            entries.add(new TabEntry.Group(id));

            return this;
        }

        public Builder title(Component title) {
            inner.title(title);
            return this;
        }

        public Builder icon(Supplier<ItemStack> icon) {
            inner.icon(icon);
            return this;
        }

        public Builder displayItems(CreativeModeTab.DisplayItemsGenerator generator) {
            inner.displayItems(generator);
            return this;
        }

        public CreativeModeTab build() {
            CreativeModeTab tab = inner.build();

            ExpandableTabHolder holder = (ExpandableTabHolder) (Object) tab;
            holder.wp$setGroups(new LinkedHashMap<>(groups));
            holder.wp$setEntries(List.copyOf(entries));

            return tab;
        }
    }
}
