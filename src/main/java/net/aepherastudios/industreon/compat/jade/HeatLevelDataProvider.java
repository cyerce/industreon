package net.aepherastudios.industreon.compat.jade;

import net.aepherastudios.industreon.util.IHeatEmitter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.StreamServerDataProvider;

public class HeatLevelDataProvider implements StreamServerDataProvider<BlockAccessor, Integer> {

    public static final HeatLevelDataProvider INSTANCE =
            new HeatLevelDataProvider();

    @Override
    public Integer streamData(BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof IHeatEmitter emitter) {
            return emitter.getHeatLevel().ordinal();
        }

        return null;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Integer> streamCodec() {
        return ByteBufCodecs.VAR_INT.cast();
    }

    @Override
    public ResourceLocation getUid() {
        return IndustreonJadePlugin.HEAT_LEVEL;
    }
}
