package net.aepherastudios.industreon.compat.jade;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import snownee.jade.api.*;

@WailaPlugin
public class IndustreonJadePlugin implements IWailaPlugin {

    public static final ResourceLocation HEAT_LEVEL =
            ResourceLocation.fromNamespaceAndPath(
                    "industreon", "heat_level"
            );

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(
                HeatLevelDataProvider.INSTANCE,
                BlockEntity.class
        );
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(
                HeatLevelComponentProvider.INSTANCE,
                Block.class
        );
    }

}
