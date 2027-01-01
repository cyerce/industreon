package net.aepherastudios.industreon.multiblock;

import net.aepherastudios.industreon.Industreon;
import net.aepherastudios.industreon.block.entity.FluidPortBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class MultiblockValidator {

    public static Direction getFinalFace(Direction faceClicked){
        if (faceClicked == null || faceClicked == Direction.UP || faceClicked == Direction.DOWN){
            return Direction.NORTH;
        } else {
            return faceClicked;
        }
    }

    public static boolean validate(Direction faceClicked, Level level, BlockPos pos, String name){
        MultiblockDefinition multiblock = MultiblockManager.getMultiblock(name);
        Direction finalFace;

        if (multiblock == null) {
            Industreon.LOGGER.info("Multiblock Null");
            return false;
        }

        if (faceClicked == null || faceClicked == Direction.DOWN || faceClicked == Direction.UP){
            finalFace = Direction.NORTH;
        } else {
            finalFace = faceClicked;
        }

        for (int y = 0; y < multiblock.patterns.size(); y++) {
            List<String> layer = multiblock.patterns.get(y);

            for (int z = 0; z < layer.size(); z++) {
                String row = layer.get(z);

                for (int x = 0; x < row.length(); x++){
                    char character = row.charAt(x);
                    BlockRequirement requirement = multiblock.key.get(character);
                    if (requirement == null) {
                        Industreon.LOGGER.info("Requirement Null");
                        return false;
                    }
                    Vec3i blueprintPos = new Vec3i(x, y, z);
                    Vec3i relativePos = getRelativePosition(blueprintPos, multiblock.origin);
                    BlockPos worldPos = getWorldPosition(pos, relativePos, finalFace);

                    BlockState actualState = level.getBlockState(worldPos);

                    if (!requirement.matches(actualState, getBlockRotation(finalFace))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void setPorts(Direction multiblockFacing, Level level, BlockPos pos, String name) {
        MultiblockDefinition multiblock = MultiblockManager.getMultiblock(name);

        if (multiblock == null) {
            return;
        }

        for (int y = 0; y < multiblock.patterns.size(); y++) {
            List<String> layer = multiblock.patterns.get(y);

            for (int z = 0; z < layer.size(); z++) {
                String row = layer.get(z);

                for (int x = 0; x < row.length(); x++){
                    Vec3i blueprintPos = new Vec3i(x, y, z);
                    Vec3i relativePos = getRelativePosition(blueprintPos, multiblock.origin);
                    BlockPos worldPos = getWorldPosition(pos, relativePos, multiblockFacing);
                    BlockEntity actualBlockEntity = level.getBlockEntity(worldPos);

                    char character = row.charAt(x);
                    BlockRequirement requirement = multiblock.key.get(character);

                    if (actualBlockEntity instanceof IHaveController iHaveController) {
                        iHaveController.setController(pos);
                    }

                    if (actualBlockEntity instanceof FluidPortBlockEntity fluidPortBlockEntity) {

                        if (requirement.getTank().isPresent()) {
                            fluidPortBlockEntity.setTankName(requirement.getTank().get());
                        } else {
                            fluidPortBlockEntity.setTankName(null);
                        }


                        if (requirement.getFluidPortState().isPresent()) {
                            fluidPortBlockEntity.setFluidPortState(requirement.getFluidPortState().get());
                            fluidPortBlockEntity.setState(requirement.getFluidPortState().get());
                        } else {
                            fluidPortBlockEntity.setFluidPortState(FluidPortBlockEntity.FluidPortState.NONE);
                            fluidPortBlockEntity.setState(FluidPortBlockEntity.FluidPortState.NONE);
                        }

                        fluidPortBlockEntity.refreshNetworkMembership();
                    }
                }
            }
        }
    }

    public static void invalidatePorts(Direction multiblockFacing, Level level, BlockPos pos, String name) {
        MultiblockDefinition multiblock = MultiblockManager.getMultiblock(name);

        if (multiblock == null) {
            return;
        }

        for (int y = 0; y < multiblock.patterns.size(); y++) {
            List<String> layer = multiblock.patterns.get(y);

            for (int z = 0; z < layer.size(); z++) {
                String row = layer.get(z);

                for (int x = 0; x < row.length(); x++){
                    Vec3i blueprintPos = new Vec3i(x, y, z);
                    Vec3i relativePos = getRelativePosition(blueprintPos, multiblock.origin);
                    BlockPos worldPos = getWorldPosition(pos, relativePos, multiblockFacing);
                    BlockEntity actualBlockEntity = level.getBlockEntity(worldPos);

                    if (actualBlockEntity instanceof IHaveController iHaveController) {
                        iHaveController.invalidateController();
                    }
                }
            }
        }
    }

    public static Vec3i rotatePosition(Vec3i relativePos, Direction facing) {
        return switch (facing) {
            case NORTH -> relativePos;
            case EAST -> new Vec3i(-relativePos.getZ(), relativePos.getY(), relativePos.getX());
            case SOUTH -> new Vec3i(-relativePos.getX(), relativePos.getY(), -relativePos.getZ());
            case WEST -> new Vec3i(relativePos.getZ(), relativePos.getY(), -relativePos.getX());
            default -> relativePos;
        };
    }

    public static Vec3i getRelativePosition(Vec3i blueprintPos, Vec3i origin) {
        return blueprintPos.subtract(origin);
    }

    public static BlockPos getWorldPosition(BlockPos controllerPos, Vec3i relativePos, Direction facing){
        Vec3i rotatedPos = rotatePosition(relativePos, facing);
        return controllerPos.offset(rotatedPos);
    }

    private static Rotation getBlockRotation(Direction facing) {
        return switch (facing) {
            case NORTH -> Rotation.NONE;
            case EAST -> Rotation.CLOCKWISE_90;
            case SOUTH -> Rotation.CLOCKWISE_180;
            case WEST -> Rotation.COUNTERCLOCKWISE_90;
            default -> Rotation.NONE;
        };
    }
}
