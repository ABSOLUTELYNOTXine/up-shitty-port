package net.felipe.unusual_prehistory.entity.utils;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;

public class UP2SwimmingMoveControl extends MoveControl {

    private final float maxTurn;
    private final float acceleration;

    public UP2SwimmingMoveControl(Mob mob, float maxTurn, float acceleration) {
        super(mob);
        this.maxTurn = maxTurn;
        this.acceleration = acceleration;
    }

    @Override
    public void tick() {
        if (this.operation != Operation.MOVE_TO) {
            this.mob.setSpeed(0.0F);
            return;
        }

        this.operation = Operation.WAIT;

        double dx = this.wantedX - this.mob.getX();
        double dy = this.wantedY - this.mob.getY();
        double dz = this.wantedZ - this.mob.getZ();

        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
        double distance = Math.sqrt(
                horizontalDistance * horizontalDistance + dy * dy
        );

        if (distance < 0.05D) {
            this.mob.setSpeed(0.0F);
            this.mob.setDeltaMovement(
                    this.mob.getDeltaMovement().scale(0.8D)
            );
            return;
        }

        if (horizontalDistance > 1.0E-5D) {
            float targetYaw = (float) (
                    Mth.atan2(dz, dx) * (180F / Math.PI)
            ) - 90.0F;

            this.mob.setYRot(
                    this.rotlerp(this.mob.getYRot(), targetYaw, this.maxTurn)
            );

            this.mob.yBodyRot = this.mob.getYRot();
        }

        this.mob.setSpeed(
                (float) (this.speedModifier * this.acceleration)
        );

        double accelerationX = 0.0D;
        double accelerationZ = 0.0D;

        if (horizontalDistance > 1.0E-5D) {
            accelerationX = dx / horizontalDistance * this.acceleration;
            accelerationZ = dz / horizontalDistance * this.acceleration;
        }

        double accelerationY = Mth.clamp(
                dy * 0.04D,
                -this.acceleration,
                this.acceleration
        );

        this.mob.setDeltaMovement(
                this.mob.getDeltaMovement().add(
                        accelerationX,
                        accelerationY,
                        accelerationZ
                )
        );
    }
}