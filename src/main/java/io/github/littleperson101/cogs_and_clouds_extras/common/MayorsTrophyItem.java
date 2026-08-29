package io.github.littleperson101.cogs_and_clouds_extras.common;

import io.github.littleperson101.cogs_and_clouds_extras.Cogs_and_clouds_extras;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class MayorsTrophyItem extends Item implements ICurioItem {
    public MayorsTrophyItem(Item.Properties properties) {
        super(properties);
    }

    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return "mayors_trophy".equals(slotContext.identifier());
    }

    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        LivingEntity var5 = slotContext.entity();
        if (var5 instanceof Player player) {
            if ("mayors_trophy".equals(slotContext.identifier())) {
                Cogs_and_clouds_extras.applyGoldTeam(player);
            }
        }

    }

    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        LivingEntity var5 = slotContext.entity();
        if (var5 instanceof Player player) {
            if ("mayors_trophy".equals(slotContext.identifier())) {
                Cogs_and_clouds_extras.removeGoldTeam(player);
            }
        }

    }

    public Rarity getRarity(ItemStack stack) {
        return Rarity.EPIC;
    }
    public List<Component> getSlotsTooltip(List<Component> tooltips, Item.TooltipContext context, ItemStack stack) {
        return List.of(Component.literal("Slot: ").withStyle(ChatFormatting.GOLD).append(Component.translatable("curios.identifier.mayors_trophy").withStyle(ChatFormatting.YELLOW)));
    }


    public static boolean isWearingTrophy(LivingEntity entity) {
        return (Boolean)CuriosApi.getCuriosInventory(entity).flatMap((handler) -> handler.findCurio("mayors_trophy", 0)).map((slotResult) -> slotResult.stack().is((Item)Cogs_and_clouds_extras.MAYORS_TROPHY.get())).orElse(false);
    }
}
