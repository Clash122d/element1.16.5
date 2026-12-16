// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.repository.entity;

import lombok.Generated;

public class SerializedLocation
{
    private String world;
    private double x;
    private double y;
    private double z;
    
    @Generated
    public String getWorld() {
        return this.world;
    }
    
    @Generated
    public double getX() {
        return this.x;
    }
    
    @Generated
    public double getY() {
        return this.y;
    }
    
    @Generated
    public double getZ() {
        return this.z;
    }
    
    @Generated
    public void setWorld(final String world) {
        this.world = world;
    }
    
    @Generated
    public void setX(final double x) {
        this.x = x;
    }
    
    @Generated
    public void setY(final double y) {
        this.y = y;
    }
    
    @Generated
    public void setZ(final double z) {
        this.z = z;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SerializedLocation)) {
            return false;
        }
        final SerializedLocation other = (SerializedLocation)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (Double.compare(this.getX(), other.getX()) != 0) {
            return false;
        }
        if (Double.compare(this.getY(), other.getY()) != 0) {
            return false;
        }
        if (Double.compare(this.getZ(), other.getZ()) != 0) {
            return false;
        }
        final Object this$world = this.getWorld();
        final Object other$world = other.getWorld();
        if (this$world == null) {
            if (other$world == null) {
                return true;
            }
        }
        else if (this$world.equals(other$world)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof SerializedLocation;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $x = Double.doubleToLongBits(this.getX());
        result = result * 59 + (int)($x >>> 32 ^ $x);
        final long $y = Double.doubleToLongBits(this.getY());
        result = result * 59 + (int)($y >>> 32 ^ $y);
        final long $z = Double.doubleToLongBits(this.getZ());
        result = result * 59 + (int)($z >>> 32 ^ $z);
        final Object $world = this.getWorld();
        result = result * 59 + (($world == null) ? 43 : $world.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "SerializedLocation(world=" + this.getWorld() + ", x=" + this.getX() + ", y=" + this.getY() + ", z=" + this.getZ();
    }
    
    @Generated
    public SerializedLocation() {
        this.world = "world";
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
    }
    
    @Generated
    public SerializedLocation(final String world, final double x, final double y, final double z) {
        this.world = "world";
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
    }
}
