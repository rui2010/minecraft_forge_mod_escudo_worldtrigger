// ...existing code...
package com.example.escudo;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class EscudoSpawner {
    public static void spawnEscudo(Player player, Direction direction) {
        if (player == null || direction == null) return;

        BlockPos pos = player.blockPosition().relative(direction);
        Level level = player.level;

        // サーバー側でのみ処理する
        if (level.isClientSide) {
            player.displayClientMessage(Component.literal("サーバー側で処理してください"), true);
            return;
        }

        // XPチェック（必要に応じて調整）
        if (player.totalExperience >= 30) {
            player.giveExperiencePoints(-30);
            // FACING プロパティを設定してブロックを置く
            level.setBlock(pos, ModBlocks.ESCUDO_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, direction), 3);

            if (pos.equals(player.blockPosition().below())) {
                player.setDeltaMovement(player.getDeltaMovement().add(0, 1.5, 0));
                player.hasImpulse = true;
            }
        } else {
            player.displayClientMessage(Component.literal("XPが足りません（30XP必要）"), true);
        }
    }

    // クライアントからの入力要求をサーバーで処理するためのヘルパー。
    // クライアント側はプレイヤーの視線方向などを元にパケットを作り、サーバーでこのメソッドを呼ぶこと。
    public static void handleSpawnRequest(Player player) {
        if (player == null) return;
        Level level = player.level;
        if (level.isClientSide) {
            // クライアント側から直接は呼ばないでください（デバッグ用メッセージ）
            player.displayClientMessage(Component.literal("クライアントからは直接呼べません。サーバーへパケット送信してください。"), true);
            return;
        }

        // プレイヤーの視線から簡易的なターゲット点を決定して向きを計算
        Vec3 start = player.getEyePosition(1.0F);
        Vec3 end = start.add(player.getLookAngle().scale(3.0)); // 3ブロック先を参照
        Direction dir = calculateDirection(start, end);
        spawnEscudo(player, dir);
    }

    public static Direction calculateDirection(Vec3 start, Vec3 end) {
        Vec3 diff = end.subtract(start);
        if (diff.x > 0.5) return Direction.EAST;
        if (diff.x < -0.5) return Direction.WEST;
        if (diff.z > 0.5) return Direction.SOUTH;
        if (diff.z < -0.5) return Direction.NORTH;
        if (diff.y > 0.5) return Direction.UP;
        if (diff.y < -0.5) return Direction.DOWN;
        return Direction.NORTH;
    }
}