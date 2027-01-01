package net.aepherastudios.industreon.event;

import net.aepherastudios.industreon.Industreon;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = Industreon.MOD_ID)
public class RecipeRemover {

    private static final Set<ResourceLocation> REMOVED_RECIPES = Set.of(
            ResourceLocation.withDefaultNamespace("iron_sword"),
            ResourceLocation.withDefaultNamespace("iron_pickaxe"),
            ResourceLocation.withDefaultNamespace("iron_axe"),
            ResourceLocation.withDefaultNamespace("iron_shovel"),
            ResourceLocation.withDefaultNamespace("iron_hoe"),
            ResourceLocation.withDefaultNamespace("golden_sword"),
            ResourceLocation.withDefaultNamespace("golden_pickaxe"),
            ResourceLocation.withDefaultNamespace("golden_axe"),
            ResourceLocation.withDefaultNamespace("golden_shovel"),
            ResourceLocation.withDefaultNamespace("golden_hoe"),
            ResourceLocation.withDefaultNamespace("diamond_sword"),
            ResourceLocation.withDefaultNamespace("diamond_pickaxe"),
            ResourceLocation.withDefaultNamespace("diamond_axe"),
            ResourceLocation.withDefaultNamespace("diamond_shovel"),
            ResourceLocation.withDefaultNamespace("diamond_hoe"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_smelting_raw_iron"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_smelting_iron_ore"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_smelting_deepslate_iron_ore"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_blasting_raw_iron"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_blasting_iron_ore"),
            ResourceLocation.withDefaultNamespace("iron_ingot_from_blasting_deepslate_iron_ore"),
            ResourceLocation.withDefaultNamespace("glass"),
            ResourceLocation.withDefaultNamespace("stonecutter")
    );

    @SubscribeEvent
    public static void onAddReloadListener(AddReloadListenerEvent event) {
        RecipeManager manager = event.getServerResources().getRecipeManager();

        event.addListener(new RecipeRemovalListener(manager));
    }

    private static class RecipeRemovalListener extends SimplePreparableReloadListener<Void> {

        private final RecipeManager manager;

        public RecipeRemovalListener(RecipeManager manager) {
            this.manager = manager;
        }

        @Override
        protected Void prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
            return null;
        }

        @Override
        protected void apply(Void nothing, ResourceManager resourceManager, ProfilerFiller profiler) {
            List<RecipeHolder<?>> recipes = manager.getRecipes()
                    .stream()
                    .filter(recipe -> !REMOVED_RECIPES.contains(recipe.id()))
                    .toList();

            manager.replaceRecipes(recipes);
        }
    }

}