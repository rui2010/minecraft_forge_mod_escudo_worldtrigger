package com.example.escudo;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
// import文削除: Materialは不要
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.Nullable;

public class EscudoBlock extends Block implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final IntegerProperty SIZE = IntegerProperty.create("size", 1, 4); // 1:1×1, 2:3×3, 3:5×5, 4:7×7

    public EscudoBlock(BlockBehaviour.Properties props) {
        super(props);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(SIZE, 1));
    }


    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
        builder.add(SIZE);
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new EscudoTileEntity(pos, state);
    }

    @Override
    public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext context) {
        int size = state.getValue(SIZE);
        switch (size) {
            case 1: // 1×1×0.3
                return Block.box(0, 0, 6.4, 16, 16, 9.2); // Z:2.8ピクセル厚
            case 2: // 3×3×0.6
                return Block.box(-16, -16, 4.8, 32, 32, 11.2); // Z:6.4ピクセル厚
            case 3: // 5×5×0.9
                return Block.box(-32, -32, 2.8, 48, 48, 14.0); // Z:11.2ピクセル厚
            case 4: // 7×7×1.2
                return Block.box(-48, -48, 0.8, 64, 64, 16.8); // Z:16ピクセル厚
            default:
                return Block.box(0, 0, 6.4, 16, 16, 9.2);
        }
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(BlockGetter world, BlockState state, BlockEntityType<T> type) {
        return (lvl, p, s, be) -> {
            if (be instanceof EscudoTileEntity et) {
                EscudoTileEntity.tick(lvl, p, s, et);
            }
        };
    }
}
