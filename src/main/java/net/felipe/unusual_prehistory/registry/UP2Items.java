package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.entity.stone_fossil.Ammonite;
import net.felipe.unusual_prehistory.item.UP2MobBucketItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class UP2Items {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, UnusualPrehistory2.MOD_ID);

    public static final List<Supplier<? extends Item>> ITEM_TRANSLATIONS = new ArrayList<>();

    public static final RegistryObject<Item> ORGANIC_OOZE =
            registerItem("organic_ooze", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AMMONITE_SPAWN_EGG =
            registerSpawnEggItem("ammonite", UP2Entities.AMMONITE, 0x5d4630, 0xdd6186);

    public static final RegistryObject<Item> LEEDSICHTHYS_SPAWN_EGG =
            registerSpawnEggItem("leedsichthys", UP2Entities.LEEDSICHTHYS, 0x15161d, 0xe8e8e8);

    public static final RegistryObject<Item> SPIRAL_FOSSIL =
            registerItem("spiral_fossil", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GARGANTUAN_FOSSIL =
            registerItem("gargantuan_fossil", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SCYTHE_FOSSIL =
            registerItem("scythe_fossil", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AMMONITE_BUCKET =
            registerItemNoLang("ammonite_bucket",
                    () -> new UP2MobBucketItem(
                            () -> UP2Entities.AMMONITE.get(),
                            () -> Fluids.WATER,
                            () -> SoundEvents.BUCKET_EMPTY_FISH,
                            new Item.Properties(),
                            nameOf(Ammonite.AmmoniteVariant::byId)));

    private static <I extends Item> RegistryObject<I> registerItem(
            String name, Supplier<? extends I> supplier) {
        RegistryObject<I> item = ITEMS.register(name, supplier);
        ITEM_TRANSLATIONS.add(item);
        return item;
    }

    private static <I extends Item> RegistryObject<I> registerItemNoLang(
            String name, Supplier<? extends I> supplier) {
        return ITEMS.register(name, supplier);
    }

    private static RegistryObject<Item> registerSpawnEggItem(
            String name,
            Supplier<? extends EntityType<? extends Mob>> type,
            int baseColor,
            int spotColor) {

        return registerItem(name + "_spawn_egg",
                () -> new ForgeSpawnEggItem(
                        type,
                        baseColor,
                        spotColor,
                        new Item.Properties()
                ));
    }

    public static IntFunction<String> nameOf(IntFunction<? extends Enum<?>> enumGetter) {
        return id -> enumGetter.apply(id).name().toLowerCase(Locale.ROOT);
    }
}
