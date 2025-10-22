package com.example.escudo;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.core.Direction;

public class EscudoSpawner {
    public static void spawn(Player player, Direction facing) {
        int size = EscudoSizeManager.getCurrentSize();
        int xpCost = EscudoSizeManager.getXpCost();

        if (player.totalExperience < xpCost) {
            player.displayClientMessage(Component.literal("XPが足りません（必要: " + xpCost + "）"), true);
            return;
        }

        player.giveExperiencePoints(-xpCost);

        Vec3 look = player.getLookAngle();
        Vec3 pos = player.position().add(look.scale(2.0));

        EscudoEntity escudo = new EscudoEntity(ModEntities.ESCUDO_ENTITY.get(), player.level());
        escudo.setPos(pos.x, pos.y, pos.z);
        escudo.setSize(size);
        escudo.setFacing(facing);

        Direction vertical = facing == Direction.UP || facing == Direction.DOWN ? facing : Direction.DOWN;
        escudo.setSpawnDirection(vertical);

        player.level().addFreshEntity(escudo);

        if (pos.distanceTo(player.position()) < 1.0) {
            player.setDeltaMovement(player.getDeltaMovement().add(0, 1.5, 0));
            player.hasImpulse = true;
        }
    }
}
