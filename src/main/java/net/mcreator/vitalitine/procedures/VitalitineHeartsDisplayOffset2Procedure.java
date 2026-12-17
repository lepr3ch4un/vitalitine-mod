package net.mcreator.vitalitine.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class VitalitineHeartsDisplayOffset2Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		double hitpoints = 0;
		if ((entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity0.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0)
				+ (entity instanceof LivingEntity _livEnt ? _livEnt.getAbsorptionAmount() : 0) > 60) {
			return true;
		} else {
			return false;
		}
	}
}