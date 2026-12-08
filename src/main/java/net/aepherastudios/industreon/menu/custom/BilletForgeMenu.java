package net.aepherastudios.industreon.menu.custom;

import net.aepherastudios.industreon.block.IndustreonBlocks;
import net.aepherastudios.industreon.block.entity.BilletForgeBlockEntity;
import net.aepherastudios.industreon.menu.IndustreonMenuTypes;
import net.aepherastudios.industreon.recipe.type.BilletForgingRecipe;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.SlotItemHandler;


public class BilletForgeMenu extends AbstractContainerMenu {
    private final BilletForgeBlockEntity blockEntity;
    private final Level level;
    private final ContainerData data;

    public BilletForgeMenu(int pContainerId, Inventory inv, FriendlyByteBuf extraData) {
        this(pContainerId, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()),
                new SimpleContainerData(5));
    }

    public BilletForgeMenu(int pContainerId, Inventory inv, BlockEntity entity, ContainerData data){
        super(IndustreonMenuTypes.BILLET_FORGE_MENU.get(), pContainerId);
        checkContainerSize(inv, 3);
        blockEntity = ((BilletForgeBlockEntity) entity);
        this.level = inv.player.level();
        this.data = data;

        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        this.addSlot(new SlotItemHandler(blockEntity.itemHandler, 0, 56, 17));
        this.addSlot(new SlotItemHandler(blockEntity.itemHandler, 1, 116, 35) {
            @Override
            public boolean mayPickup(Player player) {
                return false;
            }
        });
        this.addSlot(new SlotItemHandler(blockEntity.itemHandler, 2, 56, 53));

        addDataSlots(data);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (!slot.hasItem() || !slot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }

        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        itemstack = stack.copy();

        boolean moved;

        if (index < TE_INVENTORY_FIRST_SLOT_INDEX) {

            if (stack.getBurnTime(null) > 0) {
                moved = this.moveItemStackTo(
                        stack,
                        TE_INVENTORY_FIRST_SLOT_INDEX + 2,
                        TE_INVENTORY_FIRST_SLOT_INDEX + 3,
                        false
                );

                if (!moved) {
                    moved = this.moveItemStackTo(
                            stack,
                            TE_INVENTORY_FIRST_SLOT_INDEX,
                            TE_INVENTORY_FIRST_SLOT_INDEX + 1,
                            false
                    );
                }
            } else {
                moved = this.moveItemStackTo(
                        stack,
                        TE_INVENTORY_FIRST_SLOT_INDEX,
                        TE_INVENTORY_FIRST_SLOT_INDEX + 1,
                        false
                );
            }

        } else {
            moved = this.moveItemStackTo(
                    stack,
                    VANILLA_FIRST_SLOT_INDEX,
                    TE_INVENTORY_FIRST_SLOT_INDEX,
                    false
            );
        }

        if (!moved) return ItemStack.EMPTY;

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        return itemstack;
    }

    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;
    private static final int TE_INVENTORY_SLOT_COUNT = 3;


    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id < 0 || id > 2) return false;

        BilletForgingRecipe.BilletSize size = switch (id) {
            case 0 -> BilletForgingRecipe.BilletSize.SMALL;
            case 1 -> BilletForgingRecipe.BilletSize.MEDIUM;
            case 2 -> BilletForgingRecipe.BilletSize.LARGE;
            default -> throw new IllegalStateException();
        };

        setBilletSize(size);

        player.level().playSound(null, BlockPos.containing(player.position()), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS);

        return true;
    }

    public boolean isLit() {
        return getLitTime() > 0;
    }

    public int getLitTime() {
        return data.get(2);
    }

    public int getLitDuration() {
        return data.get(3);
    }

    public BilletForgingRecipe.BilletSize getBilletSize() {
        return BilletForgingRecipe.BilletSize.values()[data.get(4)];
    }

    public void setBilletSize(BilletForgingRecipe.BilletSize billetSize) {
        blockEntity.setBilletSize(billetSize);
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                pPlayer, IndustreonBlocks.BILLET_FORGE.get());
    }

    public boolean isCrafting() {
        return data.get(0) > 0;
    }

    public int getScaledProgress() {
        int progress = this.data.get(0);
        int maxProgress = this.data.get(1);
        int progressArrowSize = 26;

        return maxProgress != 0 && progress != 0 ? progress * progressArrowSize / maxProgress : 0;
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, 8 + l * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    public ContainerData getData() {
        return data;
    }
}
