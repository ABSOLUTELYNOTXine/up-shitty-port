package net.felipe.unusual_prehistory.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.animal.Bucketable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class UP2MobBucketItem extends MobBucketItem {

    public final IntFunction<String> variantNameGetter;
    public final Supplier<? extends EntityType<? extends Mob>> entityType;

    public UP2MobBucketItem(
            Supplier<? extends EntityType<? extends Mob>> entityType,
            Supplier<? extends Fluid> fluid,
            Supplier<? extends SoundEvent> sound,
            Properties properties) {
        this(entityType, fluid, sound, properties, null);
    }

    public UP2MobBucketItem(
            Supplier<? extends EntityType<? extends Mob>> entityType,
            Supplier<? extends Fluid> fluid,
            Supplier<? extends SoundEvent> sound,
            Properties properties,
            @Nullable IntFunction<String> variantNameGetter) {

        super(entityType, fluid, sound, properties.stacksTo(1));

        this.variantNameGetter = variantNameGetter;
        this.entityType = entityType;
    }

    private void spawn(ServerLevel level, ItemStack stack, BlockPos pos) {
        Entity entity = this.entityType.get().spawn(
                level, stack, null, pos, MobSpawnType.BUCKET, true, false);

        if (entity instanceof Bucketable bucketable) {
            net.minecraft.nbt.CompoundTag data =
                    stack.getTagElement("BucketEntityTag");

            if (data != null) {
                bucketable.loadFromBucketTag(data);
            }

            bucketable.setFromBucket(true);
        }
    }

    @Override
    public void checkExtraContent(
            @Nullable Player player,
            Level level,
            ItemStack stack,
            BlockPos pos) {

        if (level instanceof ServerLevel serverLevel) {
            this.spawn(serverLevel, stack, pos);
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            Level level,
            List<Component> components,
            TooltipFlag flag) {

        super.appendHoverText(stack, level, components, flag);

        if (this.variantNameGetter == null) {
            return;
        }

        net.minecraft.nbt.CompoundTag bucketData =
                stack.getTagElement("BucketEntityTag");

        if (bucketData == null || !bucketData.contains("Variant")) {
            return;
        }

        int variantId = bucketData.getInt("Variant");
        String variantName = this.variantNameGetter.apply(variantId);

        ResourceLocation key = EntityType.getKey(this.entityType.get());

        String translationKey = "entity."
                + key.getNamespace()
                + "."
                + key.getPath()
                + ".variant_"
                + variantName;

        components.add(
                Component.translatable(translationKey)
                        .withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY)
        );
    }
}
