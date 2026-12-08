package net.potionstudios.netherdescent.world.level.block.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class BonemealAbleHangingBushBlock extends HangingNDBushBlock implements BonemealableBlock {
	private final Supplier<HangingDoublePlantBlock> block;
	public BonemealAbleHangingBushBlock(Properties properties, Supplier<HangingDoublePlantBlock> block, VoxelShape shape, VoxelShape hangingShape) {
		super(properties, shape, hangingShape);
		this.block = block;
	}

	@Override
	public boolean isValidBonemealTarget(@NotNull LevelReader level, @NotNull BlockPos pos, @NotNull BlockState state) {
        BlockPos growthPos = state.getValue(HANGING) ? pos.below() : pos.above();
        return level.getBlockState(growthPos).isAir();
	}

	@Override
	public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
		return true;
	}

	@Override
	public void performBonemeal(@NotNull ServerLevel level, @NotNull RandomSource random, @NotNull BlockPos pos, @NotNull BlockState state) {
        boolean hanging = state.getValue(HANGING);
        BlockPos growthPos = hanging ? pos.below() : pos.above();
        if (!level.getBlockState(growthPos).isAir()) return;

        BlockState blockState = block.get().defaultBlockState().setValue(HangingDoublePlantBlock.HANGING, hanging);
        if (hanging) HangingDoublePlantBlock.placeHangingAt(level, blockState, pos, 2);
        else DoublePlantBlock.placeAt(level, blockState, pos, 2);
	}
}
