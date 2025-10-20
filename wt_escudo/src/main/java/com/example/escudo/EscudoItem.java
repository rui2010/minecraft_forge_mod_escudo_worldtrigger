package com.example.escudo;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EscudoItem extends Item {
    public EscudoItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // サーバー側で状態を切り替え、プレイヤーにメッセージを送る
        if (!level.isClientSide) {
            CompoundTag persistent = player.getPersistentData();
            boolean active = persistent.getBoolean("wt_shield_active");
            persistent.putBoolean("wt_shield_active", !active);

            String msg = !active ? "WT Escudo: シールドを有効化しました" : "WT Escudo: シールドを無効化しました";
            player.sendMessage(Component.literal(msg), player.getUUID());
        } else {
            // クライアント側では簡易ログ（デバッグ用）
            player.displayClientMessage(Component.literal("[wt_escudo] use (client)"), true);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    // ヘルパー：現在のシールド状態を取得（サーバー/クライアント双方で使える）
    public static boolean isShieldActive(Player player) {
        return player.getPersistentData().getBoolean("wt_shield_active");
    }
}