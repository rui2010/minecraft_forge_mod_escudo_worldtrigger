package com.example.escudo;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(EscudoMod.MODID)
public class EscudoMod {
    public static final String MODID = "wt_escudo";

    public EscudoMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);

        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModTileEntities.TILE_ENTITIES.register(bus);

        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientSetup::register);

        MinecraftForge.EVENT_BUS.register(new KeyInputHandler());
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Register network packets on common setup so it's available on both sides
    // NetworkHandlerは不要
    }
}
