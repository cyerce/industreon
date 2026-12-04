package net.aepherastudios.industreon.multiblock;

import net.minecraft.resources.ResourceLocation;

import java.util.List;

public record MultiblockRecipe(ResourceLocation id, MultiblockDefinition definition, List<MultiblockMaterial> materials) {
}
