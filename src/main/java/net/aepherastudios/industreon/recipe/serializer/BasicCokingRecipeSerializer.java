package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.BasicCokingRecipe;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.stream.IntStream;

public class BasicCokingRecipeSerializer implements RecipeSerializer<BasicCokingRecipe> {

    public static final MapCodec<BasicCokingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(BasicCokingRecipe::getIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(BasicCokingRecipe::getResult),
                    Codec.INT.fieldOf("cookTime").forGetter(BasicCokingRecipe::getCookTime)
            ).apply(instance, BasicCokingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, BasicCokingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, BasicCokingRecipe::getIngredient,
                    ItemStack.STREAM_CODEC, BasicCokingRecipe::getResult,
                    ByteBufCodecs.INT, BasicCokingRecipe::getCookTime,
                    BasicCokingRecipe::new
            );

    @Override
    public MapCodec<BasicCokingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, BasicCokingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
