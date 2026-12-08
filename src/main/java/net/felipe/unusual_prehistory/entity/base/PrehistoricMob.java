package net.felipe.unusual_prehistory.entity.base;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

/** Base class for UP2 prehistoric animals, implemented with vanilla Minecraft APIs. */
public abstract class PrehistoricMob extends TamableAnimal {
    public static final int COMMAND_WANDER = 0;
    public static final int COMMAND_SIT = 1;
    private static final EntityDataAccessor<Integer> COMMAND = SynchedEntityData.defineId(PrehistoricMob.class, EntityDataSerializers.INT);

    protected PrehistoricMob(EntityType<? extends PrehistoricMob> entityType, Level level) {
        super(entityType, level);
        this.setPersistenceRequired();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(COMMAND, COMMAND_WANDER);
    }

    public int getCommand() { return this.entityData.get(COMMAND); }
    public void setCommand(int command) { this.entityData.set(COMMAND, command); this.setOrderedToSit(command == COMMAND_SIT); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
    }

    public void tryToTame(net.minecraft.world.entity.player.Player player, net.minecraft.world.item.ItemStack food, int chance, int attempts) {
        if (this.level().isClientSide) return;
        if (this.getRandom().nextInt(Math.max(1, chance)) == 0) {
            this.tame(player);
            this.setCommand(COMMAND_WANDER);
            this.level().broadcastEntityEvent(this, (byte) 7);
        } else {
            this.level().broadcastEntityEvent(this, (byte) 6);
        }
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) { return 0.0F; }

    @Override
    public boolean requiresCustomPersistence() { return true; }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) { return !this.requiresCustomPersistence(); }

    @Override
    public boolean canFallInLove() { return false; }

    @Override
    public double getFluidJumpThreshold() {
        if (this.isInWater() && this.horizontalCollision) return super.getFluidJumpThreshold();
        return 0.6D * this.getBbHeight();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide && this.isAlive() && this.tickCount % 100 == 0 && this.getHealth() < this.getMaxHealth()) this.heal(2.0F);
    }

    @Override
    public void positionRider(Entity passenger, MoveFunction moveFunction) {
        super.positionRider(passenger, moveFunction);
        passenger.setYBodyRot(this.yBodyRot);
        passenger.fallDistance = 0.0F;
    }

    @Override
    public void removeVehicle() {
        if (this.isVehicle()) this.getNavigation().stop();
        super.removeVehicle();
    }

    public boolean canPlayAmbientSound() { return true; }

    @Override
    public void playAmbientSound() {
        SoundEvent sound = this.getAmbientSound();
        if (sound != null && this.canPlayAmbientSound()) this.playSound(sound, this.getSoundVolume(), this.getVoicePitch());
    }
}
