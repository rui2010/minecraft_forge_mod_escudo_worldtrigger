package com.example.escudo;

import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;

public class KeyInputHandler {
    private static boolean wasPressed = false;
    private static Direction escudoFacing = Direction.NORTH;

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (ClientSetup.escudoKey.isDown()) {
            escudoFacing = getEscudoFacing(mc.player);
            EscudoPreviewHandler.showPreview(mc.player, escudoFacing);
            wasPressed = true;
        } else {
            if (wasPressed) {
                EscudoSpawner.spawn(mc.player, escudoFacing);
                wasPressed = false;
            }
        }

        if (ClientSetup.escudoSizeKey.consumeClick()) {
            EscudoSizeManager.cycleSize();
        }
    }

    private static Direction getEscudoFacing(net.minecraft.client.player.LocalPlayer player) {
        var look = player.getLookAngle();
        double x = look.x;
        double y = look.y;
        double z = look.z;

        if (Math.abs(y) > Math.abs(x) && Math.abs(y) > Math.abs(z)) {
            return y > 0 ? Direction.UP : Direction.DOWN;
        } else if (Math.abs(x) > Math.abs(z)) {
            return x > 0 ? Direction.EAST : Direction.WEST;
        } else {
            return z > 0 ? Direction.SOUTH : Direction.NORTH;
        }
    }
}
