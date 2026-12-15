package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.QuenchingRecipe;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class QuenchingRecipeSerializer implements RecipeSerializer<QuenchingRecipe> {

    public static final MapCodec<QuenchingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(QuenchingRecipe::getIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(QuenchingRecipe::getOutput)
            ).apply(instance, QuenchingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, QuenchingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, QuenchingRecipe::getIngredient,
                    ItemStack.STREAM_CODEC, QuenchingRecipe::getOutput,
                    QuenchingRecipe::new
            );

    @Override
    public MapCodec<QuenchingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, QuenchingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
