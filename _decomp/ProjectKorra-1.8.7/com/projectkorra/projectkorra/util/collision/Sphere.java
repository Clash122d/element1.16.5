// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util.collision;

import org.bukkit.util.Vector;

public class Sphere implements Collider
{
    public Vector center;
    public double radius;
    
    public Sphere(final Vector center, final double radius) {
        this.center = center;
        this.radius = radius;
    }
    
    public Sphere at(final Vector newCenter) {
        return new Sphere(newCenter, this.radius);
    }
    
    @Override
    public boolean intersects(final AABB aabb) {
        final Vector min = aabb.min();
        final Vector max = aabb.max();
        final double x = Math.max(min.getX(), Math.min(this.center.getX(), max.getX()));
        final double y = Math.max(min.getY(), Math.min(this.center.getY(), max.getY()));
        final double z = Math.max(min.getZ(), Math.min(this.center.getZ(), max.getZ()));
        return this.contains(new Vector(x, y, z));
    }
    
    @Override
    public boolean intersects(final Sphere other) {
        final double distSq = other.center.distanceSquared(this.center);
        final double rsum = this.radius + other.radius;
        return distSq <= rsum * rsum;
    }
    
    @Override
    public Vector getPosition() {
        return this.center.clone();
    }
    
    @Override
    public Vector getHalfExtents() {
        return new Vector(this.radius, this.radius, this.radius);
    }
    
    @Override
    public boolean contains(final Vector point) {
        final double distSq = this.center.distanceSquared(point);
        return distSq <= this.radius * this.radius;
    }
}
