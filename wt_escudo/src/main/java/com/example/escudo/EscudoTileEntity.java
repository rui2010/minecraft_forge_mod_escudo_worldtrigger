// ...existing code...
package com.example.escudo;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Escudo 用の BlockEntity（TileEntity） - ブロックの状態保持・同期・入力受け皿を用意します。
 *
 * 注意:
 * - ModTileEntities での登録（DeferredRegister）を行ってください（例: ModTileEntities.ESCUDO_TILE_ENTITY）。
 * - ブロック右クリックやキー入力から toggleActive()/setActive() を呼ぶことで状態を切り替えられます。
 */
public class EscudoTileEntity extends BlockEntity {
    private boolean active = false;

    public EscudoTileEntity(BlockPos pos, BlockState state) {
        super(ModTileEntities.ESCUDO_TILE_ENTITY.get(), pos, state); // ModTileEntities の登録を前提
    }

    public boolean isActive() {
        return active;
    }

    // サーバー側で呼ぶ: 状態をセットしてクライアントへ同期
    public void setActive(boolean value) {
        this.active = value;
        markDirty();
        syncToClient();
    }

    // サーバー側で呼ぶ: トグルしてプレイヤーへ簡易メッセージ
    public void toggleActive(Player triggerer) {
        setActive(!this.active);
        if (level != null && !level.isClientSide && triggerer != null) {
            String msg = this.active ? "WT Escudo: シールドを有効化しました" : "WT Escudo: シールドを無効化しました";
            triggerer.sendMessage(Component.literal(msg), triggerer.getUUID());
        }
    }

    // ブロック状態の変更をクライアントへ通知するヘルパー
    private void syncToClient() {
        if (level != null) {
            BlockState state = getBlockState();
            level.sendBlockUpdated(worldPosition, state, state, 3);
        }
    }

    // NBT 読み書き（保存／読み込み）
    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.active = tag.getBoolean("wt_shield_active");
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putBoolean("wt_shield_active", this.active);
    }

    // 任意の常時処理を行う場合の tick ヘルパー（登録時に参照できるように static にしてあります）
    public static void tick(Level level, BlockPos pos, BlockState state, EscudoTileEntity be) {
        if (level == null) return;
        if (level.isClientSide) {
            // クライアント側の視覚処理（パーティクル等）をここに置けます（非必須）
            return;
        }

        // 例: アクティブ状態なら周囲のエンティティに効果を与える等（実装は必要に応じて追加）
        // 現時点では何もしない（将来的な拡張ポイント）
    }
}
// ...existing code...