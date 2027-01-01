package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class ForgingRecipeSerializer implements RecipeSerializer<ForgingRecipe> {

    public static final MapCodec<ForgingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(ForgingRecipe::getIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(ForgingRecipe::getResult),
                    Codec.INT.fieldOf("bonks").forGetter(ForgingRecipe::getBonks),
                    Codec.FLOAT.fieldOf("pitch").forGetter(ForgingRecipe::getPitch),
                    Codec.INT.optionalFieldOf("experience").forGetter(ForgingRecipe::getExperience),
                    ItemStack.CODEC.optionalFieldOf("byproduct").forGetter(ForgingRecipe::getByproduct)
                    ).apply(instance, ForgingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ForgingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, ForgingRecipe::getIngredient,
                    ItemStack.STREAM_CODEC, ForgingRecipe::getResult,
                    ByteBufCodecs.INT.cast(), ForgingRecipe::getBonks,
                    ByteBufCodecs.FLOAT.cast(), ForgingRecipe::getPitch,
                    ByteBufCodecs.optional(ByteBufCodecs.INT.cast()), ForgingRecipe::getExperience,
                    ByteBufCodecs.optional(ItemStack.OPTIONAL_STREAM_CODEC), ForgingRecipe::getByproduct,
                    ForgingRecipe::new
            );

    @Override
    public MapCodec codec() {
        return CODEC;
    }

    @Override
    public StreamCodec streamCodec() {
        return STREAM_CODEC;
    }
}
