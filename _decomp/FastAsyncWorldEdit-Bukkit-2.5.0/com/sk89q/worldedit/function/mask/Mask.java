// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;
import java.util.function.Consumer;
import com.fastasyncworldedit.core.function.mask.InverseMask;
import com.fastasyncworldedit.core.extent.filter.MaskFilter;
import com.fastasyncworldedit.core.queue.Filter;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector3;

public interface Mask
{
    boolean test(final BlockVector3 vector);
    
    @Nullable
    default Mask2D toMask2D() {
        return null;
    }
    
    @Nullable
    default Mask tryOptimize() {
        return null;
    }
    
    default <T extends Filter> MaskFilter<T> toFilter(final T filter) {
        return new MaskFilter<T>(filter, this);
    }
    
    default Mask tryCombine(final Mask other) {
        return null;
    }
    
    default Mask tryOr(final Mask other) {
        return null;
    }
    
    default Mask optimize() {
        final Mask value = this.tryOptimize();
        return (value == null) ? this : value;
    }
    
    default Mask inverse() {
        if (this instanceof Masks.AlwaysTrue) {
            return Masks.ALWAYS_FALSE;
        }
        if (this instanceof Masks.AlwaysFalse) {
            return Masks.ALWAYS_TRUE;
        }
        if (this instanceof final Masks.NegatedMask negatedMask) {
            return negatedMask.mask;
        }
        return new InverseMask(this);
    }
    
    default Filter toFilter(final Consumer<FilterBlock> run) {
        return new Filter() {
            @Override
            public void applyBlock(final FilterBlock block) {
                if (Mask.this.test(block)) {
                    run.accept(block);
                }
            }
        };
    }
    
    default boolean replacesAir() {
        return false;
    }
    
    Mask copy();
}
