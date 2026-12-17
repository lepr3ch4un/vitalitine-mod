/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.vitalitine.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.vitalitine.block.VitalitineOreBlock;
import net.mcreator.vitalitine.VitalitineMod;

public class VitalitineModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(VitalitineMod.MODID);
	public static final DeferredBlock<Block> VITALITINE_ORE;
	static {
		VITALITINE_ORE = REGISTRY.register("vitalitine_ore", VitalitineOreBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}