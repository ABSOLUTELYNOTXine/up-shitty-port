package net.felipe.unusual_prehistory.block;

import net.felipe.unusual_prehistory.block.entity.MatrixBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.util.RandomSource;
import javax.annotation.Nullable;

public class MatrixBlock extends BaseEntityBlock {
    public static final net.minecraft.world.level.block.state.properties.IntegerProperty DUSTED = BlockStateProperties.DUSTED;
    private final Block sourceBlock;
    private final SoundEvent brushSound;
    private final SoundEvent completedSound;

    public MatrixBlock(Block sourceBlock, SoundEvent brushSound, SoundEvent completedSound, Properties properties) {
        super(properties);
        this.sourceBlock = sourceBlock;
        this.brushSound = brushSound;
        this.completedSound = completedSound;
        this.registerDefaultState(this.stateDefinition.any().setValue(DUSTED, 0));
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(DUSTED); }

    @Override public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(Items.BRUSH)) return InteractionResult.PASS;
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof MatrixBlockEntity matrix) {
            boolean completed = matrix.brush(level.getGameTime());
            level.playSound(null, pos, completed ? this.completedSound : this.brushSound, SoundSource.BLOCKS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);
            if (!completed) {
                int dusted = matrix.getCompletionStatePublic();
                if (dusted != state.getValue(DUSTED)) level.setBlock(pos, state.setValue(DUSTED, dusted), 3);
            }
            held.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockEntity(pos) instanceof MatrixBlockEntity matrix) matrix.checkReset();
        if (FallingBlock.isFree(level.getBlockState(pos.below())) && pos.getY() >= level.getMinBuildHeight()) {
            FallingBlockEntity falling = FallingBlockEntity.fall(level, pos, state);
            falling.disableDrop();
        }
    }

    @Nullable @Override public MatrixBlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new MatrixBlockEntity(pos, state); }
    public Block getSourceBlock() { return this.sourceBlock; }
}
