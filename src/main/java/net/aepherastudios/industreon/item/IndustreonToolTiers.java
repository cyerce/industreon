package net.aepherastudios.industreon.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class IndustreonToolTiers {

    public static final Tier COPPER = new SimpleTier(BlockTags.INCORRECT_FOR_STONE_TOOL,
            200, 5f, 1.5f, 20, () -> Ingredient.of(Items.COPPER_INGOT));

    public static final Tier BRONZE = new SimpleTier(BlockTags.INCORRECT_FOR_IRON_TOOL,
            250, 6f, 2f, 14, () -> Ingredient.of(IndustreonItems.BRONZE_INGOT));

    public static final Tier STEEL = new SimpleTier(BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1800, 7f, 3f, 19, () -> Ingredient.of(IndustreonItems.STEEL_INGOT));

    public static final Tier STAINLESS_STEEL = new SimpleTier(BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            4062, 9f, 4f, 15, () -> Ingredient.of(IndustreonItems.STAINLESS_STEEL_INGOT));
}