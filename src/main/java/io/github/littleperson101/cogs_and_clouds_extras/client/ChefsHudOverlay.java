package io.github.littleperson101.cogs_and_clouds_extras.client;

import com.mojang.blaze3d.systems.RenderSystem;
import io.github.littleperson101.cogs_and_clouds_extras.Cogs_and_clouds_extras;
import io.github.littleperson101.cogs_and_clouds_extras.common.ChefsTrophyItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = Cogs_and_clouds_extras.MOD_ID, value = Dist.CLIENT)
public class ChefsHudOverlay {
    private static final ResourceLocation CUSTOM_HUNGER_TEXTURE = ResourceLocation.fromNamespaceAndPath(
            Cogs_and_clouds_extras.MOD_ID, "textures/gui/chefs_hunger_shank.png"
    );

    @SubscribeEvent
    public static void onRenderFoodBar(RenderGuiLayerEvent.Pre event) {
        if (event.getName().equals(VanillaGuiLayers.FOOD_LEVEL)) {
            Minecraft mc = Minecraft.getInstance();
            Player player = mc.player;
            // Be sure to hide the custom hunger bar when the player presses F1
            if (mc.options.hideGui){
                return;
            }

            if (player != null && ChefsTrophyItem.isWearingMedal(player)) {
                event.setCanceled(true);

                GuiGraphics graphics = event.getGuiGraphics();
                int width = mc.getWindow().getGuiScaledWidth();
                int height = mc.getWindow().getGuiScaledHeight();
                int left = width / 2 + 91;
                int top = height - 39;

                int foodLevel = player.getFoodData().getFoodLevel();

                RenderSystem.setShaderTexture(0, CUSTOM_HUNGER_TEXTURE);
                for (int i = 0; i < 10; i++) {
                    int idx = i * 2;
                    int x = left - i * 8 - 12;
                    int y = top - 4;

                    if (idx < foodLevel) {
                        graphics.blit(CUSTOM_HUNGER_TEXTURE, x, y, 0, 0, 18, 18, 18, 18);
                    }
                }
            }
        }
    }
}