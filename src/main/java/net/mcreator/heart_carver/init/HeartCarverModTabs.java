/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.heart_carver.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.heart_carver.HeartCarverMod;

public class HeartCarverModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HeartCarverMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> INV_TAB = REGISTRY.register("inv_tab",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.heart_carver.inv_tab")).icon(() -> new ItemStack(HeartCarverModItems.VITALITINE.get())).displayItems((parameters, tabData) -> {
				tabData.accept(HeartCarverModItems.HEART_CARVER.get());
				tabData.accept(HeartCarverModItems.VITALITINE.get());
				tabData.accept(HeartCarverModItems.CRUSHED_VITALITINE.get());
				tabData.accept(HeartCarverModBlocks.VITALITINE_ORE.get().asItem());
			}).build());
}