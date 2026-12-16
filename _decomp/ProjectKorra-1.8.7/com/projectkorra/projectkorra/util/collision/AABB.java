// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.collision;

import lombok.Generated;
import java.util.Optional;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;

public class AABB implements Collider
{
    public static AABB PlayerBounds;
    public static AABB BlockBounds;
    private Vector min;
    private Vector max;
    private boolean hasVolume;
    
    public AABB(final Block block) {
        this.min = this.min(block);
        this.max = this.max(block);
        this.hasVolume = (this.max.clone().subtract(this.min).lengthSquared() > 0.0);
    }
    
    public AABB(final Entity entity) {
        this.min = this.min(entity);
        this.max = this.max(entity);
        this.hasVolume = (this.max.clone().subtract(this.min).lengthSquared() > 0.0);
    }
    
    public AABB(final Vector min, final Vector max) {
        this.min = min;
        this.max = max;
        if (min != null && max != null) {
            this.hasVolume = (max.clone().subtract(min).lengthSquared() > 0.0);
        }
    }
    
    public AABB at(final Vector pos) {
        if (this.min == null || this.max == null) {
            return new AABB(null, null);
        }
        return new AABB(this.min.clone().add(pos), this.max.clone().add(pos));
    }
    
    public AABB at(final Location location) {
        if (this.min == null || this.max == null) {
            return new AABB(null, null);
        }
        return this.at(location.toVector());
    }
    
    public AABB grow(final double x, final double y, final double z) {
        final Vector change = new Vector(x, y, z);
        return new AABB(this.min.clone().subtract(change), this.max.clone().add(change));
    }
    
    public AABB scale(final double x, final double y, final double z) {
        final Vector extents = this.getHalfExtents();
        final Vector newExtents = extents.clone().multiply(new Vector(x, y, z));
        final Vector diff = newExtents.clone().subtract(extents);
        return this.grow(diff.getX(), diff.getY(), diff.getZ());
    }
    
    public AABB scale(final double amount) {
        final Vector extents = this.getHalfExtents();
        final Vector newExtents = extents.clone().multiply(amount);
        final Vector diff = newExtents.clone().subtract(extents);
        return this.grow(diff.getX(), diff.getY(), diff.getZ());
    }
    
    public Vector min() {
        return this.min;
    }
    
    public Vector max() {
        return this.max;
    }
    
    public Vector mid() {
        return this.min.clone().add(this.max().clone().subtract(this.min()).multiply(0.5));
    }
    
    @Override
    public boolean contains(final Vector test) {
        return this.min != null && this.max != null && this.hasVolume && test.getX() >= this.min.getX() && test.getX() <= this.max.getX() && test.getY() >= this.min.getY() && test.getY() <= this.max.getY() && test.getZ() >= this.min.getZ() && test.getZ() <= this.max.getZ();
    }
    
    public Optional<Double> intersects(final Ray ray) {
        if (this.min == null || this.max == null || !this.hasVolume) {
            return Optional.empty();
        }
        final double t1 = (this.min.getX() - ray.origin.getX()) * ray.directionReciprocal.getX();
        final double t2 = (this.max.getX() - ray.origin.getX()) * ray.directionReciprocal.getX();
        final double t3 = (this.min.getY() - ray.origin.getY()) * ray.directionReciprocal.getY();
        final double t4 = (this.max.getY() - ray.origin.getY()) * ray.directionReciprocal.getY();
        final double t5 = (this.min.getZ() - ray.origin.getZ()) * ray.directionReciprocal.getZ();
        final double t6 = (this.max.getZ() - ray.origin.getZ()) * ray.directionReciprocal.getZ();
        final double tmin = Math.max(Math.max(Math.min(t1, t2), Math.min(t3, t4)), Math.min(t5, t6));
        final double tmax = Math.min(Math.min(Math.max(t1, t2), Math.max(t3, t4)), Math.max(t5, t6));
        if (tmax < 0.0 || tmin > tmax) {
            return Optional.empty();
        }
        return Optional.of(tmin);
    }
    
    @Override
    public boolean intersects(final AABB other) {
        return this.min != null && this.max != null && other.min != null && other.max != null && this.hasVolume && other.hasVolume && this.max.getX() > other.min.getX() && this.min.getX() < other.max.getX() && this.max.getY() > other.min.getY() && this.min.getY() < other.max.getY() && this.max.getZ() > other.min.getZ() && this.min.getZ() < other.max.getZ();
    }
    
    @Override
    public boolean intersects(final Sphere sphere) {
        return this.hasVolume && sphere.intersects(this);
    }
    
    @Override
    public Vector getPosition() {
        return this.mid();
    }
    
    @Override
    public Vector getHalfExtents() {
        final Vector half = this.max.clone().subtract(this.min).multiply(0.5);
        return new Vector(Math.abs(half.getX()), Math.abs(half.getY()), Math.abs(half.getZ()));
    }
    
    private Vector min(final Entity entity) {
        final Vector worldMin = entity.getBoundingBox().getMin();
        return worldMin.clone().subtract(entity.getLocation().toVector());
    }
    
    private Vector max(final Entity entity) {
        final Vector worldMax = entity.getBoundingBox().getMax();
        return worldMax.clone().subtract(entity.getLocation().toVector());
    }
    
    private Vector min(final Block block) {
        if (block.isPassable()) {
            return new Vector(0, 0, 0);
        }
        final Vector worldMin = block.getBoundingBox().getMin();
        return worldMin.clone().subtract(block.getLocation().toVector());
    }
    
    private Vector max(final Block block) {
        if (block.isPassable()) {
            return new Vector(0, 0, 0);
        }
        final Vector worldMax = block.getBoundingBox().getMax();
        return worldMax.clone().subtract(block.getLocation().toVector());
    }
    
    @Generated
    public boolean isHasVolume() {
        return this.hasVolume;
    }
    
    static {
        AABB.PlayerBounds = new AABB(new Vector(-0.3, 0.0, -0.3), new Vector(0.3, 1.8, 0.3));
        AABB.BlockBounds = new AABB(new Vector(0.0, 0.0, 0.0), new Vector(1.0, 1.0, 1.0));
    }
}
