package com.example.escudo;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public class EscudoEntity extends Entity {
    private int hp = 5;
    private int size = 1;
    private Direction facing = Direction.NORTH;
    private boolean fromCeiling = false;
    private boolean animating = true;
    private int animationTicks = 0;

    public EscudoEntity(EntityType<? extends EscudoEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setFacing(Direction facing) {
        this.facing = facing;
    }

    public void setSpawnDirection(Direction dir) {
        this.fromCeiling = dir == Direction.UP;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        hp -= amount;
        if (hp <= 0) {
            this.discard();
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        if (animating) {
            animationTicks++;
            double progress = Math.min(animationTicks / 20.0, 1.0); // 0.0〜1.0
            double offsetY = fromCeiling ? -1.0 + progress : -1.0 + progress;
            this.setPos(this.getX(), this.getY() + offsetY, this.getZ());

            if (animationTicks >= 20) {
                animating = false;
            }
        }

        for (Entity e : level().getEntities(this, this.getBoundingBox().inflate(0.1))) {
            if (e != this && !(e instanceof EscudoEntity)) {
                Vec3 push = e.position().subtract(this.position()).normalize().scale(0.5);
                e.setDeltaMovement(e.getDeltaMovement().add(push));
                e.hasImpulse = true;
            }
        }
    }

    @Override
    protected void defineSynchedData() {}

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        hp = tag.getInt("hp");
        size = tag.getInt("size");
        facing = Direction.byName(tag.getString("facing"));
        fromCeiling = tag.getBoolean("fromCeiling");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("hp", hp);
        tag.putInt("size", size);
        tag.putString("facing", facing.getName());
        tag.putBoolean("fromCeiling", fromCeiling);
    }
}
