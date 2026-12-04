package net.aepherastudios.industreon.multiblock;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MultiblockDefinition {
    public final String translationKey;
    public final Vec3i size;
    public final Vec3i origin;
    public final Map<Character, BlockRequirement> key;
    public final List<List<String>> patterns;
    public final ResourceLocation catalyst;

    public MultiblockDefinition(String translationKey, Vec3i size, Vec3i origin, Map<Character, BlockRequirement> key, List<List<String>> patterns, ResourceLocation catalyst) {
        this.translationKey = translationKey;
        this.size = size;
        this.origin = origin;
        this.key = key;
        this.patterns = patterns;
        this.catalyst = catalyst;
    }

    public static final Codec<Character> CHARACTER_CODEC =
            Codec.STRING.comapFlatMap(
                    string -> {
                        if (string.length() != 1) {
                            return DataResult.<Character>error(() ->
                                    "Expected a single character, got: " + string
                            );
                        }

                        return DataResult.success(string.charAt(0));
                    },
                    String::valueOf
            );

    public static final Codec<MultiblockDefinition> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.STRING.fieldOf("name")
                            .forGetter(definition -> definition.translationKey),

                    Codec.INT.listOf().comapFlatMap(
                                    list -> {
                                        if (list.size() != 3) {
                                            return DataResult.<Vec3i>error(
                                                    () -> "Expected exactly 3 integers for Vec3i"
                                            );
                                        }

                                        return DataResult.success(
                                                new Vec3i(list.get(0), list.get(1), list.get(2))
                                        );
                                    },
                                    vec -> List.of(vec.getX(), vec.getY(), vec.getZ())
                            ).fieldOf("size")
                            .forGetter(definition -> definition.size),

                    Codec.INT.listOf().comapFlatMap(
                                    list -> {
                                        if (list.size() != 3) {
                                            return DataResult.<Vec3i>error(
                                                    () -> "Expected exactly 3 integers for Vec3i"
                                            );
                                        }

                                        return DataResult.success(
                                                new Vec3i(list.get(0), list.get(1), list.get(2))
                                        );
                                    },
                                    vec -> List.of(vec.getX(), vec.getY(), vec.getZ())
                            ).fieldOf("origin")
                            .forGetter(definition -> definition.origin),

                    Codec.unboundedMap(CHARACTER_CODEC, BlockRequirement.CODEC).fieldOf("key")
                            .forGetter(definition -> definition.key),

                    Codec.STRING.listOf().listOf()
                            .fieldOf("patterns")
                            .forGetter(definition -> definition.patterns),

                    ResourceLocation.CODEC.fieldOf("catalyst")
                            .forGetter(requirement -> requirement.catalyst)


            ).apply(instance, MultiblockDefinition::new));

    public BlockState getBlockState(int x, int y, int z) {
        char character = patterns.get(y).get(z).charAt(x);

        BlockRequirement requirement = key.get(character);

        return requirement.getBlockState();
    }

    public List<MultiblockRenderBlock> getRenderBlocks() {
        List<MultiblockRenderBlock> blocks = new ArrayList<>();

        for (int y = 0; y < size.getY(); y++) {
            for (int z = 0; z < size.getZ(); z++) {
                for (int x = 0; x < size.getX(); x++) {
                    BlockState state = getBlockState(x, y, z);

                    if (state.isAir()) continue;

                    blocks.add(new MultiblockRenderBlock(state, x, y, z));
                }
            }
        }

        return blocks;
    }
}
