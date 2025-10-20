// ...existing code...
package com.example.escudo;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.client.ClientRegistry;
import org.lwjgl.glfw.GLFW;

import java.util.function.Supplier;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.fmllegacy.network.NetworkDirection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;

/**
 * クライアント側のキー入力処理とサーバーへのスポーン要求パケット送信。
 * ClientSetup から register() を呼んでキーバインド登録を行ってください。
 */
@Mod.EventBusSubscriber(modid = EscudoMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class KeyInputHandler {
    // キーバインド（Rキー）
    private static final KeyMapping SPAWN_KEY =
            new KeyMapping("key.wt_escudo.spawn_escudo", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.gameplay");

    // ネットワークチャネル（シンプルな1メッセージ構成）
    private static final String PROTOCOL_VERSION = "1";
    private static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(EscudoMod.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    // 初期化フラグ
    private static boolean initialized = false;

    // 登録メソッド（ClientSetup から呼ぶ想定）
    public static void register() {
        if (initialized) return;
        initialized = true;

        // キーを登録
        ClientRegistry.registerKeyBinding(SPAWN_KEY);

        // イベントバス登録（tick イベントでキーを監視）
        MinecraftForge.EVENT_BUS.addListener(KeyInputHandler::onClientTick);

        // ネットワークメッセージ登録（id 0）
        CHANNEL.registerMessage(0, SpawnRequestPacket.class,
                SpawnRequestPacket::encode, SpawnRequestPacket::decode, SpawnRequestPacket::handle);
    }

    // クライアント側の Tick でキー押下を検出してサーバーへ送信
    private static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // キーが押された瞬間にサーバーへ要求を送る
        if (SPAWN_KEY.consumeClick()) {
            // クライアント側で視線から向きを推定してサーバへ送る選択肢もあるが、
            // ここではサーバー側でプレイヤー視線を元に処理するハンドラを呼ぶ設計にする。
            CHANNEL.sendToServer(new SpawnRequestPacket());
        }
    }

    // 既存の GLFW 生イベントを使いたい場合の互換ハンドラ（不要であれば残さなくて良い）
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        // 生の GLFW イベントを特別扱いしたい場合に使う（例：押下長押し計測など）
    }

    // 空パケット（出力なし）
    public static class SpawnRequestPacket {
        public SpawnRequestPacket() {}

        public static void encode(SpawnRequestPacket pkt, FriendlyByteBuf buf) {
            // なし
        }

        public static SpawnRequestPacket decode(FriendlyByteBuf buf) {
            return new SpawnRequestPacket();
        }

        public static void handle(SpawnRequestPacket pkt, Supplier<NetworkEvent.Context> ctxSupplier) {
            NetworkEvent.Context ctx = ctxSupplier.get();
            // サーバースレッドで処理する
            ctx.enqueueWork(() -> {
                ServerPlayer serverPlayer = ctx.getSender();
                if (serverPlayer != null) {
                    // サーバー側で処理（視線から向きを算出してスポーン）
                    EscudoSpawner.handleSpawnRequest(serverPlayer);
                }
            });
            ctx.setPacketHandled(true);
        }
    }
}
// ...existing code...