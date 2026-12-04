package net.aepherastudios.industreon.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class StainlessSteelUpgradeItem extends Item {
    public StainlessSteelUpgradeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.industreon.stainless_steel_upgrade")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.empty());

        tooltipComponents.add(Component.translatable("tooltip.industreon.applies_to")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("tooltip.industreon.netherite_equipment")
                .withStyle(ChatFormatting.BLUE));
        tooltipComponents.add(Component.translatable("tooltip.industreon.ingredients")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("tooltip.industreon.stainless_steel_ingot")
                .withStyle(ChatFormatting.BLUE));
    }
}
