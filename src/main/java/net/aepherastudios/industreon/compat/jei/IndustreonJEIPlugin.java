package net.aepherastudios.industreon.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.compat.jei.category.*;
import net.aepherastudios.industreon.item.IndustreonItems;
import net.aepherastudios.industreon.multiblock.*;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.*;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@JeiPlugin
public class IndustreonJEIPlugin implements IModPlugin {

    private BasicCokingCategory basicCokingCategory;
    private CokingCategory cokingCategory;
    private SteelmakingCategory steelmakingCategory;
    private MultiblockCategory multiblockCategory;
    private BilletForgingCategory billetForgingCategory;
    private ForgingCategory forgingCategory;
    private AlloyingCategory alloyingCategory;

    @Override
    public ResourceLocation getPluginUid() {
        return Industreon.asResource("jei_plugin");
    }

    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();

        basicCokingCategory = new BasicCokingCategory(guiHelper);
        cokingCategory = new CokingCategory(guiHelper);
        multiblockCategory = new MultiblockCategory(guiHelper);
        steelmakingCategory = new SteelmakingCategory(guiHelper);
        billetForgingCategory = new BilletForgingCategory(guiHelper);
        forgingCategory = new ForgingCategory(guiHelper);
        alloyingCategory = new AlloyingCategory(guiHelper);

        registration.addRecipeCategories(
                basicCokingCategory,
                cokingCategory,
                steelmakingCategory,
                multiblockCategory,
                billetForgingCategory,
                forgingCategory,
                alloyingCategory
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            RecipeManager manager = server.getRecipeManager();

            List<RecipeHolder<BasicCokingRecipe>> basicCokingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.BASIC_COKING_TYPE.get());
            List<RecipeHolder<CokingRecipe>> cokingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.COKING_TYPE.get());
            List<RecipeHolder<SteelmakingRecipe>> steelmakingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.STEELMAKING_TYPE.get());
            List<RecipeHolder<BilletForgingRecipe>> billetForgingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.BILLET_FORGING_TYPE.get());
            List<RecipeHolder<ForgingRecipe>> forgingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.FORGING_TYPE.get());
            List<RecipeHolder<AlloyingRecipe>> alloyingRecipes = manager.getAllRecipesFor(IndustreonRecipeTypes.ALLOYING_TYPE.get());

            registration.addRecipes(BasicCokingCategory.RECIPE_TYPE, basicCokingRecipes);
            registration.addRecipes(CokingCategory.RECIPE_TYPE, cokingRecipes);
            registration.addRecipes(SteelmakingCategory.RECIPE_TYPE, steelmakingRecipes);
            registration.addRecipes(BilletForgingCategory.RECIPE_TYPE, billetForgingRecipes);
            registration.addRecipes(ForgingCategory.RECIPE_TYPE, forgingRecipes);
            registration.addRecipes(AlloyingCategory.RECIPE_TYPE, alloyingRecipes);
        }
        registration.addRecipes(MultiblockCategory.RECIPE_TYPE, getMultiblockRegistry());

        registration.addIngredientInfo(List.of(IndustreonBlocks.BURNER.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.burner"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.FIREBOX.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.firebox"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.BASIC_COKING_OVEN.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.basic_coking_oven"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.ALLOYER.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.alloyer"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.COKING_OVEN_CONTROLLER.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.coking_oven_controller"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.REFRACTORY_VENT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.refractory_vent"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.BLAST_FURNACE_CONTROLLER.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.blast_furnace_controller"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.BLAST_FURNACE_VENT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.blast_furnace_vent"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.HEAT_DUCT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.heat_duct"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.ITEM_PORT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.item_port"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.FLUID_PORT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.fluid_port"));
        registration.addIngredientInfo(List.of(IndustreonBlocks.ENERGY_PORT.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("block.jei.industreon.energy_port"));

        registration.addIngredientInfo(List.of(IndustreonItems.COAL_COKE.asItem().getDefaultInstance()), VanillaTypes.ITEM_STACK,
                Component.translatable("item.jei.industreon.coal_coke"));
    }

    public List<MultiblockRecipe> getMultiblockRegistry() {
        List<MultiblockRecipe> multiblockRecipes = new ArrayList<>();

        for (Map.Entry<ResourceLocation, MultiblockDefinition> entry : MultiblockManager.getMultiblocks().entrySet()) {
            MultiblockDefinition definition = entry.getValue();

            Map<ResourceLocation, Integer> materials = MultiblockMaterialCounter.countedMaterials(definition);
            List<MultiblockMaterial> materialList = MultiblockMaterialCounter.createMaterials(materials);

            multiblockRecipes.add(new MultiblockRecipe(entry.getKey(), definition, materialList));
        }

        return multiblockRecipes;
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registerMultiblockCatalysts(registration);

        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.BASIC_COKING_OVEN.get()), BasicCokingCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.COKING_OVEN_CONTROLLER.get()), CokingCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.BLAST_FURNACE_CONTROLLER.get()), SteelmakingCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.BILLET_FORGE.get()), BilletForgingCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.FORGE_ANVIL.get()), ForgingCategory.RECIPE_TYPE);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.ALLOYER.get()), AlloyingCategory.RECIPE_TYPE);

        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.BURNER_FURNACE.get()), RecipeTypes.SMELTING);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.BURNER.get()), RecipeTypes.FUELING);
        registration.addRecipeCatalyst(new ItemStack(IndustreonBlocks.FIREBOX.get()), RecipeTypes.FUELING);
    }

    public void registerMultiblockCatalysts(IRecipeCatalystRegistration registration) {
        for (MultiblockDefinition definition : MultiblockManager.getMultiblocks().values()) {

            Block catalyst = BuiltInRegistries.BLOCK.get(definition.catalyst);
            registration.addRecipeCatalyst(new ItemStack(catalyst), MultiblockCategory.RECIPE_TYPE);
        }
    }
}
