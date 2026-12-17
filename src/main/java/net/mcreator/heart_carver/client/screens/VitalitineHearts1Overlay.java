package net.mcreator.heart_carver.client.screens;

import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;

import net.mcreator.heart_carver.procedures.VitalitineHeartsDisplayOffset1Procedure;
import net.mcreator.heart_carver.procedures.VitalitineHeartsDisplay1Procedure;
import net.mcreator.heart_carver.procedures.VitalitineHeartsDisplay0Procedure;

@EventBusSubscriber(Dist.CLIENT)
public class VitalitineHearts1Overlay {

    private static final ResourceLocation SPRITE_0 =
        ResourceLocation.parse("heart_carver:textures/screens/vitalitine_hearts.png");

    private static final ResourceLocation SPRITE_1 =
        ResourceLocation.parse("heart_carver:textures/screens/vitalitine_hearts.png");

    @SubscribeEvent
    public static void eventHandler(RenderGuiLayerEvent.Post event) {

        // Only render after the vanilla health bar.
        if (!event.getName().equals(VanillaGuiLayers.PLAYER_HEALTH))
            return;

        int w = event.getGuiGraphics().guiWidth();
        int h = event.getGuiGraphics().guiHeight();

        Player entity = Minecraft.getInstance().player;

        if (entity == null)
            return;

        if (VitalitineHeartsDisplayOffset1Procedure.execute(entity)) {

            event.getGuiGraphics().blit(
                SPRITE_0,
                w / 2 - 91,
                h - 49,
                0,
                Mth.clamp(
                    (int) VitalitineHeartsDisplay0Procedure.execute(entity) * 10,
                    0,
                    200
                ),
                81,
                10,
                81,
                210
            );

            event.getGuiGraphics().blit(
                SPRITE_1,
                w / 2 - 91,
                h - 58,
                0,
                Mth.clamp(
                    (int) VitalitineHeartsDisplay1Procedure.execute(entity) * 10,
                    0,
                    200
                ),
                81,
                10,
                81,
                210
            );
        }
    }
}