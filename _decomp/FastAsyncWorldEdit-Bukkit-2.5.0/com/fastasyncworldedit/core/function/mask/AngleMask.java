// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import java.util.Arrays;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.mask.SolidBlockMask;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class AngleMask extends AbstractExtentMask implements ResettableMask
{
    protected static double ADJACENT_MOD;
    protected static double DIAGONAL_MOD;
    protected final CachedMask mask;
    protected final double max;
    protected final double min;
    protected final boolean overlay;
    protected final boolean checkFirst;
    protected final int maxY;
    protected final int minY;
    protected final int distance;
    protected transient int cacheBotX;
    protected transient int cacheBotZ;
    protected transient short[] cacheHeights;
    protected transient int lastY;
    protected transient int lastX;
    protected transient int lastZ;
    protected transient boolean lastValue;
    
    public AngleMask(final Extent extent, final double min, final double max, final boolean overlay, final int distance) {
        super(extent);
        this.cacheBotX = Integer.MIN_VALUE;
        this.cacheBotZ = Integer.MIN_VALUE;
        this.lastX = Integer.MIN_VALUE;
        this.lastZ = Integer.MIN_VALUE;
        this.mask = new CachedMask(new SolidBlockMask(extent));
        this.min = min;
        this.max = max;
        this.checkFirst = (max >= Math.tan(1.5707963267948966));
        this.maxY = extent.getMaxY();
        this.minY = extent.getMinY();
        this.overlay = overlay;
        this.distance = distance;
    }
    
    @Override
    public void reset() {
        this.cacheBotX = Integer.MIN_VALUE;
        this.cacheBotZ = Integer.MIN_VALUE;
        this.lastX = Integer.MIN_VALUE;
        this.lastY = Integer.MIN_VALUE;
        this.lastZ = Integer.MIN_VALUE;
        if (this.cacheHeights != null) {
            Arrays.fill(this.cacheHeights, (short)0);
        }
    }
    
    protected int getHeight(final Extent extent, final int x, final int y, final int z) {
        int rx = x - this.cacheBotX + 16;
        int rz = z - this.cacheBotZ + 16;
        int index;
        if ((rx & 0xFF) != rx || (rz & 0xFF) != rz) {
            this.cacheBotX = x - 16;
            this.cacheBotZ = z - 16;
            rx = x - this.cacheBotX + 16;
            rz = z - this.cacheBotZ + 16;
            index = rx + (rz << 8);
            if (this.cacheHeights == null) {
                Arrays.fill(this.cacheHeights = new short[65536], (short)this.minY);
            }
            else {
                Arrays.fill(this.cacheHeights, (short)this.minY);
            }
        }
        else {
            index = rx + (rz << 8);
        }
        int result = this.cacheHeights[index];
        if (y > result) {
            final short[] cacheHeights = this.cacheHeights;
            final int n = index;
            final int nearestSurfaceTerrainBlock = extent.getNearestSurfaceTerrainBlock(x, z, this.lastY, this.minY, this.maxY);
            this.lastY = nearestSurfaceTerrainBlock;
            result = nearestSurfaceTerrainBlock;
            cacheHeights[n] = (short)nearestSurfaceTerrainBlock;
        }
        return result;
    }
    
    protected boolean testSlope(final Extent extent, final int x, final int y, final int z) {
        this.lastY = y;
        double slope = Math.abs(this.getHeight(extent, x + this.distance, y, z) - this.getHeight(extent, x - this.distance, y, z)) * AngleMask.ADJACENT_MOD;
        if (!this.checkFirst) {
            slope = Math.max(slope, Math.abs(this.getHeight(extent, x, y, z + this.distance) - this.getHeight(extent, x, y, z - this.distance)) * AngleMask.ADJACENT_MOD);
            slope = Math.max(slope, Math.abs(this.getHeight(extent, x + this.distance, y, z + this.distance) - this.getHeight(extent, x - this.distance, y, z - this.distance)) * AngleMask.DIAGONAL_MOD);
            slope = Math.max(slope, Math.abs(this.getHeight(extent, x - this.distance, y, z + this.distance) - this.getHeight(extent, x + this.distance, y, z - this.distance)) * AngleMask.DIAGONAL_MOD);
            return this.lastValue = (slope >= this.min && slope <= this.max);
        }
        if (slope >= this.min) {
            return this.lastValue = true;
        }
        slope = Math.max(slope, Math.abs(this.getHeight(extent, x, y, z + this.distance) - this.getHeight(extent, x, y, z - this.distance)) * AngleMask.ADJACENT_MOD);
        slope = Math.max(slope, Math.abs(this.getHeight(extent, x + this.distance, y, z + this.distance) - this.getHeight(extent, x - this.distance, y, z - this.distance)) * AngleMask.DIAGONAL_MOD);
        slope = Math.max(slope, Math.abs(this.getHeight(extent, x - this.distance, y, z + this.distance) - this.getHeight(extent, x + this.distance, y, z - this.distance)) * AngleMask.DIAGONAL_MOD);
        return this.lastValue = (slope >= this.min);
    }
    
    private boolean adjacentAir(final Extent extent, final MutableBlockVector3 mutable) {
        final int x = mutable.getBlockX();
        final int y = mutable.getBlockY();
        final int z = mutable.getBlockZ();
        return !this.mask.test(extent, mutable.setComponents(x + 1, y, z)) || !this.mask.test(extent, mutable.setComponents(x - 1, y, z)) || !this.mask.test(extent, mutable.setComponents(x, y, z + 1)) || !this.mask.test(extent, mutable.setComponents(x, y, z - 1)) || (y != this.maxY && !this.mask.test(extent, mutable.setComponents(x, y + 1, z))) || (y != this.minY && !this.mask.test(extent, mutable.setComponents(x, y - 1, z)));
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        if (!this.mask.test(vector)) {
            return false;
        }
        final int y = vector.getBlockY();
        if (this.overlay) {
            final MutableBlockVector3 mutable = new MutableBlockVector3(vector);
            if (y < this.maxY && !this.adjacentAir(null, mutable)) {
                return false;
            }
        }
        final int x = vector.getBlockX();
        final int z = vector.getBlockZ();
        return this.testSlope(this.getExtent(), x, y, z);
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        final int x = vector.getBlockX();
        final int y = vector.getBlockY();
        final int z = vector.getBlockZ();
        final int lastX = this.lastX;
        final int lastX2 = x;
        this.lastX = lastX2;
        final boolean b = lastX == lastX2;
        final int lastZ = this.lastZ;
        final int lastZ2 = z;
        this.lastZ = lastZ2;
        if (b & lastZ == lastZ2) {
            final int height = this.getHeight(extent, x, y, z);
            if (y <= height) {
                return this.overlay ? (this.lastValue && y == height) : this.lastValue;
            }
        }
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        if (!this.mask.test(extent, mutable)) {
            return false;
        }
        if (this.overlay && y < this.maxY && !this.adjacentAir(extent, mutable)) {
            return this.lastValue = false;
        }
        return this.testSlope(extent, x, y, z);
    }
    
    @Override
    public Mask copy() {
        return new AngleMask(this.getExtent(), this.min, this.max, this.overlay, this.distance);
    }
    
    static {
        AngleMask.ADJACENT_MOD = 0.5;
        AngleMask.DIAGONAL_MOD = 1.0 / Math.sqrt(8.0);
    }
}
