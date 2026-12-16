package net.aepherastudios.industreon.block.entity;

import net.aepherastudios.industreon.block.IndustreonBlockEntities;
import net.aepherastudios.industreon.block.util.FluidPipeInteractable;
import net.aepherastudios.industreon.item.custom.TongsItem;
import net.aepherastudios.industreon.recipe.IndustreonRecipeTypes;
import net.aepherastudios.industreon.recipe.type.QuenchingRecipe;
import net.aepherastudios.industreon.util.IndustreonTags;
import net.aepherastudios.industreon.util.NamedFluidTank;
import net.aepherastudios.industreon.util.NamedFluidTankHolder;
import net.aepherastudios.industreon.util.PipeConnectable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.ArrayList;
import java.util.Optional;

public class QuenchingBarrelBlockEntity extends BlockEntity implements FluidPipeInteractable, PipeConnectable {

    private final NamedFluidTank fluidTank = new NamedFluidTank(1000, "tank") {
        @Override
        protected void onContentsChanged() {
            if (level != null && !level.isClientSide) {
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
            setChanged();
        }
    };

    private final NamedFluidTankHolder fluidTankHolder = new NamedFluidTankHolder(new ArrayList<>());

    public QuenchingBarrelBlockEntity(BlockPos pos, BlockState blockState) {
        super(IndustreonBlockEntities.QUENCHING_BARREL_BE.get(), pos, blockState);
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
        tag.put("tank", fluidTank.writeToNBT(registries, new CompoundTag()));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        fluidTank.readFromNBT(registries, tag.getCompound("tank"));
        setChanged();
    }

    @Override
    public FluidPortBlockEntity.FluidPortState getFluidPortState() {
        return FluidPortBlockEntity.FluidPortState.ACCEPTOR;
    }

    @Override
    public NamedFluidTank getFluidTank() {
        return fluidTank;
    }

    public ItemInteractionResult process(ItemStack tongs) {
        ItemStack itemStack = TongsItem.getHeldItem(tongs);
        Optional<RecipeHolder<QuenchingRecipe>> recipe = level.getRecipeManager().getRecipeFor(IndustreonRecipeTypes.QUENCHING_TYPE.get(), new SingleRecipeInput(itemStack), level);


        if (recipe.isEmpty()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        int amount = fluidTank.getFluidAmount();
        QuenchingRecipe quenchingRecipe = recipe.get().value();
        if (fluidTank.getFluid().is(Fluids.WATER)) {
            if (amount < 125) {
                return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
            } else {
                if (level.isClientSide()) return ItemInteractionResult.SUCCESS;
                ItemStack resultItem = quenchingRecipe.getOutput();
                TongsItem.setHeldItem(tongs, resultItem);
                for (int i = 0; i < 10; i++) {
                    spawnQuenchingParticles();
                    level.playSound(null, this.getBlockPos(), SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 1.0f, 1.0f);
                }
                fluidTank.drain(125, IFluidHandler.FluidAction.EXECUTE);
                return ItemInteractionResult.SUCCESS;
            }
        } else {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
    }

    private void spawnQuenchingParticles() {
        if (!(level instanceof ServerLevel serverLevel)) return;

        serverLevel.sendParticles(
                ParticleTypes.POOF,
                worldPosition.getX() + 0.5,
                worldPosition.getY() + 0.8,
                worldPosition.getZ() + 0.5,
                8,
                0.2, 0.1, 0.2,
                0.04
        );

        serverLevel.sendParticles(
                ParticleTypes.FLAME,
                worldPosition.getX() + 0.5,
                worldPosition.getY() + 0.6,
                worldPosition.getZ() + 0.5,
                4,
                0.15, 0.05, 0.15,
                0.03
        );
    }
}
