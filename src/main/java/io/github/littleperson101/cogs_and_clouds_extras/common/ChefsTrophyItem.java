package io.github.littleperson101.cogs_and_clouds_extras.common;

import io.github.littleperson101.cogs_and_clouds_extras.Cogs_and_clouds_extras;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class ChefsTrophyItem extends Item implements ICurioItem {
    public ChefsTrophyItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public boolean canEquip(SlotContext slotContext, ItemStack stack) {
        return "mayors_trophy".equals(slotContext.identifier());
    }

    @Override
    public List<Component> getSlotsTooltip(List<Component> tooltips, Item.TooltipContext context, ItemStack stack) {
        return List.of(Component.literal("Slot: ").withStyle(ChatFormatting.GOLD).append(Component.translatable("curios.identifier.mayors_trophy").withStyle(ChatFormatting.YELLOW)));
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.cogs_and_clouds_extras.chefs_medal").withStyle(ChatFormatting.GREEN));
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    public Rarity getRarity(ItemStack stack) {
        return Rarity.EPIC;
    }

    public static boolean isWearingMedal(LivingEntity entity) {
        return CuriosApi.getCuriosInventory(entity)
                .map(handler -> handler.findCurios(Cogs_and_clouds_extras.CHEFS_TROPHY.get()))
                .map(results -> !results.isEmpty())
                .orElse(false);
    }

    public void curioTick(SlotContext slotContext) {
        if (!slotContext.entity().level().isClientSide() && slotContext.entity() instanceof net.minecraft.world.entity.player.Player player) {
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(
                    net.minecraft.world.effect.MobEffects.SATURATION,
                    40,
                    0,
                    true,
                    false
            ));
        }
    }
}
