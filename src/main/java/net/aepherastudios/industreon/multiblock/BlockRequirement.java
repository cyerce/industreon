package net.aepherastudios.industreon.multiblock;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Map;
import java.util.Optional;

public class BlockRequirement {
    public final ResourceLocation block;
    private final Map<String, String> properties;
    private final Optional<String> tank;
    private final Optional<FluidPortBlockEntity.FluidPortState> fluidPortState;

    public BlockRequirement(ResourceLocation block, Map<String, String> properties, Optional<String> tank, Optional<FluidPortBlockEntity.FluidPortState> fluidPortState){
        this.block = block;
        this.properties = Map.copyOf(properties);
        this.tank = tank;
        this.fluidPortState = fluidPortState;
    }

    public Map<String, String> getProperties() {
        return properties;
    }

    public Optional<String> getTank() {
        return tank;
    }

    public Optional<FluidPortBlockEntity.FluidPortState> getFluidPortState() {
        return fluidPortState;
    }

    public static final Codec<BlockRequirement> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    ResourceLocation.CODEC.fieldOf("block")
                            .forGetter(requirement -> requirement.block),
                    Codec.unboundedMap(Codec.STRING, Codec.STRING)
                            .optionalFieldOf("properties", Map.of())
                            .forGetter(BlockRequirement::getProperties),
                    Codec.STRING
                            .optionalFieldOf("tank")
                            .forGetter(definition -> definition.tank),
                    FluidPortBlockEntity.FluidPortState.CODEC
                            .optionalFieldOf("state")
                            .forGetter(definition -> definition.fluidPortState)
            ).apply(instance, BlockRequirement::new));

    public boolean matches(BlockState state, Rotation rotation) {
        Block requiredBlock = BuiltInRegistries.BLOCK.get(block);

        if (state.getBlock() != requiredBlock) {
            return false;
        }

        BlockState expectedState = requiredBlock.defaultBlockState();

        for (Map.Entry<String, String> entry : properties.entrySet()) {
            Property<?> property = state.getBlock().getStateDefinition().getProperty(entry.getKey());

            if (property == null) {
                return false;
            }

            Optional<BlockState> result = setProperty(expectedState, property, entry.getValue());

            if (result.isEmpty()) {
                return false;
            }

            expectedState = result.get();
        }

        expectedState = expectedState.rotate(rotation);

        for (String propertyName : properties.keySet()) {
            Property<?> property = state.getBlock()
                    .getStateDefinition()
                    .getProperty(propertyName);

            if (!matchesProperty(state, expectedState, property)) {
                return false;
            }
        }

        return true;
    }

    // I am your father's brother's nephew's cousin's former roommate.
    // What does that make us?
    // Absolutely nothing. Which is what you are about to become.

    // I repeated this a good eight times out loud while writing matches().

    private static <T extends Comparable<T>> Optional<BlockState> setProperty(BlockState state, Property<T> property, String value) {

        Optional<T> parsedValue = property.getValue(value);

        if (parsedValue.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(state.setValue(property, parsedValue.get()));
    }

    private static <T extends Comparable<T>> boolean matchesProperty(
            BlockState actual, BlockState expected, Property<T> property) {

        return actual.getValue(property).equals(expected.getValue(property));
    }

    public BlockState getBlockState() {
        Block block = BuiltInRegistries.BLOCK.get(this.block);
        BlockState state = block.defaultBlockState();

        for (Map.Entry<String, String> entry : properties.entrySet()) {
            Property<?> property = block.getStateDefinition().getProperty(entry.getKey());

            if (property == null) {
                Industreon.LOGGER.warn("Unknown property '{}' for block '{}'", entry.getKey(), this.block);
                continue;
            }

            Optional<BlockState> result = setProperty(state, property, entry.getValue());

            if (result.isEmpty()) {
                Industreon.LOGGER.warn("Invalid value '{}' for property '{}' on block '{}'", entry.getValue(), entry.getKey(), this.block);
                continue;
            }

            state = result.get();
        }

        return state;
    }
}
