// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import org.bukkit.Location;

public class BoundingBox
{
    public final double maxX;
    public final double maxY;
    public final double maxZ;
    public final double minX;
    public final double minY;
    public final double minZ;
    public static final BoundingBox EMPTY;
    
    public BoundingBox(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
    }
    
    public BoundingBox add(final int x, final int y, final int z) {
        return new BoundingBox(this.minX + x, this.minY + y, this.minZ + z, this.maxX + x, this.maxY + y, this.maxZ + z);
    }
    
    public BoundingBox add(final Location location) {
        return new BoundingBox(this.minX + location.getX(), this.minY + location.getY(), this.minZ + location.getZ(), this.maxX + location.getX(), this.maxY + location.getY(), this.maxZ + location.getZ());
    }
    
    public BoundingBox clone() {
        return new BoundingBox(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final BoundingBox other = (BoundingBox)obj;
        return Double.doubleToLongBits(this.maxX) == Double.doubleToLongBits(other.maxX) && Double.doubleToLongBits(this.maxY) == Double.doubleToLongBits(other.maxY) && Double.doubleToLongBits(this.maxZ) == Double.doubleToLongBits(other.maxZ) && Double.doubleToLongBits(this.minX) == Double.doubleToLongBits(other.minX) && Double.doubleToLongBits(this.minY) == Double.doubleToLongBits(other.minY) && Double.doubleToLongBits(this.minZ) == Double.doubleToLongBits(other.minZ);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp = Double.doubleToLongBits(this.maxX);
        result = 31 + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.maxY);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.maxZ);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.minX);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.minY);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(this.minZ);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }
    
    public BoundingBox mul(final double scale) {
        return new BoundingBox(this.minX * scale, this.minY * scale, this.minZ * scale, this.maxX * scale, this.maxY * scale, this.maxZ * scale);
    }
    
    public BoundingBox mul(final double x, final double y, final double z) {
        return new BoundingBox(this.minX * x, this.minY * y, this.minZ * z, this.maxX * x, this.maxY * y, this.maxZ * z);
    }
    
    public org.bukkit.util.BoundingBox toBukkit() {
        return new org.bukkit.util.BoundingBox(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
    
    public EntityDim toDimensions() {
        return new EntityDim(Math.abs(this.maxX - this.minX) * 2.0, Math.abs(this.maxY - this.minY));
    }
    
    @Override
    public String toString() {
        return "BoundingBox [" + this.minX + ", " + this.minY + ", " + this.minZ + ", " + this.maxX + ", " + this.maxY + ", " + this.maxZ + "]";
    }
    
    public static BoundingBox convert(final org.bukkit.util.BoundingBox bukkit) {
        return new BoundingBox(bukkit.getMinX(), bukkit.getMinY(), bukkit.getMinZ(), bukkit.getMaxX(), bukkit.getMaxY(), bukkit.getMaxZ());
    }
    
    static {
        EMPTY = new BoundingBox(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}
