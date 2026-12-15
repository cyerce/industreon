package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.CokingRecipe;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.fluids.FluidStack;

public class ForgingRecipeSerializer implements RecipeSerializer<ForgingRecipe> {

    public static final MapCodec<ForgingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Ingredient.CODEC.fieldOf("ingredient").forGetter(ForgingRecipe::getIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(ForgingRecipe::getResult),
                    Codec.INT.fieldOf("bonks").forGetter(ForgingRecipe::getBonks),
                    Codec.FLOAT.fieldOf("pitch").forGetter(ForgingRecipe::getPitch)
            ).apply(instance, ForgingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ForgingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC, ForgingRecipe::getIngredient,
                    ItemStack.STREAM_CODEC, ForgingRecipe::getResult,
                    ByteBufCodecs.INT, ForgingRecipe::getBonks,
                    ByteBufCodecs.FLOAT, ForgingRecipe::getPitch,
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
