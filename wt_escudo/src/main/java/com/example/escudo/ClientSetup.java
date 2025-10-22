package com.example.escudo;

import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

public class ClientSetup {
    public static KeyMapping escudoKey;
    public static KeyMapping escudoSizeKey;

    public static void init(RegisterKeyMappingsEvent event) {
        escudoKey = new KeyMapping("key.escudo.activate", GLFW.GLFW_KEY_R, "key.categories.escudo");
        escudoSizeKey = new KeyMapping("key.escudo.size", GLFW.GLFW_KEY_V, "key.categories.escudo");
        event.register(escudoKey);
        event.register(escudoSizeKey);
    }
}
