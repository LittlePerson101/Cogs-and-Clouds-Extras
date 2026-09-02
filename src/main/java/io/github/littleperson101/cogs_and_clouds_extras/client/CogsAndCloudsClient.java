//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package io.github.littleperson101.cogs_and_clouds_extras.client;

import io.github.littleperson101.cogs_and_clouds_extras.Cogs_and_clouds_extras;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@EventBusSubscriber(
        modid = "cogs_and_clouds_extras",
        bus = Bus.MOD,
        value = {Dist.CLIENT}
)
public final class CogsAndCloudsClient {
    private CogsAndCloudsClient() {
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> CuriosRendererRegistry.register((Item)Cogs_and_clouds_extras.MAYORS_TROPHY.get(), MayorsMedalRenderer::new));
        CuriosRendererRegistry.register(Cogs_and_clouds_extras.ENGINEERS_TROPHY.get(), MayorsMedalRenderer::new);
        CuriosRendererRegistry.register(Cogs_and_clouds_extras.CHEFS_TROPHY.get(), MayorsMedalRenderer::new);
    }
}
