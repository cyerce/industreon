package net.aepherastudios.industreon.util;

import net.aepherastudios.industreon.Industreon;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class IndustreonTags {
    public static class Blocks {

        private static TagKey<Block> tag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, name));
        }
    }
    public static class Items {

        public static final TagKey<Item> HAMMERS = tag("hammers");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, name));
        }
    }
    public class Fluids {

        public static final TagKey<Fluid> QUENCHING_FLUIDS = tag("quenching_fluids");

        private static TagKey<Fluid> tag(String name) {
            return FluidTags.create(ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, name));
        }
    }
}
