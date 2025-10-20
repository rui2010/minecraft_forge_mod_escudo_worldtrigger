// ...existing code...
package com.example.escudo;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(EscudoMod.MODID)
public class EscudoMod {
    public static final String MODID = "escudo";

    public EscudoMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);

        ModItems.register(bus);
        ModBlocks.register(bus);

        // クライアント側の入力準備（KeyBinding登録・クライアントイベントの登録）
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientSetup::register);

        // 共通イベント（キー入力ハンドラ等）を登録
        MinecraftForge.EVENT_BUS.register(new KeyInputHandler());
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // 共通初期化処理：ネットワークチャネルやサーバー側の初期化をここに置く
        // 例: NetworkHandler.init(); （必要なら実装してください）
    }
}
// ...existing code...