// ...existing code...
package com.example.escudo;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
// import文削除: ClientRegistryは不要
import org.lwjgl.glfw.GLFW;
import net.minecraftforge.event.TickEvent;

/**
 * クライアント側のキー入力処理とサーバーへのスポーン要求パケット送信。
 * ClientSetup から register() を呼んでキーバインド登録を行ってください。
 */
@Mod.EventBusSubscriber(modid = EscudoMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class KeyInputHandler {
    // キーバインド（Rキー と Eキー for offhand）
    private static final KeyMapping SPAWN_KEY =
        new KeyMapping("key.wt_escudo.spawn_escudo", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.gameplay");
    private static final KeyMapping SPAWN_OFFHAND_KEY =
        new KeyMapping("key.wt_escudo.spawn_escudo_offhand", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_E, "key.categories.gameplay");

    // 長押し状態の追跡
    private static boolean pressing = false;
    private static Vec3 pressStartEye = Vec3.ZERO;
    private static boolean pressingOffhand = false;

    // 初期化フラグ
    private static boolean initialized = false;

    // 登録メソッド（ClientSetup から呼ぶ想定）
    public static void register() {
        if (initialized) return;
        initialized = true;

    // キーを登録
    // Forge 1.20.4ではRegisterKeyMappingsEventで登録
    // イベントハンドラで以下のように登録してください:
    // event.register(SPAWN_KEY);
    // event.register(SPAWN_OFFHAND_KEY);

    // イベントバス登録（tick イベントでキーを監視）
    MinecraftForge.EVENT_BUS.addListener(KeyInputHandler::onClientTick);

    // NetworkHandlerは不要
    }

    // クライアント側の Tick でキー押下を検出してサーバーへ送信
    private static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
    Minecraft mc = Minecraft.getInstance();
    if (mc.player == null) return;

        // 押し始め
        if (SPAWN_KEY.isDown() && !pressing && !SPAWN_OFFHAND_KEY.isDown()) {
            pressing = true;
            pressStartEye = mc.player.getEyePosition(1.0F);
            pressingOffhand = false;
        }
        if (SPAWN_OFFHAND_KEY.isDown() && !pressing && !SPAWN_KEY.isDown()) {
            pressing = true;
            pressingOffhand = true;
            pressStartEye = mc.player.getEyePosition(1.0F);
        }

        // 解放時（押してたけど今は押していない）
        if (pressing) {
            boolean nowDown = (!pressingOffhand && SPAWN_KEY.isDown()) || (pressingOffhand && SPAWN_OFFHAND_KEY.isDown());
            if (!nowDown) {
                // release
                Vec3 releaseEye = mc.player.getEyePosition(1.0F).add(mc.player.getLookAngle().scale(3.0));
                // 直接EscudoSpawnerを呼び出す（ネットワーク不要）
                EscudoSpawner.handleSpawnFromPacket(mc.player, pressStartEye, releaseEye, pressingOffhand);
                pressing = false;
                pressingOffhand = false;
                pressStartEye = Vec3.ZERO;
            }
        }
    }

    // 既存の GLFW 生イベントを使いたい場合の互換ハンドラ（不要であれば残さなくて良い）
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        // 生の GLFW イベントを特別扱いしたい場合に使う（例：押下長押し計測など）
    }

    // (network packet handling is implemented in NetworkHandler)
}
// ...existing code...