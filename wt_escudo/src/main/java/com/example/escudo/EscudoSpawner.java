package com.example.escudo;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class EscudoSpawner {
    public static void handleSpawnFromPacket(Player player, Vec3 startEye, Vec3 endEye, boolean offhand) {
        if (player == null) return;
        Level level = player.level();
        if (level.isClientSide) return;

        // Decide direction based on vector from startEye to endEye
        Direction dir = calculateDirection(startEye, endEye);

        // Place the block one block in front of where the player is looking (rounded)
        BlockPos target = player.blockPosition().relative(dir);

        // Try to set block with facing property if available
        try {
            level.setBlock(target, ModBlocks.ESCUDO_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, dir), 3);
        } catch (Exception ex) {
            // fallback: just set block
            level.setBlock(target, ModBlocks.ESCUDO_BLOCK.get().defaultBlockState(), 3);
        }
    }

    public static Direction calculateDirection(Vec3 start, Vec3 end) {
        Vec3 diff = end.subtract(start);
        double dx = diff.x;
        double dy = diff.y;
        double dz = diff.z;

        // Use larger component to determine horizontal/vertical bias
        if (Math.abs(dy) > Math.abs(dx) && Math.abs(dy) > Math.abs(dz)) {
            return dy > 0 ? Direction.UP : Direction.DOWN;
        }

        if (Math.abs(dx) > Math.abs(dz)) {
            return dx > 0 ? Direction.EAST : Direction.WEST;
        } else {
            return dz > 0 ? Direction.SOUTH : Direction.NORTH;
        }
    }
}
