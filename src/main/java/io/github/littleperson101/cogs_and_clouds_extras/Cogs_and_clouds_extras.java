package io.github.littleperson101.cogs_and_clouds_extras;

import io.github.littleperson101.cogs_and_clouds_extras.common.ChefsTrophyItem;
import io.github.littleperson101.cogs_and_clouds_extras.common.MayorsTrophyItem;
import io.github.littleperson101.cogs_and_clouds_extras.common.EngineersTrophyItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import top.theillusivec4.curios.api.event.CurioAttributeModifierEvent;
import top.theillusivec4.curios.api.event.CurioCanEquipEvent;


@Mod("cogs_and_clouds_extras")
public class Cogs_and_clouds_extras {
    public static final String MOD_ID = "cogs_and_clouds_extras";
    public static final String TROPHY_SLOT = "mayors_trophy";
    private static final String TROPHY_TEAM = "cogs_and_clouds_extras_gold_names";
    private static final ResourceLocation HEALTH_MODIFIER_ID = ResourceLocation.fromNamespaceAndPath("cogs_and_clouds_extras", "mayors_trophy_health");
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("cogs_and_clouds_extras");
    public static final DeferredItem<MayorsTrophyItem> MAYORS_TROPHY = ITEMS.register("mayors_trophy",
            () -> new MayorsTrophyItem(new Item.Properties().stacksTo(1))
    );
    public static final DeferredItem<EngineersTrophyItem> ENGINEERS_TROPHY = ITEMS.register("engineers_trophy",
            () -> new EngineersTrophyItem(new Item.Properties().stacksTo(1))
    );
    public static final DeferredItem<Item> CHEFS_TROPHY = ITEMS.register("chefs_trophy",
            () -> new ChefsTrophyItem(new Item.Properties().stacksTo(1)));

    private static final ResourceLocation RANGE_MODIFIER_ID = ResourceLocation.fromNamespaceAndPath("cogs_and_clouds_extras", "engineers_trophy_range");

    public Cogs_and_clouds_extras(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreativeTabItems);
        NeoForge.EVENT_BUS.register(this);
    }

    private void addCreativeTabItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept((ItemLike) MAYORS_TROPHY.get());
            event.accept((ItemLike) ENGINEERS_TROPHY.get());
            event.accept((ItemLike) CHEFS_TROPHY.get());
        }
    }

    @SubscribeEvent
    public void addTrophyHealth(CurioAttributeModifierEvent event) {
        if (event.getItemStack().is((Item)MAYORS_TROPHY.get()) && "mayors_trophy".equals(event.getSlotContext().identifier())) {
            event.addModifier(Attributes.MAX_HEALTH, new AttributeModifier(HEALTH_MODIFIER_ID, (double)10.0F, Operation.ADD_VALUE));
        }

    }

    @SubscribeEvent
    public void allowMedalInTrophySlot(CurioCanEquipEvent event) {
        if (event.getStack().is((Item)MAYORS_TROPHY.get()) && "mayors_trophy".equals(event.getSlotContext().identifier())) {
            event.setEquipResult(TriState.TRUE);
        }

    }

    @SubscribeEvent
    public void addEngineerRange(CurioAttributeModifierEvent event) {
        if (event.getItemStack().is(ENGINEERS_TROPHY.get()) && "mayors_trophy".equals(event.getSlotContext().identifier())) {
            event.addModifier(
                    Attributes.BLOCK_INTERACTION_RANGE,
                    new AttributeModifier(RANGE_MODIFIER_ID, 1.0D, AttributeModifier.Operation.ADD_VALUE)
            );
        }
    }

    @SubscribeEvent
    public void colorDisplayName(PlayerEvent.NameFormat event) {
        if (MayorsTrophyItem.isWearingTrophy(event.getEntity())) {
            event.setDisplayname(event.getUsername().copy().withStyle(ChatFormatting.GOLD));
        }
        if (EngineersTrophyItem.isWearingTrophy(event.getEntity())) {
            event.setDisplayname(event.getUsername().copy().withStyle(ChatFormatting.DARK_PURPLE));
        }
        if (ChefsTrophyItem.isWearingMedal(event.getEntity())){
            event.setDisplayname(event.getUsername().copy().withStyle(ChatFormatting.DARK_GREEN));
        }

    }

    @SubscribeEvent
    public void colorTabName(PlayerEvent.TabListNameFormat event) {
        if (MayorsTrophyItem.isWearingTrophy(event.getEntity())) {
            event.setDisplayName(Component.literal(event.getEntity().getGameProfile().getName()).withStyle(ChatFormatting.GOLD));
        }

    }

    @SubscribeEvent
    public void onPlayerTick(net.neoforged.neoforge.event.tick.PlayerTickEvent.Pre event) {
        net.minecraft.world.entity.player.Player player = event.getEntity();
        if (player instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
            if (ChefsTrophyItem.isWearingMedal(serverPlayer)) {
            }
        }
    }

    public static void applyGoldTeam(Player player) {
        if (!player.level().isClientSide()) {
            Scoreboard scoreboard = player.getScoreboard();
            PlayerTeam team = scoreboard.getPlayerTeam("cogs_and_clouds_extras_gold_names");
            if (team == null) {
                team = scoreboard.addPlayerTeam("cogs_and_clouds_extras_gold_names");
                team.setColor(ChatFormatting.GOLD);
            }

            scoreboard.addPlayerToTeam(player.getScoreboardName(), team);
            player.refreshDisplayName();
            if (player instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)player;
                serverPlayer.refreshTabListName();
            }

        }
    }

    public static void removeGoldTeam(Player player) {
        if (!player.level().isClientSide()) {
            Scoreboard scoreboard = player.getScoreboard();
            PlayerTeam team = scoreboard.getPlayerTeam("cogs_and_clouds_extras_gold_names");
            if (team != null && team.getPlayers().contains(player.getScoreboardName())) {
                scoreboard.removePlayerFromTeam(player.getScoreboardName(), team);
            }

            player.refreshDisplayName();
            if (player instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)player;
                serverPlayer.refreshTabListName();
            }

        }
    }
}
