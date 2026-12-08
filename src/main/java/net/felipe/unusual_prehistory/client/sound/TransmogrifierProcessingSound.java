package net.felipe.unusual_prehistory.client.sound;

import net.felipe.unusual_prehistory.block.TransmogrifierBlock;
import net.felipe.unusual_prehistory.block.entity.TransmogrifierBlockEntity;
import net.felipe.unusual_prehistory.registry.UP2SoundEvents;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class TransmogrifierProcessingSound extends AbstractTickableSoundInstance {
    private final TransmogrifierBlockEntity blockEntity;
    private int fadeTimer;
    public TransmogrifierProcessingSound(TransmogrifierBlockEntity blockEntity) {
        super(UP2SoundEvents.TRANSMOGRIFIER_PROCESSING.get(), SoundSource.BLOCKS, RandomSource.create());
        this.blockEntity = blockEntity;
        this.looping = true;
        this.delay = 0;
        this.volume = 0.1F;
        this.attenuation = Attenuation.LINEAR;
        this.x = blockEntity.getBlockPos().getX() + 0.5D;
        this.y = blockEntity.getBlockPos().getY() + 0.5D;
        this.z = blockEntity.getBlockPos().getZ() + 0.5D;
    }
    public boolean canPlaySound() { return !this.blockEntity.isRemoved(); }
    public boolean isSameBlockEntity(TransmogrifierBlockEntity other) { return this.blockEntity == other; }
    @Override public void tick() {
        if (this.blockEntity.isRemoved()) { this.stop(); return; }
        if (this.blockEntity.getBlockState().getValue(TransmogrifierBlock.LIT)) {
            this.x = this.blockEntity.getBlockPos().getX() + 0.5D;
            this.y = this.blockEntity.getBlockPos().getY() + 0.5D;
            this.z = this.blockEntity.getBlockPos().getZ() + 0.5D;
            this.fadeTimer = Math.max(0, this.fadeTimer - 1);
        } else this.fadeTimer++;
        this.volume = Mth.clamp(1.0F - this.fadeTimer / 40.0F, 0.0F, 1.0F);
        if (this.fadeTimer > 40) this.stop();
    }
}
