// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class AdjacentAnyMask extends AbstractMask implements ResettableMask
{
    private final CachedMask mask;
    private final MutableBlockVector3 mutable;
    final int minY;
    final int maxY;
    
    public AdjacentAnyMask(final Mask mask, final int minY, final int maxY) {
        this.mask = CachedMask.cache(mask);
        this.mutable = new MutableBlockVector3();
        this.minY = minY;
        this.maxY = maxY;
    }
    
    AdjacentAnyMask(final CachedMask mask, final int minY, final int maxY) {
        this.mask = CachedMask.cache(mask);
        this.mutable = new MutableBlockVector3();
        this.minY = minY;
        this.maxY = maxY;
    }
    
    @Override
    public void reset() {
        this.mutable.setComponents(0, 0, 0);
    }
    
    public CachedMask getParentMask() {
        return this.mask;
    }
    
    @Override
    public boolean test(final BlockVector3 v) {
        return this.direction(v) != null;
    }
    
    public BlockVector3 direction(final BlockVector3 v) {
        final int x = v.getBlockX();
        final int y = v.getBlockY();
        final int z = v.getBlockZ();
        if (this.mask.test(this.mutable.setComponents(x + 1, y, z))) {
            return this.mutable.setComponents(1, 0, 0);
        }
        if (this.mask.test(this.mutable.setComponents(x - 1, y, z))) {
            return this.mutable.setComponents(-1, 0, 0);
        }
        if (this.mask.test(this.mutable.setComponents(x, y, z + 1))) {
            return this.mutable.setComponents(0, 0, 1);
        }
        if (this.mask.test(this.mutable.setComponents(x, y, z - 1))) {
            return this.mutable.setComponents(0, 0, -1);
        }
        if (y < this.maxY && this.mask.test(this.mutable.setComponents(x, y + 1, z))) {
            return this.mutable.setComponents(0, 1, 0);
        }
        if (y > this.minY && this.mask.test(this.mutable.setComponents(x, y - 1, z))) {
            return this.mutable.setComponents(0, -1, 0);
        }
        return null;
    }
    
    @Override
    public Mask copy() {
        return new AdjacentAnyMask((CachedMask)this.mask.copy(), this.minY, this.maxY);
    }
}
