// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.heightmap;

public class FlatScalableHeightMap extends ScalableHeightMap
{
    @Override
    public double getHeight(final int x, final int z) {
        final int dx = Math.abs(x);
        final int dz = Math.abs(z);
        final int d2 = dx * dx + dz * dz;
        if (d2 > this.size2) {
            return 0.0;
        }
        return this.size;
    }
}
