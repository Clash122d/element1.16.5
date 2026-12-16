// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter;

import java.util.Iterator;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.Collections;
import java.util.ArrayList;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.util.Countable;
import java.util.List;
import java.util.Arrays;
import com.fastasyncworldedit.core.function.mask.ABlockMask;
import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import com.sk89q.worldedit.world.block.BlockTypesCache;

public class DistrFilter extends ForkedFilter<DistrFilter>
{
    private final int[] counter;
    
    public DistrFilter() {
        super(null);
        this.counter = new int[BlockTypesCache.states.length];
    }
    
    private DistrFilter(final DistrFilter root) {
        super(root);
        this.counter = new int[BlockTypesCache.states.length];
    }
    
    @Override
    public DistrFilter init() {
        return new DistrFilter(this);
    }
    
    @Override
    public void join(final DistrFilter filter) {
        for (int i = 0; i < filter.counter.length; ++i) {
            final int[] counter = this.counter;
            final int n = i;
            counter[n] += filter.counter[i];
        }
    }
    
    @Override
    public final void applyBlock(final FilterBlock block) {
        int ordinal = block.getOrdinal();
        if (ordinal == 0) {
            ordinal = 1;
        }
        final int[] counter = this.counter;
        final int n = ordinal;
        ++counter[n];
    }
    
    public int getTotal(final ABlockMask mask) {
        int total = 0;
        for (int i = 0; i < this.counter.length; ++i) {
            final int value = this.counter[i];
            if (value != 0 && mask.test(BlockTypesCache.states[i])) {
                total += value;
            }
        }
        return total;
    }
    
    public int getTotal() {
        return Arrays.stream(this.counter).sum();
    }
    
    public List<Countable<BlockState>> getDistribution() {
        final List<Countable<BlockState>> distribution = new ArrayList<Countable<BlockState>>();
        for (int i = 0; i < this.counter.length; ++i) {
            final int count = this.counter[i];
            if (count != 0) {
                distribution.add(new Countable<BlockState>(BlockTypesCache.states[i], count));
            }
        }
        Collections.sort(distribution);
        return distribution;
    }
    
    public List<Countable<BlockType>> getTypeDistribution() {
        final List<Countable<BlockType>> distribution = new ArrayList<Countable<BlockType>>();
        final int[] typeCounter = new int[BlockTypesCache.values.length];
        for (int i = 0; i < this.counter.length; ++i) {
            final int count = this.counter[i];
            if (count != 0) {
                final BlockState state = BlockTypesCache.states[i];
                final int[] array = typeCounter;
                final int internalId = state.getBlockType().getInternalId();
                array[internalId] += count;
            }
        }
        for (int i = 0; i < typeCounter.length; ++i) {
            final int count = typeCounter[i];
            if (count != 0) {
                distribution.add(new Countable<BlockType>(BlockTypesCache.values[i], count));
            }
        }
        Collections.sort(distribution);
        return distribution;
    }
    
    public void print(final Actor actor, final long size) {
        for (final Countable<BlockState> c : this.getDistribution()) {
            final String name = c.getID().toString();
            final String str = String.format("%-7s (%.3f%%) %s", c.getAmount(), c.getAmount() / (double)size * 100.0, name);
            actor.printInfo(TextComponent.of(str));
        }
    }
}
