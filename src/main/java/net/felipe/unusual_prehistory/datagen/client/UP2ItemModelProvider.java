package net.felipe.unusual_prehistory.datagen.client;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.registry.UP2Items;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.BlockItem;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class UP2ItemModelProvider extends ItemModelProvider {

    public UP2ItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, UnusualPrehistory2.MOD_ID, helper);
    }

    @Override
    protected void registerModels() {

        for (var entry : UP2Items.ITEMS.getEntries()) {

            Item item = entry.get();
            String name = ForgeRegistries.ITEMS.getKey(item).getPath();

            if (item instanceof SpawnEggItem) {
                withExistingParent(name, mcLoc("item/template_spawn_egg"));
            }
            else if (!(item instanceof BlockItem)) {
                generated(item);
            }
        }
    }

    private void generated(Item item) {
        String name = ForgeRegistries.ITEMS.getKey(item).getPath();

        withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", modLoc("item/" + name));
    }
}
