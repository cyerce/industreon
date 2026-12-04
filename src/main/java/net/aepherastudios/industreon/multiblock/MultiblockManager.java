package net.aepherastudios.industreon.multiblock;

import net.aepherastudios.industreon.Industreon;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MultiblockManager {
    private static Map<ResourceLocation, MultiblockDefinition> multiblocks = new HashMap<>();

    public static MultiblockDefinition getMultiblock(String string){
        ResourceLocation key = ResourceLocation.fromNamespaceAndPath(Industreon.MOD_ID, string);
        MultiblockDefinition result = multiblocks.get(key);
        return result;
    }

    public static void reload(){
        multiblocks.clear();
    }

    public static void addMultiblock(ResourceLocation resourceLocation, MultiblockDefinition multiblockDefinition) {
        Industreon.LOGGER.info("Successfully added: {}", resourceLocation);
        multiblocks.put(resourceLocation, multiblockDefinition);
    }

    public static Map<ResourceLocation, MultiblockDefinition> getMultiblocks() {
        return Collections.unmodifiableMap(multiblocks);
    }
}
