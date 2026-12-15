package net.aepherastudios.industreon.recipe.util;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class CountedIngredient {
    public static final CountedIngredient EMPTY = new CountedIngredient(Ingredient.EMPTY, 0);
    private final Ingredient ingredient;
    private final int count;


    public CountedIngredient(Ingredient ingredient, int count) {
        this.ingredient = ingredient;
        this.count = count;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public int getCount() {
        return count;
    }

    public boolean matches(ItemStack stack) {
        return count > 0 && stack.getCount() >= count && ingredient.test(stack);
    }

    public static final MapCodec<CountedIngredient> CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Ingredient.MAP_CODEC_NONEMPTY
                            .forGetter(CountedIngredient::getIngredient),

                    Codec.intRange(1, Integer.MAX_VALUE)
                            .optionalFieldOf("count", 1)
                            .forGetter(CountedIngredient::getCount)
            ).apply(instance, CountedIngredient::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CountedIngredient> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC,
                    CountedIngredient::getIngredient,
                    ByteBufCodecs.VAR_INT,
                    CountedIngredient::getCount,
                    CountedIngredient::new
            );
}
