package com.example.escudo;

import net.minecraft.world.entity.player.Player;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.Direction;

public class EscudoPreviewHandler {
    public static void showPreview(Player player, Direction facing) {
        Vec3 look = player.getLookAngle();
        Vec3 pos = player.position().add(look.scale(2.0));
        int size = EscudoSizeManager.getCurrentSize();

        for (int x = -size / 2; x <= size / 2; x++) {
            for (int z = -size / 2; z <= size / 2; z++) {
                player.level().addParticle(ParticleTypes.END_ROD, pos.x + x, pos.y, pos.z + z, 0, 0, 0);
            }
        }
    }
}
