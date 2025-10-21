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

        if (!level.isClientSide) {
            boolean active = player.getPersistentData().getBoolean("wt_shield_active");
            player.getPersistentData().putBoolean("wt_shield_active", !active);
            String msg = !active ? "WT Escudo: シールドを有効化しました" : "WT Escudo: シールドを無効化しました";
            player.sendSystemMessage(Component.literal(msg));
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
    @Override
    public boolean onDroppedByPlayer(ItemStack stack, Player player) {
        Level level = player.level();
        if (level.isClientSide) return true;

        // 立ち・しゃがみ問わず、盾サイズを順番に切り替え
        int size = player.getPersistentData().getInt("wt_shield_size");
        size = (size % 4) + 1; // 1→2→3→4→1...
        player.getPersistentData().putInt("wt_shield_size", size);
        String msg = "WT Escudo: 盾サイズを切り替えました（" + size + ")";
        player.sendSystemMessage(Component.literal(msg));
        return true;
    }
}
