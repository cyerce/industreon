package net.aepherastudios.industreon.event;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.guide.GuidePages;
import net.aepherastudios.industreon.guide.GuideScreen;
import net.aepherastudios.industreon.util.ElectricalExplosion;
import net.aepherastudios.industreon.util.IndustreonClientConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = Industreon.MOD_ID)
public class IndustreonCommands {

    @SubscribeEvent
    public static void registerCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("industreon")
                        .executes(context ->{
                            Component message = Component.empty()
                                    .append("/industreon discord | Send an invite to the Aephera Studios Discord Server")
                                    .append("\n/industreon join_message | Change the Join Message config")
                                    .append("\n/industreon help <block/item> | Guide for new players")
                                    ;


                            context.getSource().sendSystemMessage(message);

                            return 1;
                        })
                        .then(Commands.literal("join_message")
                                .then(Commands.argument("enabled", BoolArgumentType.bool())
                                        .executes(context -> {
                                            boolean enabled = BoolArgumentType.getBool(context, "enabled");
                                            IndustreonClientConfig.THANK_YOU.set(enabled);
                                            IndustreonClientConfig.SPEC.save();
                                            context.getSource().sendSystemMessage(Component.literal(String.format("Join Message Config has been changed to: %s", IndustreonClientConfig.THANK_YOU.get())));
                                            return 1;
                                        })
                                )
                                .then(Commands.literal("query")
                                        .executes(context -> {
                                            context.getSource().sendSystemMessage(Component.literal(String.format("Join Message Config is set to: %s", IndustreonClientConfig.THANK_YOU.get())));
                                            return 1;
                                        })
                                )
                                .then(Commands.literal("toggle")
                                        .executes(context -> {
                                            boolean enabled = !IndustreonClientConfig.THANK_YOU.get();
                                            IndustreonClientConfig.THANK_YOU.set(enabled);
                                            IndustreonClientConfig.SPEC.save();
                                            context.getSource().sendSystemMessage(Component.literal(String.format("Join Message Config has been changed to: %s", IndustreonClientConfig.THANK_YOU.get())));
                                            return 1;
                                        }))
                        )
                        .then(Commands.literal("discord")
                                .executes(context -> {
                                    Component message = Component.empty()
                                            .append(Component.literal("Join our "))
                                            .append(Component.literal("Discord Server")
                                                    .withStyle(style -> style
                                                            .withClickEvent(new ClickEvent(
                                                                    ClickEvent.Action.OPEN_URL,
                                                                    "https://discord.gg/a4XMj7ynxr"
                                                            ))
                                                            .withUnderlined(true)
                                                            .withColor(ChatFormatting.BLUE)
                                                    ));
                                    context.getSource().sendSystemMessage(message);
                                    return 1;
                                }))

                        .then(Commands.literal("help")
                                .executes(context -> {
                                    Minecraft.getInstance().setScreen(new GuideScreen(GuidePages.MAIN));
                                    return 1;
                                })

                        )
        );
    }

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("industreon")
                        .then(Commands.literal("electrical_explode")
                                .then(Commands.argument("pos", BlockPosArgument.blockPos())
                                        .then(Commands.argument("intensity", IntegerArgumentType.integer(1, 6))
                                                .executes(context -> {
                                                    BlockPos pos = BlockPosArgument.getLoadedBlockPos(context, "pos");
                                                    int intensity = IntegerArgumentType.getInteger(context, "intensity");

                                                    ElectricalExplosion.electricExplode(
                                                            context.getSource().getLevel(),
                                                            pos,
                                                            intensity,
                                                            ElectricalExplosion.ElectricalExplosionCalculationType.INTENSITY
                                                    );
                                                    return 1;
                                                })
                                        )
                                )
                        )
        );
    }
}
