/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.heart_carver.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.heart_carver.item.VitalitineItem;
import net.mcreator.heart_carver.item.HeartCarverItem;
import net.mcreator.heart_carver.item.CrushedVitalitineItem;
import net.mcreator.heart_carver.HeartCarverMod;

public class HeartCarverModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(HeartCarverMod.MODID);
	public static final DeferredItem<Item> VITALITINE;
	public static final DeferredItem<Item> HEART_CARVER;
	public static final DeferredItem<Item> VITALITINE_ORE;
	public static final DeferredItem<Item> CRUSHED_VITALITINE;
	static {
		VITALITINE = REGISTRY.register("vitalitine", VitalitineItem::new);
		HEART_CARVER = REGISTRY.register("heart_carver", HeartCarverItem::new);
		VITALITINE_ORE = block(HeartCarverModBlocks.VITALITINE_ORE);
		CRUSHED_VITALITINE = REGISTRY.register("crushed_vitalitine", CrushedVitalitineItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}