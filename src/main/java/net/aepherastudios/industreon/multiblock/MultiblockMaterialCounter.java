package net.aepherastudios.industreon.multiblock;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MultiblockMaterialCounter {

    public static Map<ResourceLocation, Integer> countedMaterials(MultiblockDefinition definition) {
        Map<ResourceLocation, Integer> materials = new LinkedHashMap<>();

        for (List<String> layer : definition.patterns) {
            for (String row : layer) {
                for (char character : row.toCharArray()) {

                    BlockRequirement requirement = definition.key.get(character);

                    if (requirement == null ||
                            requirement.block.equals(BuiltInRegistries.BLOCK.getKey(Blocks.AIR))) {
                        continue;
                    }

                    materials.merge(requirement.block, 1, Integer::sum);
                }
            }
        }
        return materials;
    }

    public static List<MultiblockMaterial> createMaterials(Map<ResourceLocation, Integer> materials) {
        List<MultiblockMaterial> materialList = new ArrayList<>();

        for (Map.Entry<ResourceLocation, Integer> entry : materials.entrySet()) {
            Block block = BuiltInRegistries.BLOCK.get(entry.getKey());
            materialList.add(new MultiblockMaterial(new ItemStack(block), entry.getValue()));
        }

        return materialList;
    }
}
