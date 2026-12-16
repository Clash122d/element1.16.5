// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.math.Vector3Impl;

public class Location extends Vector3Impl
{
    private final Extent extent;
    private final float pitch;
    private final float yaw;
    
    public Location(final Extent extent) {
        this(extent, Vector3.ZERO, 0.0f, 90.0f);
    }
    
    public Location(final Extent extent, final double x, final double y, final double z) {
        this(extent, Vector3.at(x, y, z), 0.0f, 90.0f);
    }
    
    public Location(final Extent extent, final Vector3 position) {
        this(extent, position, 0.0f, 90.0f);
    }
    
    public Location(final Extent extent, final double x, final double y, final double z, final Vector3 direction) {
        this(extent, Vector3.at(x, y, z), direction);
    }
    
    public Location(final Extent extent, final double x, final double y, final double z, final float yaw, final float pitch) {
        this(extent, Vector3.at(x, y, z), yaw, pitch);
    }
    
    public Location(final Extent extent, final Vector3 position, final Vector3 direction) {
        this(extent, position, (float)direction.toYaw(), (float)direction.toPitch());
    }
    
    public Location(final Extent extent, final Vector3 position, final float yaw, final float pitch) {
        super(position);
        Preconditions.checkNotNull((Object)extent);
        Preconditions.checkNotNull((Object)position);
        this.extent = extent;
        this.pitch = pitch;
        this.yaw = yaw;
    }
    
    public Extent getExtent() {
        return this.extent;
    }
    
    public Location setExtent(final Extent extent) {
        return new Location(extent, this, this.getDirection());
    }
    
    public float getYaw() {
        return this.yaw;
    }
    
    public Location setYaw(final float yaw) {
        return new Location(this.extent, this, yaw, this.pitch);
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public Location setPitch(final float pitch) {
        return new Location(this.extent, this, this.yaw, pitch);
    }
    
    public Location setDirection(final float yaw, final float pitch) {
        return new Location(this.extent, this, yaw, pitch);
    }
    
    public Vector3 getDirection() {
        if (Float.isNaN(this.getYaw()) && Float.isNaN(this.getPitch())) {
            return Vector3.ZERO;
        }
        final double yaw = Math.toRadians(this.getYaw());
        final double pitch = Math.toRadians(this.getPitch());
        final double xz = Math.cos(pitch);
        return Vector3.at(-xz * Math.sin(yaw), -Math.sin(pitch), xz * Math.cos(yaw));
    }
    
    public Direction getDirectionEnum() {
        return Direction.findClosest(this.getDirection(), Direction.Flag.ALL);
    }
    
    public Location setDirection(final Vector3 direction) {
        return new Location(this.extent, this, (float)direction.toYaw(), (float)direction.toPitch());
    }
    
    public Vector3 toVector() {
        return this;
    }
    
    public Location setX(final double x) {
        return new Location(this.extent, this.withX(x), this.yaw, this.pitch);
    }
    
    public Location setY(final double y) {
        return new Location(this.extent, this.withY(y), this.yaw, this.pitch);
    }
    
    public Location setZ(final double z) {
        return new Location(this.extent, this.withZ(z), this.yaw, this.pitch);
    }
    
    public Location setPosition(final Vector3 position) {
        return new Location(this.extent, position, this.yaw, this.pitch);
    }
    
    @Override
    public Location clampY(final int min, final int max) {
        Preconditions.checkArgument(min <= max, (Object)"minimum cannot be greater than maximum");
        if (this.getY() < min) {
            return new Location(this.extent, this.getX(), min, this.getZ());
        }
        if (this.getY() > max) {
            return new Location(this.extent, this.getX(), max, this.getZ());
        }
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Location location = (Location)o;
        return Double.doubleToLongBits(this.pitch) == Double.doubleToLongBits(location.pitch) && Double.doubleToLongBits(this.yaw) == Double.doubleToLongBits(location.yaw) && this.getX() == location.getX() && this.getZ() == location.getZ() && this.getY() == location.getY() && this.extent.equals(location.extent);
    }
}
