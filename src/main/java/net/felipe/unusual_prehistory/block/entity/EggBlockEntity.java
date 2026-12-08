package net.felipe.unusual_prehistory.block.entity;

import net.felipe.unusual_prehistory.block.EggBlock;
import net.felipe.unusual_prehistory.registry.UP2BlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.UUID;

public class EggBlockEntity extends BlockEntity {

    private UUID owner;
    private int hatchTime;
    private int totalHatchTime;

    public EggBlockEntity(BlockPos pos, BlockState state) {
        super(UP2BlockEntityTypes.EGG_BLOCK_ENTITY.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, EggBlockEntity blockEntity) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        if (!(state.getBlock() instanceof EggBlock eggBlock)) {
            return;
        }

        if (!eggBlock.canHatch(level, pos)) {
            return;
        }

        int time = blockEntity.getHatchTime();
        if (time <= 0) {
            return;
        }

        time--;
        blockEntity.setHatchTime(time);

        int firstStage = (blockEntity.getTotalHatchTime() * 2) / 3;
        int secondStage = blockEntity.getTotalHatchTime() / 3;

        if ((time == firstStage || time == secondStage) && state.getValue(EggBlock.HATCH) < 2 && eggBlock.hasStages) {
            serverLevel.playSound(null, pos, SoundEvents.SNIFFER_EGG_CRACK, SoundSource.BLOCKS, 0.7F, (0.8F + level.getRandom().nextFloat() * 0.4F));
            serverLevel.setBlock(pos, state.setValue(EggBlock.HATCH, state.getValue(EggBlock.HATCH) + 1), 2);
        }

        if (time <= 0) {
            eggBlock.spawnEntity(serverLevel, pos, state, level.getRandom());
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        compoundTag.putInt("HatchTime", this.hatchTime);
        compoundTag.putInt("TotalHatchTime", this.totalHatchTime);
        if (this.owner != null) {
            compoundTag.putUUID("Owner", this.owner);
        }
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        this.hatchTime = compoundTag.getInt("HatchTime");
        this.totalHatchTime = compoundTag.getInt("TotalHatchTime");
        if (compoundTag.hasUUID("Owner")) {
            this.owner = compoundTag.getUUID("Owner");
        }
    }

    public int getHatchTime() {
        return this.hatchTime;
    }

    public void setHatchTime(int hatchTime) {
        this.hatchTime = hatchTime;
        this.setChanged();
    }

    public int getTotalHatchTime() {
        return this.totalHatchTime;
    }

    public void setTotalHatchTime(int totalHatchTime) {
        this.totalHatchTime = totalHatchTime;
        this.setChanged();
    }

    public UUID getOwner() {
        return this.owner;
    }

    public void setOwner(UUID owner) {
        this.owner = owner;
        this.setChanged();
    }
}
