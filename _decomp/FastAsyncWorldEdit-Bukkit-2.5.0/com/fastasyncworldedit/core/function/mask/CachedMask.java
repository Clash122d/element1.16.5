// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import javax.annotation.Nullable;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import com.fastasyncworldedit.core.math.LocalBlockVectorSet;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.util.collection.BlockVector3Set;

public class CachedMask extends AbstractDelegateMask implements ResettableMask
{
    private final boolean hasExtent;
    private transient BlockVector3Set cache_checked;
    private transient BlockVector3Set cache_results;
    
    public CachedMask(final Mask mask) {
        this(mask, false);
    }
    
    public CachedMask(final Mask mask, final boolean local) {
        super(mask);
        this.hasExtent = (mask instanceof AbstractExtentMask);
        if (local) {
            this.cache_checked = new LocalBlockVectorSet();
            this.cache_results = new LocalBlockVectorSet();
        }
        else {
            this.cache_checked = new BlockVectorSet();
            this.cache_results = new BlockVectorSet();
        }
    }
    
    public static CachedMask cache(final Mask mask) {
        if (mask instanceof final CachedMask cachedMask) {
            return cachedMask;
        }
        return new CachedMask(mask);
    }
    
    @Override
    public void reset() {
        this.cache_checked = new BlockVectorSet();
        this.cache_results = new BlockVectorSet();
        this.resetCache();
    }
    
    private void resetCache() {
        this.cache_checked.clear();
        this.cache_results.clear();
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final int x = vector.getX();
        final int y = vector.getY();
        final int z = vector.getZ();
        try {
            final boolean check = this.cache_checked.add(x, y, z);
            if (!check) {
                return this.cache_results.contains(x, y, z);
            }
            final boolean result = this.getMask().test(vector);
            if (result) {
                this.cache_results.add(x, y, z);
            }
            return result;
        }
        catch (final UnsupportedOperationException ignored) {
            final boolean result = this.getMask().test(vector);
            this.resetCache();
            this.cache_checked.add(x, y, z);
            if (result) {
                this.cache_results.add(x, y, z);
            }
            return result;
        }
    }
    
    public boolean test(@Nullable final Extent extent, final BlockVector3 vector) {
        if (!this.hasExtent || !(extent instanceof AbstractExtentMask)) {
            return this.test(vector);
        }
        final int x = vector.getX();
        final int y = vector.getY();
        final int z = vector.getZ();
        final AbstractExtentMask mask = (AbstractExtentMask)this.getMask();
        try {
            final boolean check = this.cache_checked.add(x, y, z);
            if (!check) {
                return this.cache_results.contains(x, y, z);
            }
            final boolean result = mask.test(extent, vector);
            if (result) {
                this.cache_results.add(x, y, z);
            }
            return result;
        }
        catch (final UnsupportedOperationException ignored) {
            final boolean result = mask.test(extent, vector);
            this.resetCache();
            this.cache_checked.add(x, y, z);
            if (result) {
                this.cache_results.add(x, y, z);
            }
            return result;
        }
    }
    
    @Override
    public Mask copy() {
        return new CachedMask(this.getMask().copy(), this.cache_checked instanceof LocalBlockVectorSet);
    }
}
