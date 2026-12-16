// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;

public class ROCAngleMask extends AngleMask
{
    public ROCAngleMask(final Extent extent, final double min, final double max, final boolean overlay, final int distance) {
        super(extent, min, max, overlay, distance);
    }
    
    @Override
    protected boolean testSlope(final Extent extent, final int x, final int y, final int z) {
        this.lastY = y;
        final int base = this.getHeight(extent, x, y, z);
        double slope = (this.getHeight(extent, x + this.distance, y, z) - base - (base - this.getHeight(extent, x - this.distance, y, z))) * ROCAngleMask.ADJACENT_MOD;
        double tmp = (this.getHeight(extent, x, y, z + this.distance) - base - (base - this.getHeight(extent, x, y, z - this.distance))) * ROCAngleMask.ADJACENT_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        tmp = (this.getHeight(extent, x + this.distance, y, z + this.distance) - base - (base - this.getHeight(extent, x - this.distance, y, z - this.distance))) * ROCAngleMask.DIAGONAL_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        tmp = (this.getHeight(extent, x - this.distance, y, z + this.distance) - base - (base - this.getHeight(extent, x + this.distance, y, z - this.distance))) * ROCAngleMask.DIAGONAL_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        return this.lastValue = (slope >= this.min && slope <= this.max);
    }
    
    @Override
    public Mask copy() {
        return new ROCAngleMask(this.getExtent(), this.min, this.max, this.overlay, this.distance);
    }
}
