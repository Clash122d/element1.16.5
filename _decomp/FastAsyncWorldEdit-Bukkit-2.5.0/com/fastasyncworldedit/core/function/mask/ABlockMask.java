// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.BlockMask;
import com.sk89q.worldedit.function.mask.Mask;
import java.util.Iterator;
import com.sk89q.worldedit.world.block.BlockType;
import java.util.List;
import java.util.Collection;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.function.Function;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.ArrayList;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public abstract class ABlockMask extends AbstractExtentMask
{
    public ABlockMask(final Extent extent) {
        super(extent);
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(extent.getBlock(vector));
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.test(this.getExtent().getBlock(vector));
    }
    
    public abstract boolean test(final BlockState state);
    
    @Override
    public String toString() {
        final List<String> strings = new ArrayList<String>();
        for (final BlockType type : BlockTypesCache.values) {
            if (type != null) {
                final List<BlockState> all = type.getAllStates();
                final boolean hasAll = all.stream().map((Function<? super Object, ? extends Boolean>)this::test).reduce(Boolean.valueOf(true), (a, b) -> a && b);
                if (hasAll) {
                    strings.add(type.getId());
                }
                else {
                    for (final BlockState state : all) {
                        if (this.test(state)) {
                            strings.add(state.getAsString());
                        }
                    }
                }
            }
        }
        return StringMan.join(strings, ",");
    }
    
    @Override
    public Mask tryCombine(final Mask mask) {
        if (mask instanceof final ABlockMask other) {
            final BlockMask newMask = new BlockMask(this.getExtent());
            for (final BlockState state : BlockTypesCache.states) {
                if (state != null && this.test(state) && other.test(state)) {
                    newMask.add(state);
                }
            }
            Mask tmp = newMask.tryOptimize();
            if (tmp == null) {
                tmp = newMask;
            }
            return tmp;
        }
        return null;
    }
    
    @Override
    public Mask tryOr(final Mask mask) {
        if (mask instanceof final ABlockMask other) {
            final BlockMask newMask = new BlockMask(this.getExtent());
            for (final BlockState state : BlockTypesCache.states) {
                if (state != null && (this.test(state) || other.test(state))) {
                    newMask.add(state);
                }
            }
            Mask tmp = newMask.tryOptimize();
            if (tmp == null) {
                tmp = newMask;
            }
            return tmp;
        }
        return null;
    }
}
