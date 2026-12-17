package net.mcreator.heart_carver.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class VitalitineHeartsDisplay2Procedure {
	public static double execute(Entity entity) {
		if (entity == null)
			return 0;
		return Math.ceil((entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) - 60);
	}
}