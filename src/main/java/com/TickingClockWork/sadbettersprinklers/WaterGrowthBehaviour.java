package com.TickingClockWork.sadbettersprinklers;

import com.possible_triangle.sliceanddice.block.sprinkler.SprinkleBehaviour;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.BambooSaplingBlock;
import net.minecraft.world.level.block.BambooStalkBlock;
import net.minecraft.world.level.block.CactusBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;

public final class WaterGrowthBehaviour implements SprinkleBehaviour {

    public static final WaterGrowthBehaviour INSTANCE = new WaterGrowthBehaviour();

    private WaterGrowthBehaviour() {}

    @Override
    public void act(Range range, ServerLevel level, FluidStack fluid, RandomSource random) {
        range.forEachBlock(pos -> {
            BlockState state = level.getBlockState(pos);

            if (!isGrowthTarget(state)) return kotlin.Unit.INSTANCE;
            if (random.nextInt(10) != 0) return kotlin.Unit.INSTANCE;

            if (state.is(BlockTags.SAPLINGS)) {
                if (random.nextInt(3) == 0) {
                    state.randomTick(level, pos, random);
                }
            } else if (state.getBlock() instanceof SugarCaneBlock block) {
                // Only the top cane segment grows via randomTick — walk up to find it.
                var cursor = pos.mutable();
                while (level.isInWorldBounds(cursor.move(0, 1, 0))
                        && level.getBlockState(cursor).getBlock() == block) {
                    // climbing
                }
                level.getBlockState(cursor.move(0, -1, 0)).randomTick(level, cursor, random);
            } else {
                state.randomTick(level, pos, random);
            }

            return kotlin.Unit.INSTANCE;
        });
    }

    private static boolean isGrowthTarget(BlockState state) {
        return state.is(BlockTags.SAPLINGS)
                || state.getBlock() instanceof CropBlock
                || state.getBlock() instanceof CactusBlock
                || state.getBlock() instanceof SugarCaneBlock
                || state.getBlock() instanceof BambooStalkBlock
                || state.getBlock() instanceof BambooSaplingBlock;
    }
}
