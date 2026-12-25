package net.aepherastudios.industreon.menu.custom;

import com.google.common.collect.Lists;
import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.block.entity.ForgeAnvilBlockEntity;
import net.aepherastudios.industreon.menu.IndustreonMenuTypes;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.items.SlotItemHandler;

import java.util.List;

public class ForgeAnvilMenu extends AbstractContainerMenu {

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;

    private static final int INV_SLOT_START = 2;
    private static final int INV_SLOT_END = 29;
    private static final int HOTBAR_SLOT_START = 29;
    private static final int HOTBAR_SLOT_END = 38;

    private final ContainerLevelAccess access;
    private final Level level;
    private final ForgeAnvilBlockEntity blockEntity;

    private final DataSlot selectedRecipeIndex;
    private ItemStack input = ItemStack.EMPTY;

    private Runnable slotUpdateListener = () -> {};

    private List<RecipeHolder<ForgingRecipe>> recipes;

    public ForgeAnvilMenu(int containerId, Inventory inv, FriendlyByteBuf extraData) {
        this(containerId, inv, (ForgeAnvilBlockEntity) inv.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    public ForgeAnvilMenu(int containerId, Inventory playerInventory, ForgeAnvilBlockEntity blockEntity) {
        super(IndustreonMenuTypes.FORGE_ANVIL_MENU.get(), containerId);

        this.blockEntity = blockEntity;
        this.input = blockEntity.getItemStackHandler().getStackInSlot(INPUT_SLOT).copy();
        this.level = playerInventory.player.level();
        this.access = ContainerLevelAccess.create(level, blockEntity.getBlockPos());

        this.selectedRecipeIndex = DataSlot.standalone();
        this.recipes = Lists.newArrayList();

        this.addSlot(new SlotItemHandler(blockEntity.getItemStackHandler(), INPUT_SLOT, 20, 33) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return false;
            }
        });

        this.addSlot(new SlotItemHandler(blockEntity.getItemStackHandler(), OUTPUT_SLOT, 143, 33) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return false;
            }
        });

        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.addSlot(new Slot(playerInventory,
                        column + row * 9 + 9,
                        8 + column * 18,
                        84 + row * 18));
            }
        }

        for (int column = 0; column < 9; ++column) {
            this.addSlot(new Slot(playerInventory,
                    column,
                    8 + column * 18,
                    142));
        }

        this.addDataSlot(this.selectedRecipeIndex);
        setupRecipeList(this.input);
    }

    public void refreshRecipes() {
        ItemStack stack = blockEntity.getItemStackHandler()
                .getStackInSlot(INPUT_SLOT);

        if (!ItemStack.matches(stack, input)) {
            input = stack.copy();
            setupRecipeList(stack);
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            itemstack = stack.copy();

            if (index >= INV_SLOT_START && index < INV_SLOT_END) {
                if (!this.moveItemStackTo(stack, HOTBAR_SLOT_START, HOTBAR_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (index >= HOTBAR_SLOT_START && index < HOTBAR_SLOT_END) {
                if (!this.moveItemStackTo(stack, INV_SLOT_START, INV_SLOT_END, false)) {
                    return ItemStack.EMPTY;
                }
            } else {
                return ItemStack.EMPTY;
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            slot.onTake(player, stack);
        }

        return itemstack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                pPlayer, IndustreonBlocks.FORGE_ANVIL.get());
    }

    private SingleRecipeInput createRecipeInput() {
        return new SingleRecipeInput(blockEntity.getItemStackHandler().getStackInSlot(INPUT_SLOT));
    }

    private void setupRecipeList(ItemStack stack) {
        recipes.clear();
        selectedRecipeIndex.set(-1);

        if (!stack.isEmpty()) {
            recipes = level.getRecipeManager().getRecipesFor(
                    IndustreonRecipeTypes.FORGING_TYPE.get(),
                    createRecipeInput(),
                    level
            );

            ForgingRecipe currentRecipe = blockEntity.getCurrentRecipe();

            if (currentRecipe != null) {
                for (int i = 0; i < recipes.size(); i++) {
                    if (recipes.get(i).value() == currentRecipe) {
                        selectedRecipeIndex.set(i);
                        break;
                    }
                }
            }
        }

        this.slotUpdateListener.run();
    }

    public void slotsChanged(Container inventory) {
        ItemStack stack = blockEntity.getItemStackHandler().getStackInSlot(INPUT_SLOT);

        if (!ItemStack.matches(stack, input)) {
            input = stack.copy();
            setupRecipeList(stack);
            blockEntity.setRecipe(null);
        }
    }

    public void registerUpdateListener(Runnable listener) {
        this.slotUpdateListener = listener;
    }

    public List<RecipeHolder<ForgingRecipe>> getRecipes() {
        return this.recipes;
    }

    public int getNumRecipes() {
        return this.recipes.size();
    }

    public boolean hasInputItem() {
        return !this.input.isEmpty() && !this.recipes.isEmpty();
    }

    public int getSelectedRecipeIndex() {
        return this.selectedRecipeIndex.get();
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id >= 0 && id < recipes.size()) {
            selectedRecipeIndex.set(id);

            ForgingRecipe recipe = recipes.get(id).value();
            blockEntity.setRecipe(recipe);
        }

        return true;
    }

    @Override
    public void broadcastChanges() {
        ItemStack stack = blockEntity.getItemStackHandler()
                .getStackInSlot(0);

        if (!ItemStack.matches(stack, input)) {
            input = stack.copy();
            setupRecipeList(stack);
            blockEntity.setRecipe(null);
        }

        super.broadcastChanges();
    }
}
