package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.entity.stone_fossil.Ammonite;
import net.felipe.unusual_prehistory.entity.stone_fossil.Leedsichthys;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class UP2Entities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, UnusualPrehistory2.MOD_ID);

    public static final List<Supplier<? extends EntityType<?>>> ENTITY_TRANSLATIONS = new ArrayList<>();

    public static final RegistryObject<EntityType<Ammonite>> AMMONITE =
            registerEntity("ammonite", Ammonite::new, MobCategory.WATER_AMBIENT,
                    builder -> builder.sized(0.9F, 0.9F)
                            .clientTrackingRange(10));

    public static final RegistryObject<EntityType<Leedsichthys>> LEEDSICHTHYS =
            registerEntity("leedsichthys", Leedsichthys::new, MobCategory.WATER_CREATURE,
                    builder -> builder.sized(4.5F, 4.25F)
                            .clientTrackingRange(10));

    public static <E extends Entity> RegistryObject<EntityType<E>> registerEntity(
            String name,
            EntityType.EntityFactory<E> factory,
            MobCategory entityClassification,
            Consumer<EntityType.Builder<E>> builderConsumer) {

        RegistryObject<EntityType<E>> entity =
                registerEntityNoLang(name, factory, entityClassification, builderConsumer);

        ENTITY_TRANSLATIONS.add(entity);
        return entity;
    }

    public static <E extends Entity> RegistryObject<EntityType<E>> registerEntityNoLang(
            String name,
            EntityType.EntityFactory<E> factory,
            MobCategory entityClassification,
            Consumer<EntityType.Builder<E>> builderConsumer) {

        return ENTITY_TYPES.register(name, () -> {
            EntityType.Builder<E> builder = EntityType.Builder.of(factory, entityClassification);
            builderConsumer.accept(builder);
            return builder.build(UnusualPrehistory2.MOD_ID + ":" + name);
        });
    }
}
