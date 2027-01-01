package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.item.custom.TongsInteractableItem;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.menu.custom.ForgeAnvilMenu;
import net.aepherastudios.industreon.recipe.type.ForgingRecipe;
import net.aepherastudios.industreon.util.ITongsInteractable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class ForgeAnvilBlockEntity extends BlockEntity implements MenuProvider, ITongsInteractable {

    public final int INPUT_SLOT = 0;
    public final int OUTPUT_SLOT = 1;
    private int bonks;
    private int bonkTotal;
    private boolean forging;

    @Nullable
    private ForgingRecipe currentRecipe;

    private final ItemStackHandler itemStackHandler = new ItemStackHandler(2) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();

            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }

            if (slot == INPUT_SLOT) {
                currentRecipe = null;
                bonks = 0;
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot == OUTPUT_SLOT) return false;
            return slot == INPUT_SLOT;
        }
    };

    public ForgeAnvilBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.FORGE_ANVIL_BE.get(), pos, blockState);
        bonkTotal = 1;
        bonks = 0;
        forging = false;
    }

    public void bonk(BlockPos pos, Level level, int amount) {

        if (currentRecipe == null) return;
        if (itemStackHandler.getStackInSlot(INPUT_SLOT).isEmpty()) return;
        if (!itemStackHandler.getStackInSlot(OUTPUT_SLOT).isEmpty()) return;

        bonkTotal = currentRecipe.getBonks();
        float pitch = currentRecipe.getPitch();
        level.playSound(null, pos, SoundEvents.ANVIL_LAND, SoundSource.BLOCKS, 1.0f, pitch);

        if (bonks >= bonkTotal) {
            process(currentRecipe, pos);
            bonks = 0;
            forging = false;
            level.playSound(null, pos, SoundEvents.BELL_RESONATE, SoundSource.BLOCKS);
        } else {
            bonks += amount;
        }
        int rand = level.random.nextInt(4, 10);

        for (int i = 1; i <= rand; i++) {
            level.addParticle(
                    ParticleTypes.CRIT,
                    pos.getX() + 0.5,
                    pos.getY() + 1.05,
                    pos.getZ() + 0.5,
                    (level.random.nextDouble() - 0.5) * 0.6,
                    level.random.nextDouble() * 0.25,
                    (level.random.nextDouble() - 0.5) * 0.6
            );
        }
    }

    public void process(ForgingRecipe recipe, BlockPos pos) {
        itemStackHandler.extractItem(INPUT_SLOT, 1, false);

        ItemStack outputSlot = itemStackHandler.getStackInSlot(OUTPUT_SLOT);
        if (outputSlot.isEmpty()) {
            itemStackHandler.setStackInSlot(OUTPUT_SLOT, recipe.getResult().copy());
        } else {
            outputSlot.grow(recipe.getResult().copy().getCount());
        }

        ItemStack byproduct = recipe.getByproduct().orElse(ItemStack.EMPTY);

        if (!byproduct.isEmpty()) {
            level.addFreshEntity(new ItemEntity(level, pos.getX(), pos.getY(), pos.getZ(), byproduct));
        }

        currentRecipe = null;

        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }

        RandomSource random = level.getRandom();
        int amount = recipe.getExperience().orElse(0);
        if (amount > 0) {
            for (int i = 0; i < amount; i++) {
                ExperienceOrb orb = new ExperienceOrb(
                        level,
                        pos.getX() + 0.5,
                        pos.getY() + 1,
                        pos.getZ() + 0.5,
                        1
                );

                orb.setDeltaMovement(
                        (random.nextDouble() - 0.5) * 0.3,
                        random.nextDouble() * 0.3 + 0.1,
                        (random.nextDouble() - 0.5) * 0.3
                );

                level.addFreshEntity(orb);
            }
        }
        setChanged();
    }

    public void setRecipe(ForgingRecipe recipe) {
        if (recipe != null) {
            currentRecipe = recipe;
            bonks = 0;
            bonkTotal = recipe.getBonks();
            forging = true;
        } else {
            currentRecipe = null;
            forging = false;
        }
    }

    public ItemStackHandler getItemStackHandler() {
        return itemStackHandler;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.industreon.forge_anvil");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new ForgeAnvilMenu(i, inventory, this);
    }

    @Override
    public InteractionResult interactWithTongs(TongsItem.TongsState tongsState, ItemStack tongsItem) {
        if (tongsState != null) {
            if (tongsState == TongsItem.TongsState.BILLET) {
                if (itemStackHandler.getStackInSlot(INPUT_SLOT).isEmpty()) {
                    if (level.isClientSide) return InteractionResult.SUCCESS;
                    itemStackHandler.setStackInSlot(INPUT_SLOT, TongsItem.getHeldItem(tongsItem));
                    TongsItem.clearTongs(tongsItem);
                    setChanged();
                    return InteractionResult.SUCCESS;
                } else {
                    return InteractionResult.FAIL;
                }
            } else {
                return InteractionResult.FAIL;
            }
        } else if (tongsState == null && itemStackHandler.getStackInSlot(OUTPUT_SLOT).getItem() instanceof TongsInteractableItem){
            if (level.isClientSide) return InteractionResult.SUCCESS;
            ItemStack extracted = itemStackHandler.extractItem(OUTPUT_SLOT, 1, false);
            TongsItem.setHeldItem(tongsItem, extracted);
            return InteractionResult.SUCCESS;
        } else if (tongsState == null && itemStackHandler.getStackInSlot(INPUT_SLOT).getItem() instanceof TongsInteractableItem){
            if (level.isClientSide) return InteractionResult.SUCCESS;
            ItemStack extracted = itemStackHandler.extractItem(INPUT_SLOT, 1, false);
            TongsItem.setHeldItem(tongsItem, extracted);
            bonkTotal = 0;
            bonks = 0;
            currentRecipe = null;
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.PASS;
        }
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemStackHandler.getSlots());
        for (int i = 0; i < itemStackHandler.getSlots(); i++) {
            inventory.setItem(i, itemStackHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    public @Nullable ForgingRecipe getCurrentRecipe() {
        return currentRecipe;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        loadAdditional(tag, registries);
    }

    @Override
    public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet, HolderLookup.Provider registries) {
        loadAdditional(packet.getTag(), registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("forging", forging);
        tag.put("inventory", itemStackHandler.serializeNBT(registries));
        tag.putInt("bonks", bonks);
        tag.putInt("bonk_total", bonkTotal);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        forging = tag.getBoolean("forging");
        itemStackHandler.deserializeNBT(registries, tag.getCompound("inventory"));
        bonks = tag.getInt("bonks");
        bonkTotal = tag.getInt("bonk_total");
        setChanged();
    }
}
