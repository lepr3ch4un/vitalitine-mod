package net.mcreator.heart_carver.procedures;

import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.Minecraft;

import net.mcreator.heart_carver.configuration.ClientConfiguration;

public class VitalitineHeartsDisplayOffset1Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		double hitpoints = 0;
		if (ClientConfiguration.HEART_OVERLAY.get() == true) {
			if (!(getEntityGameType(entity) == GameType.CREATIVE)) {
				if (!(getEntityGameType(entity) == GameType.SPECTATOR)) {
					if ((entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity3.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0)
							+ (entity instanceof LivingEntity _livEnt ? _livEnt.getAbsorptionAmount() : 0) > 40) {
						if ((entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity4.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0)
								+ (entity instanceof LivingEntity _livEnt ? _livEnt.getAbsorptionAmount() : 0) < 61) {
							return true;
						} else {
							return false;
						}
					} else {
						return false;
					}
				} else {
					return false;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	private static GameType getEntityGameType(Entity entity) {
		if (entity instanceof ServerPlayer serverPlayer) {
			return serverPlayer.gameMode.getGameModeForPlayer();
		} else if (entity instanceof Player player && player.level().isClientSide()) {
			PlayerInfo playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(player.getGameProfile().getId());
			if (playerInfo != null)
				return playerInfo.getGameMode();
		}
		return null;
	}
}