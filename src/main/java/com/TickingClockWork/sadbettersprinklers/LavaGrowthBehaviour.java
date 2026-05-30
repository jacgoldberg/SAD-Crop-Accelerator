package com.TickingClockWork.sadbettersprinklers;

import com.possible_triangle.sliceanddice.block.sprinkler.SprinkleBehaviour;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.NetherWartBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;

public final class LavaGrowthBehaviour implements SprinkleBehaviour {

    public static final LavaGrowthBehaviour INSTANCE = new LavaGrowthBehaviour();

    private LavaGrowthBehaviour() {}

    @Override
    public void act(Range range, ServerLevel level, FluidStack fluid, RandomSource random) {
        range.forEachBlock(pos -> {
            BlockState state = level.getBlockState(pos);

            if (!(state.getBlock() instanceof NetherWartBlock)) return kotlin.Unit.INSTANCE;
            if (random.nextInt(10) != 0) return kotlin.Unit.INSTANCE;

            state.randomTick(level, pos, random);

            return kotlin.Unit.INSTANCE;
        });
    }
}
