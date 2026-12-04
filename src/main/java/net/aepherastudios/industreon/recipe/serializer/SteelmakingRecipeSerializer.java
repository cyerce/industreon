package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.type.SteelmakingRecipe;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.fluids.FluidStack;

public class SteelmakingRecipeSerializer implements RecipeSerializer<SteelmakingRecipe> {
    public static final MapCodec<SteelmakingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    CountedIngredient.CODEC.codec()
                            .listOf(1, 3)
                            .fieldOf("ingredients")
                            .forGetter(SteelmakingRecipe::getCountedIngredients),
                    FluidStack.CODEC.listOf(2, 2)
                            .fieldOf("results")
                            .forGetter(SteelmakingRecipe::getResults),
                    Codec.INT.fieldOf("cookTime").forGetter(SteelmakingRecipe::getCookTime)
            ).apply(instance, SteelmakingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SteelmakingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    CountedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()),
                    SteelmakingRecipe::getCountedIngredients,
                    FluidStack.STREAM_CODEC.apply(ByteBufCodecs.list()),
                    SteelmakingRecipe::getResults,
                    ByteBufCodecs.VAR_INT,
                    SteelmakingRecipe::getCookTime,
                    SteelmakingRecipe::new
            );

    @Override
    public MapCodec<SteelmakingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, SteelmakingRecipe> streamCodec() {
        return STREAM_CODEC;
    }

}
