package com.example.escudo;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.common.MinecraftForge;

@Mod("escudo")
public class EscudoMod {
    public EscudoMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(ClientSetup::init);
        ModEntities.ENTITIES.register(FMLJavaModLoadingContext.get().getModEventBus());
        MinecraftForge.EVENT_BUS.register(new KeyInputHandler());
        MinecraftForge.EVENT_BUS.register(new RenderOverlayHandler());
    }
}
