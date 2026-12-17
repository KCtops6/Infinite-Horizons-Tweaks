
package me.kctops6.infinite_horizons_tweaks.event;

import me.kctops6.infinite_horizons_tweaks.init.ModItems;
import me.kctops6.infinite_horizons_tweaks.init.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

public class ModCommonEvents {

    @SubscribeEvent
    public static void onBlockBreakWithSpecialTools(BlockEvent.BreakEvent event) {
        if (event.getPlayer() == null || event.getPlayer().isCreative()) return;
        if (!(event.getLevel() instanceof Level level) || level.isClientSide()) return;
        ItemStack tool = event.getPlayer().getMainHandItem();
        if (tool.isEmpty()) return;
        BlockState blockState = event.getState();
        Block block = blockState.getBlock();
        BlockPos pos = event.getPos();
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        String blockStr = blockId.toString();
        Item heldItem = tool.getItem();
        RandomSource random = level.getRandom();
        List<ItemStack> dropsToSpawn = new ArrayList<>();
        boolean replaceVanillaDrops = false;

        if (tool.is(ModTags.Items.HAMMERS)) {
            String outputItemStr = null;
            if (blockStr.equals("minecraft:cobblestone")) {
                outputItemStr = "minecraft:gravel";
            } else if (blockStr.equals("minecraft:gravel")) {
                outputItemStr = "minecraft:sand";
            } else if (blockStr.equals("minecraft:andesite")) {
                outputItemStr = "infinite_horizons_tweaks:andesite_gravel";
            } else if (blockStr.equals("minecraft:diorite")) {
                outputItemStr = "infinite_horizons_tweaks:diorite_gravel";
            } else if (blockStr.equals("minecraft:granite")) {
                outputItemStr = "infinite_horizons_tweaks:granite_gravel";
            } else if (blockStr.equals("minecraft:sand")) {
                outputItemStr = "createsifter:dust";
            } else if (blockStr.equals("minecraft:basalt")) {
                outputItemStr = "infinite_horizons_tweaks:basalt_gravel";
            } else if (ModList.get().isLoaded("create") && blockStr.equals("create:limestone")) {
                outputItemStr = "infinite_horizons_tweaks:limestone_gravel";
            }
            if (outputItemStr != null) {
                Item target = ForgeRegistries.ITEMS.getValue(new ResourceLocation(outputItemStr));
                if (target != null && target != Items.AIR) {
                    dropsToSpawn.add(new ItemStack(target));
                    replaceVanillaDrops = true;
                }
            }
        }

        if (tool.is(ModTags.Items.TROWELS)) {

            boolean isDirtType =
                    blockStr.equals("minecraft:dirt")
                            || blockStr.equals("minecraft:grass_block")
                            || blockStr.equals("minecraft:dirt_path");

            boolean isGravelType =
                    blockStr.equals("minecraft:gravel")
                            || blockStr.equals("infinite_horizons_tweaks:andesite_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:granite_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:diorite_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:deepslate_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:netherrack_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:basalt_gravel")
                            || blockStr.equals("infinite_horizons_tweaks:limestone_gravel");

            if (heldItem == ModItems.WOODEN_TROWEL.get() && isDirtType) {
                if (random.nextFloat() < 0.25f) {
                    dropsToSpawn.add(new ItemStack(ModItems.STONE_PEBBLE.get()));
                    replaceVanillaDrops = true;
                }
            } else if (heldItem == ModItems.STONE_TROWEL.get()) {
                if (isDirtType) {
                    if (random.nextFloat() < 0.5f) dropsToSpawn.add(new ItemStack(ModItems.STONE_PEBBLE.get()));
                    if (random.nextFloat() < 0.25f) {
                        dropsToSpawn.add(new ItemStack(ModItems.ANDESITE_PEBBLE.get()));
                        dropsToSpawn.add(new ItemStack(ModItems.GRANITE_PEBBLE.get()));
                        dropsToSpawn.add(new ItemStack(ModItems.DIORITE_PEBBLE.get()));
                    }
                    if (!dropsToSpawn.isEmpty() && random.nextFloat() < 0.5f) replaceVanillaDrops = true;
                } else if (isGravelType && random.nextFloat() < 0.5f) {
                    dropsToSpawn.add(new ItemStack(ModItems.STONE_PEBBLE.get()));
                    if (random.nextFloat() < 0.25f) dropsToSpawn.add(new ItemStack(Items.IRON_NUGGET));
                    replaceVanillaDrops = true;
                }
            } else if (heldItem == ModItems.IRON_TROWEL.get()) {
                if (isDirtType) {
                    if (random.nextFloat() < 0.75f) dropsToSpawn.add(new ItemStack(ModItems.STONE_PEBBLE.get()));
                    if (random.nextFloat() < 0.5f) {
                        dropsToSpawn.add(new ItemStack(ModItems.ANDESITE_PEBBLE.get()));
                        dropsToSpawn.add(new ItemStack(ModItems.GRANITE_PEBBLE.get()));
                        dropsToSpawn.add(new ItemStack(ModItems.DIORITE_PEBBLE.get()));
                    }
                    if (random.nextFloat() < 0.25f) dropsToSpawn.add(new ItemStack(ModItems.DEEPSLATE_PEBBLE.get()));
                    if (!dropsToSpawn.isEmpty() && random.nextFloat() < 0.75f) replaceVanillaDrops = true;
                } else if (isGravelType && random.nextFloat() < 0.75f) {
                    dropsToSpawn.add(new ItemStack(ModItems.STONE_PEBBLE.get()));
                    if (random.nextFloat() < 0.5f) dropsToSpawn.add(new ItemStack(Items.IRON_NUGGET));
                    replaceVanillaDrops = true;
                } else if (blockStr.equals("infinite_horizons_tweaks:tuff_gravel") && random.nextFloat() < 0.75f) {
                    dropsToSpawn.add(new ItemStack(ModItems.TUFF_PEBBLE.get()));
                    if (random.nextFloat() < 0.25f) dropsToSpawn.add(new ItemStack(ModItems.DEEPSLATE_PEBBLE.get()));
                    replaceVanillaDrops = true;
                } else if (blockStr.equals("infinite_horizons_tweaks:deepslate_gravel") && random.nextFloat() < 0.75f) {
                    dropsToSpawn.add(new ItemStack(ModItems.DEEPSLATE_PEBBLE.get()));
                    if (random.nextFloat() < 0.25f) dropsToSpawn.add(new ItemStack(ModItems.TUFF_PEBBLE.get()));
                    replaceVanillaDrops = true;
                }
            }
        }
        if (dropsToSpawn.isEmpty()) return;
        if (replaceVanillaDrops) {
            boolean removed = level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            if (!removed) return;
            event.setCanceled(true);
            tool.mineBlock(level, blockState, pos, event.getPlayer());
        }
        for (ItemStack stack : dropsToSpawn) {
            if (stack.isEmpty()) continue;
            ItemEntity itemEntity = new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, stack);
            itemEntity.setDefaultPickUpDelay();
            level.addFreshEntity(itemEntity);
        }
    }
}
