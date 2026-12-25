package net.aepherastudios.industreon.recipe.serializer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.aepherastudios.industreon.recipe.type.PuddlingRecipe;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

public class PuddlingRecipeSerializer implements RecipeSerializer<PuddlingRecipe> {

    public static final MapCodec<PuddlingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    SizedFluidIngredient.FLAT_CODEC.fieldOf("ingredient").forGetter(PuddlingRecipe::getFluidIngredient),
                    ItemStack.CODEC.fieldOf("result").forGetter(PuddlingRecipe::getResult)
            ).apply(instance, PuddlingRecipe::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PuddlingRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    SizedFluidIngredient.STREAM_CODEC, PuddlingRecipe::getFluidIngredient,
                    ItemStack.STREAM_CODEC, PuddlingRecipe::getResult,
                    PuddlingRecipe::new
            );

    @Override
    public MapCodec<PuddlingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, PuddlingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
