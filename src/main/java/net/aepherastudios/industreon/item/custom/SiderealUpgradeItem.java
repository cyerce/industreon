package net.aepherastudios.industreon.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class SiderealUpgradeItem extends Item {
    public SiderealUpgradeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.industreon.sidereal_upgrade")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.empty());

        tooltipComponents.add(Component.translatable("tooltip.industreon.applies_to")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("tooltip.industreon.stainless_steel_equipment")
                .withStyle(ChatFormatting.BLUE));
        tooltipComponents.add(Component.translatable("tooltip.industreon.ingredients")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("tooltip.industreon.sidereal_ingot")
                .withStyle(ChatFormatting.BLUE));
    }
}
