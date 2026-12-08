package net.felipe.unusual_prehistory.entity.utils;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class UP2SwimPitch {
    private final Entity entity;
    private final float maxPitch;
    private final float smoothing;
    private float pitch;
    private float roll;
    public UP2SwimPitch(Entity entity, float maxPitch, float smoothing) { this.entity = entity; this.maxPitch = maxPitch; this.smoothing = Math.max(1.0F, smoothing); }
    public void tick() {
        double dx = this.entity.getX() - this.entity.xo;
        double dy = this.entity.getY() - this.entity.yo;
        double dz = this.entity.getZ() - this.entity.zo;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        float target = (float)(-Mth.atan2(dy, Math.max(horizontal, 1.0E-5D)) * Mth.RAD_TO_DEG);
        this.pitch += (Mth.clamp(target, -this.maxPitch, this.maxPitch) - this.pitch) / this.smoothing;
        this.roll += (0.0F - this.roll) / this.smoothing;
    }
    public float getPitch(float partialTick) { return this.pitch; }
    public float getRoll(float partialTick) { return this.roll; }
}
