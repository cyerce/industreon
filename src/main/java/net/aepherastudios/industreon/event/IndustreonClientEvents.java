package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.aepherastudios.industreon.item.client.TongsClientExtensions;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = Industreon.MOD_ID, value = Dist.CLIENT)
public class IndustreonClientEvents {

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new TongsClientExtensions(), IndustreonItems.TONGS.get());
    }

    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(
                        Industreon.MOD_ID, "item/tongs_render"
                )
        ));
    }
}