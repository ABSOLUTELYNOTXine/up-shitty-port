package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.block.*;
import net.felipe.unusual_prehistory.item.FossilBedBlockItem;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class UP2Blocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, UnusualPrehistory2.MOD_ID);

    public static final List<Supplier<? extends Block>> BLOCK_TRANSLATIONS = new ArrayList<>();
    public static final List<Supplier<? extends Block>> EGG_BLOCKS = new ArrayList<>();

    public static final BlockBehaviour.Properties WATER_EGG_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instabreak()
                    .noOcclusion()
                    .noCollission()
                    .sound(SoundType.FROGSPAWN);

    public static final RegistryObject<Block> FOSSILIZED_BONE_BLOCK = registerBlock("fossilized_bone_block",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.XYLOPHONE).requiresCorrectToolForDrops()
                    .strength(2.0F).sound(SoundType.DRIPSTONE_BLOCK)));

    public static final RegistryObject<Block> FOSSILIZED_BONE_BARK = registerBlock("fossilized_bone_bark",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> FOSSILIZED_BONE_VERTEBRA = registerBlock("fossilized_bone_vertebra",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> FOSSILIZED_SKULL = registerBlock("fossilized_skull",
            () -> new FossilizedSkullBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> FOSSILIZED_SKULL_LAMP = registerBlock("fossilized_skull_lamp",
            () -> new FossilizedSkullBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get()).lightLevel(state -> 15)));
    public static final RegistryObject<Block> FOSSILIZED_SKULL_SOUL_LAMP = registerBlock("fossilized_skull_soul_lamp",
            () -> new FossilizedSkullBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get()).lightLevel(state -> 10)));
    public static final RegistryObject<Block> FOSSILIZED_BONE_ROD = registerBlock("fossilized_bone_rod",
            () -> new FossilizedBoneRodBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> FOSSILIZED_BONE_SPIKE = registerBlock("fossilized_bone_spike",
            () -> new FossilizedBoneSpikeBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get()).noOcclusion()));
    public static final RegistryObject<Block> FOSSILIZED_BONE_ROW = registerBlock("fossilized_bone_row",
            () -> new FossilizedBoneRowBlock(BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get()).noOcclusion()));

    public static final RegistryObject<Block> GRAVEL_MATRIX = registerBlock("gravel_matrix",
            () -> new MatrixBlock(Blocks.GRAVEL, SoundEvents.BRUSH_GRAVEL, SoundEvents.BRUSH_GRAVEL_COMPLETED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(0.6F)
                            .sound(SoundType.SUSPICIOUS_GRAVEL).pushReaction(PushReaction.DESTROY).instrument(NoteBlockInstrument.SNARE)));
    public static final RegistryObject<Block> SAND_MATRIX = registerBlock("sand_matrix",
            () -> new MatrixBlock(Blocks.SAND, SoundEvents.BRUSH_SAND, SoundEvents.BRUSH_SAND_COMPLETED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.SAND).strength(0.5F)
                            .sound(SoundType.SUSPICIOUS_SAND).pushReaction(PushReaction.DESTROY).instrument(NoteBlockInstrument.SNARE)));
    public static final RegistryObject<Block> RED_SAND_MATRIX = registerBlock("red_sand_matrix",
            () -> new MatrixBlock(Blocks.RED_SAND, SoundEvents.BRUSH_SAND, SoundEvents.BRUSH_SAND_COMPLETED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(0.5F)
                            .sound(SoundType.SUSPICIOUS_SAND).pushReaction(PushReaction.DESTROY).instrument(NoteBlockInstrument.SNARE)));
    public static final RegistryObject<Block> DIRT_MATRIX = registerBlock("dirt_matrix",
            () -> new MatrixBlock(Blocks.DIRT, SoundEvents.BRUSH_GRAVEL, SoundEvents.BRUSH_GRAVEL_COMPLETED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.5F).sound(SoundType.SUSPICIOUS_GRAVEL)));
    public static final RegistryObject<Block> MUD_MATRIX = registerBlock("mud_matrix",
            () -> new MatrixBlock(Blocks.MUD, SoundEvents.BRUSH_GENERIC, SoundEvents.MUD_BREAK,
                    BlockBehaviour.Properties.copy(Blocks.MUD).pushReaction(PushReaction.DESTROY)));
    public static final RegistryObject<Block> SNOW_MATRIX = registerBlock("snow_matrix",
            () -> new MatrixBlock(Blocks.SNOW_BLOCK, SoundEvents.BRUSH_GENERIC, SoundEvents.SNOW_BREAK,
                    BlockBehaviour.Properties.copy(Blocks.SNOW_BLOCK).pushReaction(PushReaction.DESTROY)));

    public static final RegistryObject<Block> COMMON_FOSSIL_BED = registerFossilBedBlock("common_fossil_bed",
            FossilBedBlockItem.FossilBedRarity.COMMON,
            () -> new FossilBedBlock(UniformInt.of(0, 1), BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> UNCOMMON_FOSSIL_BED = registerFossilBedBlock("uncommon_fossil_bed",
            FossilBedBlockItem.FossilBedRarity.UNCOMMON,
            () -> new FossilBedBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> RARE_FOSSIL_BED = registerFossilBedBlock("rare_fossil_bed",
            FossilBedBlockItem.FossilBedRarity.RARE,
            () -> new FossilBedBlock(UniformInt.of(2, 5), BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));
    public static final RegistryObject<Block> UNUSUAL_FOSSIL_BED = registerFossilBedBlock("unusual_fossil_bed",
            FossilBedBlockItem.FossilBedRarity.UNUSUAL,
            () -> new FossilBedBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.copy(FOSSILIZED_BONE_BLOCK.get())));

    public static final RegistryObject<Block> BIOSTEEL_BLOCK = registerBlock("biosteel_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F).sound(SoundType.COPPER)));
    public static final RegistryObject<Block> BIOSTEEL_LATTICE = registerBlock("biosteel_lattice",
            () -> new Block(BlockBehaviour.Properties.copy(BIOSTEEL_BLOCK.get())));
    public static final RegistryObject<Block> BIOSTEEL_TILES = registerBlock("biosteel_tiles",
            () -> new Block(BlockBehaviour.Properties.copy(BIOSTEEL_BLOCK.get())));
    public static final RegistryObject<Block> BIOSTEEL_TILE_STAIRS = registerBlock("biosteel_tile_stairs",
            () -> new StairBlock(BIOSTEEL_BLOCK.get().defaultBlockState(), BlockBehaviour.Properties.copy(BIOSTEEL_BLOCK.get())));
    public static final RegistryObject<Block> BIOSTEEL_TILE_SLAB = registerBlock("biosteel_tile_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.copy(BIOSTEEL_BLOCK.get())));

    public static final RegistryObject<Block> TRANSMOGRIFIER = registerBlock("transmogrifier",
            () -> new TransmogrifierBlock(BlockBehaviour.Properties.copy(BIOSTEEL_BLOCK.get())
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 10 : 0)));

    public static final RegistryObject<Block> AMMONITE_EGGS = registerEggBlock("ammonite_eggs",
            () -> new UnderwaterEggBlock(WATER_EGG_PROPERTIES, UP2Entities.AMMONITE::get, 4));
    public static final RegistryObject<Block> LEEDSICHTHYS_ROE = registerEggBlock("leedsichthys_roe",
            () -> new UnderwaterEggBlock(WATER_EGG_PROPERTIES, UP2Entities.LEEDSICHTHYS::get, 1));

    private static <B extends Block> RegistryObject<B> registerBlock(String name, Supplier<? extends B> supplier) {
        RegistryObject<B> block = BLOCKS.register(name, supplier);
        UP2Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        BLOCK_TRANSLATIONS.add(block);
        return block;
    }

    private static <B extends Block> RegistryObject<B> registerBlockNoLang(String name, Supplier<? extends B> supplier) {
        RegistryObject<B> block = BLOCKS.register(name, supplier);
        UP2Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    private static <B extends Block> RegistryObject<B> registerEggBlock(String name, Supplier<B> supplier) {
        RegistryObject<B> block = BLOCKS.register(name, supplier);
        UP2Items.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        BLOCK_TRANSLATIONS.add(block);
        EGG_BLOCKS.add(block);
        return block;
    }

    private static <B extends Block> RegistryObject<B> registerFossilBedBlock(
            String name,
            FossilBedBlockItem.FossilBedRarity rarity,
            Supplier<? extends B> supplier
    ) {
        RegistryObject<B> block = BLOCKS.register(name, supplier);
        UP2Items.ITEMS.register(name, () -> new FossilBedBlockItem(block.get(), new Item.Properties(), rarity));
        return block;
    }
}
