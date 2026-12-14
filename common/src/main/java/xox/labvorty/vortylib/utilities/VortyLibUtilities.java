package xox.labvorty.vortylib.utilities;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;

import java.util.*;
import java.util.function.Predicate;

public class VortyLibUtilities {
    public static final HashMap<TagKey<Item>, List<Predicate<Item>>> ITEM_TAGS = new HashMap<>();
    public static final HashMap<TagKey<Block>, List<Predicate<Block>>> BLOCK_TAGS = new HashMap<>();

    public static void addItem(TagKey<Item> tagKey, Item item) {
        addItems(tagKey, c -> c == item);
    }

    public static void addItems(TagKey<Item> tagKey, Class<?> cl) {
        addItems(tagKey, cl::isInstance);
    }

    public static void addBlockItems(TagKey<Item> tagKey, Block block) {
        addItems(tagKey, cl -> {
            if (cl instanceof BlockItem blockItem) {
                return blockItem.getBlock() == block;
            }

            return false;
        });
    }

    public static void addBlockItems(TagKey<Item> tagKey, Class<? extends Block> blockClass) {
        addItems(tagKey, item -> {
            if (item instanceof BlockItem blockItem) {
                return blockClass.isInstance(blockItem.getBlock());
            }

            return false;
        });
    }

    public static void addItems(TagKey<Item> tagKey, Predicate<Item> itemPredicate) {
        ITEM_TAGS.computeIfAbsent(tagKey, key -> new ArrayList<>())
                .add(itemPredicate);
    }

    public static void addBlock(TagKey<Block> tag, Block block) {
        addBlocks(tag, candidate -> candidate == block);
    }

    public static void addBlocks(TagKey<Block> tag, Class<? extends Block> type) {
        addBlocks(tag, type::isInstance);
    }

    public static void addBlocks(TagKey<Block> tag, Predicate<Block> predicate) {
        BLOCK_TAGS.computeIfAbsent(tag, key -> new ArrayList<>())
                .add(predicate);
    }

    public static Map<ResourceLocation, Set<ResourceLocation>> collectItems() {
        Map<ResourceLocation, Set<ResourceLocation>> result = new HashMap<>();

        ITEM_TAGS.forEach((tag, predicates) -> {
            Set<ResourceLocation> entries = result.computeIfAbsent(
                    tag.location(), key -> new HashSet<>()
            );

            BuiltInRegistries.ITEM.forEach(item -> {
                if (predicates.stream().anyMatch(predicate -> predicate.test(item))) {
                    entries.add(BuiltInRegistries.ITEM.getKey(item));
                }
            });
        });

        return result;
    }

    public static Map<ResourceLocation, Set<ResourceLocation>> collectBlocks() {
        Map<ResourceLocation, Set<ResourceLocation>> result = new HashMap<>();

        BLOCK_TAGS.forEach((tag, predicates) -> {
            Set<ResourceLocation> entries = result.computeIfAbsent(
                    tag.location(), key -> new HashSet<>()
            );

            BuiltInRegistries.BLOCK.forEach(block -> {
                if (predicates.stream().anyMatch(predicate -> predicate.test(block))) {
                    entries.add(BuiltInRegistries.BLOCK.getKey(block));
                }
            });
        });

        return result;
    }

    public static Map<ResourceLocation, Set<ResourceLocation>> collect(String directory) {
        if (directory.equals("tags/" + Registries.BLOCK.location().getPath())) {
            return collectBlocks();
        }

        if (directory.equals("tags/" + Registries.ITEM.location().getPath())) {
            return collectItems();
        }

        return Map.of();
    }

    public static void tryInsertOrDrop(Player player, ItemStack stack) {
        if (stack.isEmpty()) return;

        ItemStack stackCopy = stack.copy();
        int totalCountBefore = player.getInventory().items.stream()
                .filter(s -> !s.isEmpty())
                .mapToInt(ItemStack::getCount)
                .sum();

        if (!player.getInventory().add(stackCopy)) {
            player.drop(stack, false);
        } else {
            int totalCountAfter = player.getInventory().items.stream()
                    .filter(s -> !s.isEmpty())
                    .mapToInt(ItemStack::getCount)
                    .sum();

            if (totalCountBefore == totalCountAfter) {
                player.drop(stack, false);
            }
        }
    }

    public static boolean isKeyOfKeysDown(List<Integer> keys) {
        for (Integer key : keys) {
            if (InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), key)) {
                return true;
            }
        }

        return false;
    }

    public static boolean isSimpleBlockItem(ItemStack stack) {
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return false;
        }

        Block block = blockItem.getBlock();
        BlockState defaultState = block.defaultBlockState();

        if (block instanceof StairBlock || block instanceof SlabBlock) {
            return true;
        }

        return isFullCube(defaultState);
    }

    private static boolean isFullCube(BlockState state) {
        VoxelShape shape = state.getShape(EmptyBlockGetter.INSTANCE, BlockPos.ZERO, CollisionContext.empty());

        return Block.isShapeFullBlock(shape);
    }

    public static Component createHoldBar(int ticks, int maxTicks) {
        int bars = 40;
        int filled = Math.min(bars, (ticks * bars) / maxTicks);

        MutableComponent component = Component.empty();

        component.append(Component.literal("[").withStyle(ChatFormatting.DARK_GRAY));

        for (int i = 0; i < bars; i++) {
            if (i < filled) {
                component.append(Component.literal("|")
                        .withStyle(ChatFormatting.GRAY));
            } else {
                component.append(Component.literal("|")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
        }

        component.append(Component.literal("]").withStyle(ChatFormatting.DARK_GRAY));

        return component;
    }

    public static void serializeVector3f(CompoundTag compoundTag, Vector3f vector3f) {
        serializeSpecificVector3f(compoundTag, vector3f, "vector3f");
    }

    public static void serializeSpecificVector3f(CompoundTag compoundTag, Vector3f vector3f, String name) {
        compoundTag.putFloat(name + "_x", vector3f.x);
        compoundTag.putFloat(name + "_y", vector3f.y);
        compoundTag.putFloat(name + "_z", vector3f.z);
    }

    public static Vector3f deserializeVector3f(CompoundTag compoundTag) {
        return deserializeSpecificVector3f(compoundTag, "vector3f");
    }

    public static Vector3f deserializeSpecificVector3f(CompoundTag compoundTag, String name) {
        return new Vector3f(
                compoundTag.getFloat(name + "_x"),
                compoundTag.getFloat(name + "_y"),
                compoundTag.getFloat(name + "_z")
        );
    }
}
