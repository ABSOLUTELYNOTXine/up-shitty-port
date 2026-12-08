package net.felipe.unusual_prehistory.entity.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.stream.Stream;

public abstract class SchoolingPrehistoricMob extends AquaticPrehistoricMob {
    @Nullable private SchoolingPrehistoricMob leader;
    protected int schoolSize = 1;
    protected SchoolingPrehistoricMob(EntityType<? extends SchoolingPrehistoricMob> type, Level level) { super(type, level); }
    public int getMaxSchoolSize() { return super.getMaxSpawnClusterSize(); }
    public boolean isFollower() { return this.leader != null && this.leader.isAlive(); }
    public void startFollowing(SchoolingPrehistoricMob mob) { this.leader = mob; mob.addFollower(); }
    public void stopFollowing() { if (this.leader != null) { this.leader.removeFollower(); this.leader = null; } }
    public void addFollower() { this.schoolSize++; }
    public void removeFollower() { this.schoolSize = Math.max(1, this.schoolSize - 1); }
    public boolean canBeFollowed() { return this.hasFollowers() && this.schoolSize < this.getMaxSchoolSize(); }
    public boolean hasFollowers() { return this.schoolSize > 1; }
    public boolean inRangeOfLeader() { return this.leader != null && this.distanceToSqr(this.leader) <= 121.0D; }
    public boolean canAddFollowers(SchoolingPrehistoricMob mob) { return true; }
    public void addFollowers(Stream<? extends SchoolingPrehistoricMob> entities) { entities.limit(this.getMaxSchoolSize() - this.schoolSize).filter(m -> m != this).forEach(m -> { if (this.canAddFollowers(m)) m.startFollowing(this); }); }
    public void pathToLeader() { if (this.isFollower() && this.leader != null) this.getNavigation().moveTo(this.leader, 1.0D); }
    @Override public void tick() {
        super.tick();
        if (this.hasFollowers() && this.level().getRandom().nextInt(200) == 1) {
            List<? extends SchoolingPrehistoricMob> nearby = this.level().getEntitiesOfClass(this.getClass(), this.getBoundingBox().inflate(8.0D));
            if (nearby.size() <= 1) this.schoolSize = 1;
        }
    }
    @Override protected void playSwimSound(float volume) {
        float multiplier = this.leader == null ? 1.0F : Math.max(1.0F - (this.leader.schoolSize - 1) * 0.1F, 0.4F);
        this.playSound(this.getSwimSound(), volume * multiplier, 0.8F + this.getRandom().nextFloat() * 0.4F);
    }
    @Override public int getMaxSpawnClusterSize() { return this.getMaxSchoolSize(); }
}
