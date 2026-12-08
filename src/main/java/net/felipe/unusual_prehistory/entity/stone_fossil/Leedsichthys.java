package net.felipe.unusual_prehistory.entity.stone_fossil;

import net.felipe.unusual_prehistory.entity.base.AquaticPrehistoricMob;
import net.felipe.unusual_prehistory.entity.utils.UP2SwimmingMoveControl;
import net.felipe.unusual_prehistory.registry.UP2Entities;
import net.felipe.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import javax.annotation.Nullable;

public class Leedsichthys extends AquaticPrehistoricMob {
    private float previousSwimPitch;
    private float swimPitch;

    public Leedsichthys(EntityType<? extends Leedsichthys> type, Level level) {
        super(type, level);
        this.switchShallowNavigation(false);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 16.0F);
        this.moveControl = new UP2SwimmingMoveControl(this, 45.0F, 0.02F);
        this.lookControl = new SmoothSwimmingLookControl(this, 5);
    }

    public static AttributeSupplier.Builder registerAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 500.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.63D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new RandomSwimmingGoal(this, 1.0D, 50));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!this.isBaby()) {
            if (this.isTame()) {
                if (player.isShiftKeyDown() && this.getOwner() == player) {
                    this.setCommand(this.getCommand() == COMMAND_SIT ? COMMAND_WANDER : COMMAND_SIT);
                    this.setOrderedToSit(this.getCommand() == COMMAND_SIT);
                    player.displayClientMessage(Component.translatable("entity.unusual_prehistory.leedsichthys.command_" + this.getCommand()), true);
                    return InteractionResult.SUCCESS;
                }
                if (!player.isShiftKeyDown() && this.isInWaterOrBubble() && this.getPassengers().size() < 4) {
                    if (!this.level().isClientSide) player.startRiding(this);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            } else if (!this.level().isClientSide && stack.is(ItemTags.FISHES)) {
                this.tryToTame(player, stack, 512, stack.getCount());
                return InteractionResult.SUCCESS;
            }
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean canBeCollidedWith() { return this.isAlive() && this.isTame() && this.getCommand() == COMMAND_SIT; }

    @Nullable
    @Override
    public LivingEntity getControllingPassenger() {
        Entity passenger = this.getFirstPassenger();
        return passenger instanceof Player player ? player : null;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) { return this.getPassengers().size() < 4; }

    @Override
    protected Vec3 getRiddenInput(Player player, Vec3 travelVector) {
        float turn = player.xxa;
        if (turn != 0.0F) this.setYRot(this.getYRot() - Math.signum(turn) * 4.0F);
        float forward = player.zza;
        if (forward < 0.0F) forward *= 0.2F;
        return new Vec3(0.0D, Mth.clamp(-player.getXRot() / 90.0F, -0.35F, 0.35F), forward);
    }

    @Override
    protected float getRiddenSpeed(Player player) { return (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.05F; }

    @Override
    public void travel(Vec3 input) {
        Player rider = this.getControllingPassenger() instanceof Player player ? player : null;
        if (rider != null && this.isInWaterOrBubble()) {
            Vec3 ridden = this.getRiddenInput(rider, input);
            this.moveRelative(this.getRiddenSpeed(rider), ridden);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            this.calculateEntityAnimation(false);
        } else if (this.getCommand() == COMMAND_SIT && this.isTame()) {
            this.getNavigation().stop();
            this.setDeltaMovement(Vec3.ZERO);
        } else {
            super.travel(input);
        }
    }

    @Override
    public void positionRider(Entity passenger, MoveFunction moveFunction) {
        super.positionRider(passenger, moveFunction);
        passenger.setYBodyRot(this.getYRot());
        passenger.fallDistance = 0.0F;
    }

    @Override
    public void tick() {
        super.tick();
        this.previousSwimPitch = this.swimPitch;
        if (this.isInWater()) {
            double dx = this.getX() - this.xo;
            double dy = this.getY() - this.yo;
            double dz = this.getZ() - this.zo;
            double horizontal = Math.sqrt(dx * dx + dz * dz);
            float target = (float)(-Mth.atan2(dy, Math.max(horizontal, 1.0E-5D)) * Mth.RAD_TO_DEG);
            this.swimPitch += (Mth.clamp(target, -35.0F, 35.0F) - this.swimPitch) * 0.08F;
        } else {
            this.swimPitch *= 0.9F;
        }
    }

    public float getSwimPitch(float partialTick) { return Mth.lerp(partialTick, this.previousSwimPitch, this.swimPitch); }
    public float getRoll(float partialTick) { return 0.0F; }
    public float getRenderYaw(float partialTick) { return Mth.rotLerp(partialTick, this.yBodyRotO, this.yBodyRot); }
    public float getSegmentYawOffset(int index, float partialTick) { return 0.0F; }
    public float getSegmentPitchOffset(int index, float partialTick) { return 0.0F; }

    @Override public boolean shouldFlop() { return this.isBaby(); }
    @Override public boolean shouldUseShallowNavigation() { return true; }
    @Override public void setupAnimationStates() {
        boolean water = this.isInWaterOrBubble();
        boolean moving = this.getDeltaMovement().lengthSqr() > 0.001D;
        this.updateAnimationState(this.swimAnimationState, water && moving);
        this.updateAnimationState(this.swimIdleAnimationState, water && !moving);
        this.updateAnimationState(this.flopAnimationState, !water);
    }
    @Override public void calculateEntityAnimation(boolean flying) {
        float length = (float)Mth.length(this.getX() - this.xo, this.getY() - this.yo, this.getZ() - this.zo);
        this.walkAnimation.update(Math.min(length * (this.isBaby() ? 5.0F : 10.0F), 1.0F), 0.4F);
    }
    @Override public boolean isFood(ItemStack stack) { return stack.is(ItemTags.FISHES); }
    @Nullable @Override public Leedsichthys getBreedOffspring(ServerLevel level, AgeableMob otherParent) { return UP2Entities.LEEDSICHTHYS.get().create(level); }
    @Override public net.minecraft.world.phys.AABB getBoundingBoxForCulling() { return this.getBoundingBox().inflate(5.0D); }
    @Override public float getSoundVolume() { return this.isBaby() ? 1.0F : 3.0F; }
    @Override public int getAmbientSoundInterval() { return 180; }
    @Override public boolean canPlayAmbientSound() { return this.getCommand() != COMMAND_SIT; }
    @Override protected SoundEvent getAmbientSound() { return UP2SoundEvents.LEEDSICHTHYS_IDLE.get(); }
    @Override protected SoundEvent getDeathSound() { return UP2SoundEvents.LEEDSICHTHYS_DEATH.get(); }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return UP2SoundEvents.LEEDSICHTHYS_HURT.get(); }
    @Override protected SoundEvent getSwimSound() { return this.isBaby() ? super.getSwimSound() : UP2SoundEvents.LEEDSICHTHYS_SWIM.get(); }
    @Override protected void playSwimSound(float volume) { if (this.isBaby()) super.playSwimSound(volume); else if (this.getRandom().nextFloat() < 0.2F) super.playSwimSound(0.4F); }
    @Override protected void playStepSound(BlockPos pos, BlockState state) { }
}
