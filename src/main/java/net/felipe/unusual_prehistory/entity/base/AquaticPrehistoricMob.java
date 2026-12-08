package net.felipe.unusual_prehistory.entity.base;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;

public abstract class AquaticPrehistoricMob extends PrehistoricMob {
    private static final EntityDataAccessor<Boolean> LEAPING = SynchedEntityData.defineId(AquaticPrehistoricMob.class, EntityDataSerializers.BOOLEAN);
    public boolean shallowWater;
    public final net.minecraft.world.entity.AnimationState swimAnimationState = new net.minecraft.world.entity.AnimationState();
    public final net.minecraft.world.entity.AnimationState swimIdleAnimationState = new net.minecraft.world.entity.AnimationState();
    public final net.minecraft.world.entity.AnimationState flopAnimationState = new net.minecraft.world.entity.AnimationState();

    protected AquaticPrehistoricMob(EntityType<? extends AquaticPrehistoricMob> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(LEAPING, false);
    }

    public void setLeaping(boolean value) { this.entityData.set(LEAPING, value); }
    public boolean isLeaping() { return this.entityData.get(LEAPING); }

    @Override protected PathNavigation createNavigation(Level level) { return new WaterBoundPathNavigation(this, level); }

    public void switchShallowNavigation(boolean shallow) {
        this.navigation.stop();
        this.navigation = shallow ? new AmphibiousPathNavigation(this, this.level()) : this.createNavigation(this.level());
        this.shallowWater = shallow;
    }

    public boolean isInShallowWater() { return this.isInWaterOrBubble() && this.getFluidHeight(FluidTags.WATER) < this.getBbHeight(); }
    public boolean shouldUseShallowNavigation() { return true; }
    public void fixShallowNavigation() {
        if (this.isInShallowWater() && !this.shallowWater) {
            this.switchShallowNavigation(true);
        } else if (!this.isInShallowWater() && this.shallowWater) {
            this.switchShallowNavigation(false);
        }
    }

    @Override public void travel(Vec3 input) {
        if (this.isEffectiveAi() && this.isInWaterOrBubble()) this.travelInWater(input);
        else super.travel(input);
    }

    public void travelInWater(Vec3 input) {
        this.moveRelative(this.getSpeed(), input);
        this.move(MoverType.SELF, this.getDeltaMovement());
        this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
        if (this.horizontalCollision && this.isEyeInFluid(FluidTags.WATER) && !this.getNavigation().isDone()) this.setDeltaMovement(this.getDeltaMovement().add(0.0D, 0.01D, 0.0D));
    }

    @Override public boolean isPushedByFluid() { return false; }

    public void setupAnimationStates() {
        boolean inWater = this.isInWaterOrBubble();
        boolean moving = this.getDeltaMovement().lengthSqr() > 0.001D;
        updateAnimationState(this.swimAnimationState, inWater && moving);
        updateAnimationState(this.swimIdleAnimationState, inWater && !moving);
        updateAnimationState(this.flopAnimationState, !inWater);
    }

    protected void updateAnimationState(net.minecraft.world.entity.AnimationState state, boolean active) {
        if (active) state.startIfStopped(this.tickCount); else state.stop();
    }

    @Override public void aiStep() {
        super.aiStep();
        this.setupAnimationStates();
        this.tickFlopping();
        if (this.shouldUseShallowNavigation()) this.fixShallowNavigation();
    }

    @Override public void baseTick() {
        int air = this.getAirSupply();
        super.baseTick();
        this.handleAirSupply(air);
    }

    public void handleAirSupply(int air) {
        if (this.isAlive() && !this.isInWaterOrBubble()) {
            this.setAirSupply(air - 1);
            if (this.getAirSupply() == -20) { this.setAirSupply(0); this.hurt(this.damageSources().drown(), 2.0F); }
        } else this.setAirSupply(300);
    }

    public float flopChance() { return 1.0F; }
    public boolean shouldFlop() { return true; }
    public SoundEvent getFlopSound() { return SoundEvents.COD_FLOP; }

    public void tickFlopping() {
        if (!this.isInWater() && this.onGround() && this.getRandom().nextFloat() < this.flopChance() && this.shouldFlop()) {
            this.setDeltaMovement(this.getDeltaMovement().add((this.getRandom().nextFloat() * 2.0F - 1.0F) * 0.2F, 0.5D, (this.getRandom().nextFloat() * 2.0F - 1.0F) * 0.2F));
            if (this.getRandom().nextFloat() < 0.25F) { this.setYRot(this.getRandom().nextFloat() * 360.0F); this.yRotO = this.getYRot(); this.yBodyRot = this.getYRot(); this.yHeadRot = this.getYRot(); }
            this.playSound(this.getFlopSound(), this.getSoundVolume(), 0.8F + this.getRandom().nextFloat() * 0.4F);
        }
    }
}
