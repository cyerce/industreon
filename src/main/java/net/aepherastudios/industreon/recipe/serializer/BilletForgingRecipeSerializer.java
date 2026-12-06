package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.type.BilletForgingRecipe;
import net.aepherastudios.industreon.recipe.util.CountedIngredient;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class BilletForgingRecipeSerializer implements RecipeSerializer<BilletForgingRecipe> {

    public static final MapCodec<BilletForgingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    CountedIngredient.CODEC.codec()
                            .fieldOf("ingredient")
                            .forGetter(BilletForgingRecipe::getIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(BilletForgingRecipe::getResult),
                    Codec.INT.fieldOf("cookTime").forGetter(BilletForgingRecipe::getCookTime),
                    Codec.STRING.fieldOf("size").forGetter(BilletForgingRecipe::getBilletSizeString)
            ).apply(instance, BilletForgingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, BilletForgingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    CountedIngredient.STREAM_CODEC,
                    BilletForgingRecipe::getIngredient,
                    ItemStack.STREAM_CODEC,
                    BilletForgingRecipe::getResult,
                    ByteBufCodecs.VAR_INT,
                    BilletForgingRecipe::getCookTime,
                    ByteBufCodecs.STRING_UTF8,
                    BilletForgingRecipe::getBilletSizeString,
                    BilletForgingRecipe::new
            );

    @Override
    public MapCodec<BilletForgingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, BilletForgingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
