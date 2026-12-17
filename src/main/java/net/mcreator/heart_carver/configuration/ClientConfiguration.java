package net.mcreator.heart_carver.configuration;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ClientConfiguration {
	public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
	public static final ModConfigSpec SPEC;
	public static final ModConfigSpec.ConfigValue<Boolean> HEART_OVERLAY;
	static {
		HEART_OVERLAY = BUILDER.comment("whether or not extra hearts have a special texture (turn this off to avoid visual glitches with mods that alter the way the game displays health or allow the player to obtain more than 80 max health)")
				.define("show_overlay", true);

		SPEC = BUILDER.build();
	}

}