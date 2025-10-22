package com.example.escudo;

import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraft.client.Minecraft;

public class RenderOverlayHandler {
    @SubscribeEvent
    public void onRender(RenderGuiOverlayEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && (mc.player.getMainHandItem().getItem() instanceof EscudoItem ||
                                  mc.player.getOffhandItem().getItem() instanceof EscudoItem)) {
            int size = EscudoSizeManager.getCurrentSize();
            event.getGuiGraphics().drawString(mc.font, "Escudo Size: " + size, 10, 10, 0xFFFFFF, false);
        }
    }
}
