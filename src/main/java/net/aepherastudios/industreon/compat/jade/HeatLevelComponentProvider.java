package net.aepherastudios.industreon.compat.jade;

import net.aepherastudios.industreon.util.HeatLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

import java.util.Optional;

public class HeatLevelComponentProvider implements IBlockComponentProvider {

    public static final HeatLevelComponentProvider INSTANCE =
            new HeatLevelComponentProvider();

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        Optional<Integer> heat = HeatLevelDataProvider.INSTANCE.decodeFromData(accessor);

        if (heat.isPresent()) {
            HeatLevel heatLevel = HeatLevel.values()[heat.get()];

            tooltip.add(Component.literal("Heat: " + heatLevel.name()));
        }
    }

    @Override
    public ResourceLocation getUid() {
        return IndustreonJadePlugin.HEAT_LEVEL;
    }
}
