package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.inventory.TransmogrifierMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class UP2Menus {

    public static final DeferredRegister<MenuType<?>> MENU = DeferredRegister.create(Registries.MENU, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<MenuType<TransmogrifierMenu>> TRANSMOGRIFIER = MENU.register("transmogrifier", () -> new MenuType<>(TransmogrifierMenu::new, FeatureFlags.DEFAULT_FLAGS));

}
