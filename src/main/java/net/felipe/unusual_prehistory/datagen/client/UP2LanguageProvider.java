package net.felipe.unusual_prehistory.datagen.client;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.ForgeRegistries;

public class UP2LanguageProvider extends LanguageProvider {
    public UP2LanguageProvider(PackOutput output) { super(output, UnusualPrehistory2.MOD_ID, "en_us"); }
    @Override protected void addTranslations() {
        for (Block block : ForgeRegistries.BLOCKS.getValues()) if (ForgeRegistries.BLOCKS.getKey(block).getNamespace().equals(UnusualPrehistory2.MOD_ID)) add(block, humanize(ForgeRegistries.BLOCKS.getKey(block).getPath()));
        for (Item item : ForgeRegistries.ITEMS.getValues()) if (ForgeRegistries.ITEMS.getKey(item).getNamespace().equals(UnusualPrehistory2.MOD_ID)) add(item, humanize(ForgeRegistries.ITEMS.getKey(item).getPath()));
        add("subtitles.unusual_prehistory.egg_hatch", "Egg hatches");
        add("subtitles.unusual_prehistory.transmogrifier_processing", "Transmogrifier processing");
        add("subtitles.unusual_prehistory.ammonite_hurt", "Ammonite hurts");
        add("subtitles.unusual_prehistory.ammonite_death", "Ammonite dies");
        add("subtitles.unusual_prehistory.ammonite_idle", "Ammonite calls");
        add("subtitles.unusual_prehistory.ammonite_swim", "Ammonite swims");
        add("subtitles.unusual_prehistory.ammonite_flop", "Ammonite flops");
        add("subtitles.unusual_prehistory.leedsichthys_hurt", "Leedsichthys hurts");
        add("subtitles.unusual_prehistory.leedsichthys_death", "Leedsichthys dies");
        add("subtitles.unusual_prehistory.leedsichthys_idle", "Leedsichthys calls");
        add("subtitles.unusual_prehistory.leedsichthys_swim", "Leedsichthys swims");
        add("creative_tab.unusual_prehistory", "Unusual Prehistory 2");
        add("unusual_prehistory.jei.transmogrification", "Transmogrification");
        add("unusual_prehistory.jade.egg_block.hatch_time", "Hatch time: %s");
        add("config.jade.plugin_unusual_prehistory.transmogrifier", "Transmogrifier Contents");
        add("config.jade.plugin_unusual_prehistory.egg_block", "Egg Block Info");
        add("entity.unusual_prehistory.ammonite.variant_ammonite_crioceratites", "Crioceratites");
        add("entity.unusual_prehistory.ammonite.variant_ammonite_hoplites", "Hoplites");
        add("entity.unusual_prehistory.ammonite.variant_ammonite_nostoceras", "Nostoceras");
        add("entity.unusual_prehistory.ammonite.variant_ammonite_pinacoceras", "Pinacoceras");
        add("entity.unusual_prehistory.ammonite.variant_ammonite_tropites", "Tropites");
    }
    private static String humanize(String id) { String[] words = id.replace('_', ' ').split(" "); StringBuilder b = new StringBuilder(); for (String word : words) { if (!word.isEmpty()) { if (b.length() > 0) b.append(' '); b.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)); } } return b.toString(); }
}
