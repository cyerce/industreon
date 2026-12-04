package net.aepherastudios.industreon.multiblock;

import com.google.gson.JsonElement;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import net.aepherastudios.industreon.Industreon;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import com.google.gson.Gson;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.HashMap;
import java.util.Map;

public class MultiblockLoader extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = new Gson();

    public MultiblockLoader() {
        super(GSON, "multiblocks/schematics");
    }

    @Override
    protected void apply(
            Map<ResourceLocation, JsonElement> object,
            ResourceManager resourceManager,
            ProfilerFiller profiler
    ) {
        MultiblockManager.reload();
        Industreon.LOGGER.info("Multiblock loader invoked! Found {} files.", object.size());
        for (Map.Entry<ResourceLocation, JsonElement> entry : object.entrySet()) {
            DataResult<MultiblockDefinition> result =
                    MultiblockDefinition.CODEC.parse(
                            JsonOps.INSTANCE,
                            entry.getValue()
                    );

            result.resultOrPartial(
                    error -> Industreon.LOGGER.error(
                            "Failed to load multiblock {}: {}",
                            entry.getKey(), error
                    )
            ).ifPresent(definition -> {
                Industreon.LOGGER.info(
                        "Successfully decoded: {}",
                        entry.getKey()
                );

                MultiblockManager.addMultiblock(entry.getKey(), definition);
            });

        }
    }




}
