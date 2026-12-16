// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class RadiusMask extends AbstractMask implements ResettableMask
{
    private final int minSqr;
    private final int maxSqr;
    private transient BlockVector3 pos;
    
    public RadiusMask(final int min, final int max) {
        this.minSqr = min * min;
        this.maxSqr = max * max;
    }
    
    private RadiusMask(final Integer minSqr, final Integer maxSqr) {
        this.minSqr = minSqr;
        this.maxSqr = maxSqr;
    }
    
    @Override
    public void reset() {
        this.pos = null;
    }
    
    @Override
    public boolean test(final BlockVector3 to) {
        if (this.pos == null) {
            this.pos = to.toImmutable();
        }
        final int dx = this.pos.getBlockX() - to.getBlockX();
        int d = dx * dx;
        if (d > this.maxSqr) {
            return false;
        }
        final int dz = this.pos.getBlockZ() - to.getBlockZ();
        d += dz * dz;
        if (d > this.maxSqr) {
            return false;
        }
        final int dy = this.pos.getBlockY() - to.getBlockY();
        d += dy * dy;
        return d >= this.minSqr && d <= this.maxSqr;
    }
    
    @Override
    public Mask copy() {
        return new RadiusMask(Integer.valueOf(this.minSqr), Integer.valueOf(this.maxSqr));
    }
}
