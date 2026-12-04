package net.aepherastudios.industreon.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class IndustreonToolTiers {

    public static final Tier STEEL = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1800, 5f, 3f, 15, () -> Ingredient.of(IndustreonItems.STEEL_INGOT));

    public static final Tier STAINLESS_STEEL = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            4062, 9f, 4f, 15, () -> Ingredient.of(IndustreonItems.STAINLESS_STEEL_INGOT));
}
