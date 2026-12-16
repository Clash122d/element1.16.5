// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

public class BlockPosition
{
    protected final int x;
    protected final int y;
    protected final int z;
    
    public BlockPosition(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public BlockPosition getRelative(final BlockFace face) {
        return new BlockPosition(this.x + face.modX(), this.y + face.modY(), this.z + face.modZ());
    }
    
    public double distanceFromCenterSquared(final double x, final double y, final double z) {
        final double dx = this.x + 0.5 - x;
        final double dy = this.y + 0.5 - y;
        final double dz = this.z + 0.5 - z;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public int x() {
        return this.x;
    }
    
    public int y() {
        return this.y;
    }
    
    public int z() {
        return this.z;
    }
    
    public GlobalBlockPosition withDimension(final String dimension) {
        return new GlobalBlockPosition(dimension, this.x, this.y, this.z);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BlockPosition position = (BlockPosition)o;
        return this.x == position.x && this.y == position.y && this.z == position.z;
    }
    
    @Override
    public int hashCode() {
        int result = this.x;
        result = 31 * result + this.y;
        result = 31 * result + this.z;
        return result;
    }
    
    @Override
    public String toString() {
        return "BlockPosition{x=" + this.x + ", y=" + this.y + ", z=" + this.z;
    }
}
