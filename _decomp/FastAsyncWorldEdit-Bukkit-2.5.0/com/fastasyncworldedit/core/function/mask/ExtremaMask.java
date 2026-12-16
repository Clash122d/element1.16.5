// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.extent.Extent;

public class ExtremaMask extends AngleMask
{
    public ExtremaMask(final Extent extent, final double min, final double max, final boolean overlay, final int distance) {
        super(extent, min, max, overlay, distance);
    }
    
    @Override
    protected boolean testSlope(final Extent extent, final int x, final int y, final int z) {
        this.lastY = y;
        final int base = this.getHeight(extent, x, y, z);
        double slope = this.getHeight(extent, base, x, y, z, 1, 0, this.distance) * ExtremaMask.ADJACENT_MOD;
        double tmp = this.getHeight(extent, base, x, y, z, 0, 1, this.distance) * ExtremaMask.ADJACENT_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        tmp = this.getHeight(extent, base, x, y, z, 1, 1, this.distance) * ExtremaMask.DIAGONAL_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        tmp = this.getHeight(extent, base, x, y, z, 1, -1, this.distance) * ExtremaMask.DIAGONAL_MOD;
        if (Math.abs(tmp) > Math.abs(slope)) {
            slope = tmp;
        }
        return this.lastValue = (slope > this.min && slope < this.max);
    }
    
    private int getHeight(final Extent extent, final int base, final int x, final int y, final int z, final int OX, final int OZ, final int iterations) {
        int sign = 0;
        int lastHeight1 = base;
        int lastHeight2 = base;
        for (int cox = OX, coz = OZ, i = 0; i < iterations; ++i, cox += OX, coz += OZ) {
            final int x2 = x + cox;
            final int z2 = z + coz;
            final int x3 = x - cox;
            final int z3 = z - coz;
            final int height1 = this.getHeight(extent, x2, y, z2);
            final int height2 = this.getHeight(extent, x3, y, z3);
            final int diff1 = height1 - lastHeight1;
            final int diff2 = height2 - lastHeight2;
            int sign2 = Integer.signum(diff1);
            int sign3 = Integer.signum(diff2);
            if (sign == 0) {
                if (sign2 != 0) {
                    sign = sign2;
                }
                else if (sign3 != 0) {
                    sign = sign3;
                }
            }
            if (sign2 == 0) {
                sign2 = sign;
            }
            if (sign3 == 0) {
                sign3 = sign;
            }
            if (sign2 != sign3) {
                return lastHeight1 - base + (lastHeight2 - base);
            }
            lastHeight1 = height1;
            lastHeight2 = height2;
        }
        return lastHeight1 - base + (lastHeight2 - base);
    }
    
    @Override
    public Mask copy() {
        return new ExtremaMask(this.getExtent(), this.min, this.max, this.overlay, this.distance);
    }
}
