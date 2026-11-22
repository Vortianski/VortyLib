package xox.labvorty.vortylib.neo_compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.EmiStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.vortylib.compat.emi.EmiHelper;

import java.util.HashSet;
import java.util.Set;

@EmiEntrypoint
public class EmiCompat implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        Set<Item> registeredItems = new HashSet<>();

        for (ItemStack itemStack : EmiHelper.items) {
            Item item = itemStack.getItem();

            if (registeredItems.add(item)) {
                registry.addEmiStack(EmiStack.of(item.getDefaultInstance()));
            }
        }
    }
}
