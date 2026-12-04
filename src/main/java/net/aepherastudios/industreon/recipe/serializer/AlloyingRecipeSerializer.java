package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class AlloyingRecipeSerializer implements RecipeSerializer<AlloyingRecipe> {

    public static final MapCodec<AlloyingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    CountedIngredient.CODEC.codec()
                            .listOf(1, 3)
                            .fieldOf("ingredients")
                            .forGetter(AlloyingRecipe::getCountedIngredients),
                    ItemStack.CODEC.fieldOf("result").forGetter(AlloyingRecipe::getResults),
                    Codec.INT.fieldOf("cookTime").forGetter(AlloyingRecipe::getCookTime)
                    ).apply(instance, AlloyingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, AlloyingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    CountedIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()),
                    AlloyingRecipe::getCountedIngredients,
                    ItemStack.STREAM_CODEC,
                    AlloyingRecipe::getResults,
                    ByteBufCodecs.VAR_INT,
                    AlloyingRecipe::getCookTime,
                    AlloyingRecipe::new
            );

    @Override
    public MapCodec<AlloyingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, AlloyingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
