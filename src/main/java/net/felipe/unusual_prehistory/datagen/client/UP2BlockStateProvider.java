package net.felipe.unusual_prehistory.datagen.client;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.registry.UP2Blocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class UP2BlockStateProvider extends BlockStateProvider {

    public UP2BlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, UnusualPrehistory2.MOD_ID, helper);
    }

    private void simple(RegistryObject<? extends Block> block) {
        String name = block.getId().getPath();
        this.simpleBlock(block.get(), this.models().cubeAll(name, this.modLoc("block/" + name)));
    }

    @Override
    protected void registerStatesAndModels() {

        this.axisBlock(
                (RotatedPillarBlock) UP2Blocks.FOSSILIZED_BONE_BLOCK.get(),
                this.modLoc("block/fossilized_bone_block"),
                this.modLoc("block/fossilized_bone_block_top")
        );

        this.axisBlock(
                (RotatedPillarBlock) UP2Blocks.FOSSILIZED_BONE_VERTEBRA.get(),
                this.modLoc("block/fossilized_bone_vertebra"),
                this.modLoc("block/fossilized_bone_block_top")
        );

        this.axisBlock(
                (RotatedPillarBlock) UP2Blocks.FOSSILIZED_BONE_BARK.get(),
                this.modLoc("block/fossilized_bone_block"),
                this.modLoc("block/fossilized_bone_block")
        );

        this.simple(UP2Blocks.BIOSTEEL_BLOCK);
        this.simple(UP2Blocks.BIOSTEEL_LATTICE);
        this.simple(UP2Blocks.BIOSTEEL_TILES);

        this.stairsBlock(
                (StairBlock) UP2Blocks.BIOSTEEL_TILE_STAIRS.get(),
                this.modLoc("block/biosteel_tiles")
        );

        this.slabBlock(
                (SlabBlock) UP2Blocks.BIOSTEEL_TILE_SLAB.get(),
                this.modLoc("block/biosteel_tiles"),
                this.modLoc("block/biosteel_tiles")
        );

        this.simple(UP2Blocks.COMMON_FOSSIL_BED);
        this.simple(UP2Blocks.UNCOMMON_FOSSIL_BED);
        this.simple(UP2Blocks.RARE_FOSSIL_BED);
        this.simple(UP2Blocks.UNUSUAL_FOSSIL_BED);
    }
}
