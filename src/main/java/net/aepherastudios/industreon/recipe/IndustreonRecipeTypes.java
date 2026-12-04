package net.aepherastudios.industreon.recipe;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.recipe.serializer.AlloyingRecipeSerializer;
import net.aepherastudios.industreon.recipe.serializer.BasicCokingRecipeSerializer;
import net.aepherastudios.industreon.recipe.serializer.CokingRecipeSerializer;
import net.aepherastudios.industreon.recipe.serializer.SteelmakingRecipeSerializer;
import net.aepherastudios.industreon.recipe.type.AlloyingRecipe;
import net.aepherastudios.industreon.recipe.type.BasicCokingRecipe;
import net.aepherastudios.industreon.recipe.type.CokingRecipe;
import net.aepherastudios.industreon.recipe.type.SteelmakingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class IndustreonRecipeTypes {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, Industreon.MOD_ID);

    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, Industreon.MOD_ID);

    public static final Supplier<RecipeType<BasicCokingRecipe>> BASIC_COKING_TYPE =
            RECIPE_TYPES.register("basic_coking", () -> RecipeType.simple(Industreon.asResource("basic_coking")));

    public static final Supplier<RecipeSerializer<BasicCokingRecipe>> BASIC_COKING_SERIALIZER =
            RECIPE_SERIALIZERS.register("basic_coking", BasicCokingRecipeSerializer::new);

    public static final Supplier<RecipeType<CokingRecipe>> COKING_TYPE =
            RECIPE_TYPES.register("coking", () -> RecipeType.simple(Industreon.asResource("coking")));

    public static final Supplier<RecipeSerializer<CokingRecipe>> COKING_SERIALIZER =
            RECIPE_SERIALIZERS.register("coking", CokingRecipeSerializer::new);

    public static final Supplier<RecipeType<AlloyingRecipe>> ALLOYING_TYPE =
            RECIPE_TYPES.register("alloying", () -> RecipeType.simple(Industreon.asResource("alloying")));

    public static final Supplier<RecipeSerializer<AlloyingRecipe>> ALLOYING_SERIALIZER =
            RECIPE_SERIALIZERS.register("alloying", AlloyingRecipeSerializer::new);

    public static final Supplier<RecipeType<SteelmakingRecipe>> STEELMAKING_TYPE =
            RECIPE_TYPES.register("steelmaking", () -> RecipeType.simple(Industreon.asResource("alloying")));

    public static final Supplier<RecipeSerializer<SteelmakingRecipe>> STEELMAKING_SERIALIZER =
            RECIPE_SERIALIZERS.register("steelmaking", SteelmakingRecipeSerializer::new);

    public static void register(IEventBus modEventBus){
        RECIPE_SERIALIZERS.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
    }

}
