/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.heart_carver.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.heart_carver.block.VitalitineOreBlock;
import net.mcreator.heart_carver.HeartCarverMod;

public class HeartCarverModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(HeartCarverMod.MODID);
	public static final DeferredBlock<Block> VITALITINE_ORE;
	static {
		VITALITINE_ORE = REGISTRY.register("vitalitine_ore", VitalitineOreBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}