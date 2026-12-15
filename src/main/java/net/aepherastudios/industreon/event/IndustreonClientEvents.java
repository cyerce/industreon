package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.aepherastudios.industreon.item.client.TongsClientExtensions;
import net.aepherastudios.industreon.util.IndustreonClientConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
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

    @SubscribeEvent
    public static void onJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        Component messageFirst = Component.empty()
                .append(Component.literal("Thank you for trying Industreon! Join our "))
                .append(Component.literal("Discord Server")
                        .withStyle(style -> style
                                .withClickEvent(new ClickEvent(
                                        ClickEvent.Action.OPEN_URL,
                                        "https://discord.gg/a4XMj7ynxr"
                                ))
                                .withUnderlined(true)
                                .withColor(ChatFormatting.BLUE)
                        ))
                .append(Component.literal(" for more information, updates, and mods."));

        Component messageSecond = Component.empty()
                .append(Component.literal("Click "))
                .append(Component.literal("here")
                        .withStyle(style -> style
                                .withClickEvent(new ClickEvent(
                                        ClickEvent.Action.RUN_COMMAND,
                                        "/industreon join_message toggle"
                                ))
                                .withUnderlined(true)
                                .withColor(ChatFormatting.GREEN)
                        ))
                .append(Component.literal(" to toggle this message."));

        Component messageThird = Component.literal("Run the /industreon command for help").withStyle(ChatFormatting.BOLD, ChatFormatting.UNDERLINE);

        if (IndustreonClientConfig.THANK_YOU.get()) {
            event.getPlayer().sendSystemMessage(messageFirst);
            event.getPlayer().sendSystemMessage(messageSecond);
            event.getPlayer().sendSystemMessage(messageThird);
        }
    }
}