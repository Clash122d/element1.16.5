// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import java.util.Arrays;
import com.sk89q.worldedit.extent.Extent;

public class ExtentHeightCacher extends PassthroughExtent
{
    private transient int cacheBotX;
    private transient int cacheBotZ;
    private transient short[] cacheHeights;
    private transient int lastY;
    
    public ExtentHeightCacher(final Extent extent) {
        super(extent);
        this.cacheBotX = Integer.MIN_VALUE;
        this.cacheBotZ = Integer.MIN_VALUE;
    }
    
    public void reset() {
        this.cacheBotX = Integer.MIN_VALUE;
        this.cacheBotZ = Integer.MIN_VALUE;
        if (this.cacheHeights != null) {
            Arrays.fill(this.cacheHeights, (short)0);
        }
    }
    
    @Override
    public int getNearestSurfaceTerrainBlock(final int x, final int z, final int y, final int minY, final int maxY) {
        int rx = x - this.cacheBotX + 16;
        int rz = z - this.cacheBotZ + 16;
        int index;
        if ((rx & 0xFF) != rx || (rz & 0xFF) != rz) {
            this.cacheBotX = x - 16;
            this.cacheBotZ = z - 16;
            this.lastY = y;
            rx = x - this.cacheBotX + 16;
            rz = z - this.cacheBotZ + 16;
            index = rx + (rz << 8);
            if (this.cacheHeights == null) {
                Arrays.fill(this.cacheHeights = new short[65536], (short)minY);
            }
            else {
                Arrays.fill(this.cacheHeights, (short)minY);
            }
        }
        else {
            index = rx + (rz << 8);
        }
        int result = this.cacheHeights[index] & 0xFF;
        if (result == minY) {
            final short[] cacheHeights = this.cacheHeights;
            final int n = index;
            final int nearestSurfaceTerrainBlock = super.getNearestSurfaceTerrainBlock(x, z, this.lastY, minY, maxY);
            this.lastY = nearestSurfaceTerrainBlock;
            result = nearestSurfaceTerrainBlock;
            cacheHeights[n] = (short)nearestSurfaceTerrainBlock;
        }
        return result;
    }
}
