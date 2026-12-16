// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.math.BlockVector3;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.world.block.BlockState;
import java.util.function.Predicate;
import java.util.Objects;
import com.sk89q.worldedit.world.block.FuzzyBlockState;
import com.sk89q.worldedit.world.block.BaseBlock;
import java.util.List;
import java.util.Random;

public class RandomStatePattern implements Pattern
{
    private final Random rand;
    private final List<BaseBlock> blocks;
    
    public RandomStatePattern(final FuzzyBlockState state) {
        this.rand = new Random();
        final Stream<Object> stream = state.getBlockType().getAllStates().stream();
        Objects.requireNonNull(state);
        this.blocks = stream.filter((Predicate<? super Object>)state::equalsFuzzy).map((Function<? super Object, ?>)BlockState::toBaseBlock).collect((Collector<? super Object, ?, List<BaseBlock>>)Collectors.toList());
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        return this.blocks.get(this.rand.nextInt(this.blocks.size()));
    }
}
