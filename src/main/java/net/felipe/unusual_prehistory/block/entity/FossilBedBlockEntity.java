package net.felipe.unusual_prehistory.block.entity;

import net.felipe.unusual_prehistory.registry.UP2BlockEntityTypes;
import net.felipe.unusual_prehistory.registry.UP2Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import javax.annotation.Nullable;
import java.util.List;

public class FossilBedBlockEntity extends BlockEntity {

    @Nullable
    private ResourceLocation lootTable;
    private long lootTableSeed;

    public FossilBedBlockEntity(BlockPos pos, BlockState state) {
        super(UP2BlockEntityTypes.FOSSIL_BED_BLOCK_ENTITY.get(), pos, state);
    }

    public void setLootTable(ResourceLocation lootTable, long seed) {
        this.lootTable = lootTable;
        this.lootTableSeed = seed;
        this.setChanged();
    }

    @Nullable
    public ResourceLocation getLootTable() {
        return lootTable;
    }

    public long getLootTableSeed() {
        return lootTableSeed;
    }

    public void unpackLootTable(ServerLevel level) {
        ResourceLocation tableId = this.lootTable;

        if (tableId == null) {
            if (this.getBlockState().is(UP2Blocks.COMMON_FOSSIL_BED.get())) {
                tableId = new ResourceLocation(
                        "unusual_prehistory",
                        "archaeology/fossil/stone_fossil/common"
                );
            } else if (this.getBlockState().is(UP2Blocks.UNCOMMON_FOSSIL_BED.get())) {
                tableId = new ResourceLocation(
                        "unusual_prehistory",
                        "archaeology/fossil/stone_fossil/uncommon"
                );
            } else if (this.getBlockState().is(UP2Blocks.RARE_FOSSIL_BED.get())) {
                tableId = new ResourceLocation(
                        "unusual_prehistory",
                        "archaeology/fossil/stone_fossil/rare"
                );
            } else if (this.getBlockState().is(UP2Blocks.UNUSUAL_FOSSIL_BED.get())) {
                tableId = new ResourceLocation(
                        "unusual_prehistory",
                        "archaeology/fossil/stone_fossil/unusual"
                );
            }
        }

        if (tableId == null) {
            return;
        }

        LootTable table = level.getServer()
                .getLootData()
                .getLootTable(tableId);

        if (table == LootTable.EMPTY) {
            return;
        }

        LootParams params = new LootParams.Builder(level)
                .withParameter(
                        LootContextParams.ORIGIN,
                        this.worldPosition.getCenter()
                )
                .create(LootContextParamSets.CHEST);

        long seed = this.lootTableSeed != 0L
                ? this.lootTableSeed
                : level.random.nextLong();

        List<ItemStack> items = table.getRandomItems(params, seed);

        for (ItemStack stack : items) {
            Block.popResource(level, this.worldPosition, stack);
        }

        this.lootTable = null;
        this.lootTableSeed = 0L;
        this.setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (this.lootTable != null) {
            compoundTag.putString("LootTable", this.lootTable.toString());
            if (this.lootTableSeed != 0L) {
                compoundTag.putLong("LootTableSeed", this.lootTableSeed);
            }
        }
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        if (compoundTag.contains("LootTable")) {
            this.lootTable = new ResourceLocation(compoundTag.getString("LootTable"));
            this.lootTableSeed = compoundTag.getLong("LootTableSeed");
        }
    }
}
