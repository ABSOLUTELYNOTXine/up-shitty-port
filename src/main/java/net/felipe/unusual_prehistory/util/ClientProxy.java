package net.felipe.unusual_prehistory.util;

import net.felipe.unusual_prehistory.block.entity.TransmogrifierBlockEntity;
import net.felipe.unusual_prehistory.client.sound.TransmogrifierProcessingSound;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;

public class ClientProxy extends CommonProxy {
    private static final Map<BlockEntity, AbstractTickableSoundInstance> BLOCK_ENTITY_SOUND_INSTANCE_MAP = new HashMap<>();

    @Override
    public void playWorldSound(@Nullable Object emitter, byte type) {
        if (type != 0 || !(emitter instanceof TransmogrifierBlockEntity blockEntity)
                || blockEntity.getLevel() == null || !blockEntity.getLevel().isClientSide) return;

        AbstractTickableSoundInstance current = BLOCK_ENTITY_SOUND_INSTANCE_MAP.get(blockEntity);
        if (current instanceof TransmogrifierProcessingSound sound && !sound.isStopped()) return;

        TransmogrifierProcessingSound sound = new TransmogrifierProcessingSound(blockEntity);
        BLOCK_ENTITY_SOUND_INSTANCE_MAP.put(blockEntity, sound);
        if (sound.canPlaySound()) Minecraft.getInstance().getSoundManager().queueTickingSound(sound);
    }

    @Override public void clearSoundCacheFor(Entity entity) { }
    @Override public void clearSoundCacheFor(BlockEntity entity) { BLOCK_ENTITY_SOUND_INSTANCE_MAP.remove(entity); }
}
