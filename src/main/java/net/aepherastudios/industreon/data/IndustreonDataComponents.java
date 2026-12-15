package net.aepherastudios.industreon.data;


import com.mojang.serialization.Codec;
import net.aepherastudios.industreon.Industreon;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IndustreonDataComponents {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Industreon.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> MAX_SHARPENING =
            DATA_COMPONENTS.registerComponentType(
                    "max_sharpening",
                    builder -> builder.persistent(Codec.INT)
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> SHARPENING_PROGRESS =
            DATA_COMPONENTS.registerComponentType(
                    "sharpening_progress",
                    builder -> builder.persistent(Codec.INT)
            );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BlockPos>> SHARPENING_POS =
            DATA_COMPONENTS.registerComponentType(
                    "sharpening_pos",
                    builder -> builder.persistent(BlockPos.CODEC)
            );

    public static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }
}