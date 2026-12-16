// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.regions.CuboidRegion;

@Deprecated
public class RegionWrapper extends CuboidRegion
{
    private static final RegionWrapper GLOBAL;
    public int minX;
    public int maxX;
    public int minY;
    public int maxY;
    public int minZ;
    public int maxZ;
    
    @Deprecated
    public RegionWrapper(final int minX, final int maxX, final int minZ, final int maxZ) {
        this(minX, maxX, WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMinY(), WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.WORLD_EDITING).versionMaxY(), minZ, maxZ);
    }
    
    public RegionWrapper(final int minX, final int maxX, final int minY, final int maxY, final int minZ, final int maxZ) {
        this(BlockVector3.at(minX, minY, minZ), BlockVector3.at(maxX, maxY, maxZ));
    }
    
    public RegionWrapper(final BlockVector3 pos1, final BlockVector3 pos2) {
        super(pos1, pos2);
        this.minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
        this.minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        this.maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
        this.maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        this.minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
        this.maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
    }
    
    public static RegionWrapper GLOBAL() {
        return RegionWrapper.GLOBAL;
    }
    
    @Override
    protected void recalculate() {
        super.recalculate();
        final BlockVector3 pos1 = this.getMinimumPoint();
        final BlockVector3 pos2 = this.getMaximumPoint();
        this.minX = Math.min(pos1.getBlockX(), pos2.getBlockX());
        this.minZ = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        this.maxX = Math.max(pos1.getBlockX(), pos2.getBlockX());
        this.maxZ = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        this.minY = Math.min(pos1.getBlockY(), pos2.getBlockY());
        this.maxY = Math.max(pos1.getBlockY(), pos2.getBlockY());
    }
    
    @Override
    public RegionWrapper[] toArray() {
        return new RegionWrapper[] { this };
    }
    
    public boolean isIn(final int x, final int y, final int z) {
        return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ && y >= this.minY && y <= this.maxY;
    }
    
    public boolean isInChunk(final int cx, final int cz) {
        final int bx = cx << 4;
        final int bz = cz << 4;
        final int tx = bx + 15;
        final int tz = bz + 15;
        return tx >= this.minX && bx <= this.maxX && tz >= this.minZ && bz <= this.maxZ;
    }
    
    public boolean isInMCA(final int mcaX, final int mcaZ) {
        final int bx = mcaX << 9;
        final int bz = mcaZ << 9;
        final int tx = bx + 511;
        final int tz = bz + 511;
        return tx >= this.minX && bx <= this.maxX && tz >= this.minZ && bz <= this.maxZ;
    }
    
    public boolean isIn(final int x, final int z) {
        return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ;
    }
    
    public int distanceX(final int x) {
        if (x < this.minX) {
            return this.minX - x;
        }
        if (x <= this.maxX) {
            return 0;
        }
        return this.maxX - x;
    }
    
    public int distanceZ(final int z) {
        if (z < this.minZ) {
            return this.minZ - z;
        }
        if (z <= this.maxZ) {
            return 0;
        }
        return this.maxZ - z;
    }
    
    public boolean intersects(final RegionWrapper other) {
        return other.minX <= this.maxX && other.maxX >= this.minX && other.minZ <= this.maxZ && other.maxZ >= this.minZ;
    }
    
    public int distance(final int x, final int z) {
        if (this.isIn(x, z)) {
            return 0;
        }
        final int dx1 = Math.abs(x - this.minX);
        final int dx2 = Math.abs(x - this.maxX);
        final int dz1 = Math.abs(z - this.minZ);
        final int dz2 = Math.abs(z - this.maxZ);
        if (x >= this.minX && x <= this.maxX) {
            return Math.min(dz1, dz2);
        }
        if (z >= this.minZ && z <= this.maxZ) {
            return Math.min(dx1, dx2);
        }
        final int dx3 = Math.min(dx1, dx2);
        final int dz3 = Math.min(dz1, dz2);
        return (int)Math.sqrt(dx3 * dx3 + dz3 * dz3);
    }
    
    @Override
    public String toString() {
        return this.minX + "," + this.minY + "," + this.minZ + "->" + this.maxX + "," + this.maxY + "," + this.maxZ;
    }
    
    @Override
    public boolean isGlobal() {
        return this.minX == Integer.MIN_VALUE && this.minY == Integer.MIN_VALUE && this.minZ == Integer.MIN_VALUE && this.maxX == Integer.MAX_VALUE && this.maxY == Integer.MAX_VALUE && this.maxZ == Integer.MAX_VALUE;
    }
    
    public boolean contains(final RegionWrapper current) {
        return current.minX >= this.minX && current.maxX <= this.maxX && current.minZ >= this.minZ && current.maxZ <= this.maxZ;
    }
    
    static {
        GLOBAL = new RegionWrapper(Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
