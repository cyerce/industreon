package net.aepherastudios.industreon.recipe;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.recipe.serializer.*;
import net.aepherastudios.industreon.recipe.type.*;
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

    public static final Supplier<RecipeType<BilletForgingRecipe>> BILLET_FORGING_TYPE =
            RECIPE_TYPES.register("billet_forging", () -> RecipeType.simple(Industreon.asResource("billet_forging")));

    public static final Supplier<RecipeSerializer<BilletForgingRecipe>> BILLET_FORGING_SERIALIZER =
            RECIPE_SERIALIZERS.register("billet_forging", BilletForgingRecipeSerializer::new);

    public static final Supplier<RecipeType<ForgingRecipe>> FORGING_TYPE =
            RECIPE_TYPES.register("forging", () -> RecipeType.simple(Industreon.asResource("forging")));

    public static final Supplier<RecipeSerializer<ForgingRecipe>> FORGING_SERIALIZER =
            RECIPE_SERIALIZERS.register("forging", ForgingRecipeSerializer::new);

    public static final Supplier<RecipeType<QuenchingRecipe>> QUENCHING_TYPE =
            RECIPE_TYPES.register("quenching", () -> RecipeType.simple(Industreon.asResource("quenching")));

    public static final Supplier<RecipeSerializer<QuenchingRecipe>> QUENCHING_SERIALIZER =
            RECIPE_SERIALIZERS.register("quenching", QuenchingRecipeSerializer::new);

    public static final Supplier<RecipeType<PuddlingRecipe>> PUDDLING_TYPE =
            RECIPE_TYPES.register("puddling", () -> RecipeType.simple(Industreon.asResource("puddling")));

    public static final Supplier<RecipeSerializer<PuddlingRecipe>> PUDDLING_SERIALIZER =
            RECIPE_SERIALIZERS.register("puddling", PuddlingRecipeSerializer::new);



    public static void register(IEventBus modEventBus){
        RECIPE_SERIALIZERS.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
    }

}
