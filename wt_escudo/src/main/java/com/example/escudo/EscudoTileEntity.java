package com.example.escudo;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class EscudoTileEntity extends BlockEntity {
    private int durability = 13;

    public EscudoTileEntity(BlockPos pos, BlockState state) {
        super(ModTileEntities.ESCUDO_TILE_ENTITY.get(), pos, state);
    }

    public boolean damage(int amount) {
        this.durability -= amount;
        if (this.durability <= 0) {
            if (level != null && !level.isClientSide) {
                level.removeBlock(worldPosition, false);
            }
            return true;
        }
        setChanged();
        return false;
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.durability = tag.getInt("durability");
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("durability", this.durability);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, EscudoTileEntity be) {
        // no-op for now
    }
}
