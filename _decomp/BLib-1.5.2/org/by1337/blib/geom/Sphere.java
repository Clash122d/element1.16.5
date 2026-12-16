// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import java.util.function.BiFunction;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import blib.com.mojang.serialization.Codec;
import com.google.errorprone.annotations.Immutable;

@Immutable
public final class Sphere
{
    public static final Codec<Sphere> CODEC;
    public final double radius;
    public final Vec3d center;
    
    public Sphere(final double cx, final double cy, final double cz, final double radius) {
        this.center = new Vec3d(cx, cy, cz);
        this.radius = radius;
    }
    
    public Sphere(final Vec3d center, final double radius) {
        this.radius = radius;
        this.center = center;
    }
    
    public boolean intersects(final AABB aabb) {
        final double closestX = this.clamp(this.center.getX(), aabb.getMinX(), aabb.getMaxX());
        final double closestY = this.clamp(this.center.getY(), aabb.getMinY(), aabb.getMaxY());
        final double closestZ = this.clamp(this.center.getZ(), aabb.getMinZ(), aabb.getMaxZ());
        final double dx = closestX - this.center.getX();
        final double dy = closestY - this.center.getY();
        final double dz = closestZ - this.center.getZ();
        final double distanceSquared = dx * dx + dy * dy + dz * dz;
        return distanceSquared <= this.radius * this.radius;
    }
    
    public boolean intersects(final Sphere other) {
        final double distanceSquared = this.center.distanceSquared(other.center);
        final double radiusSum = this.radius + other.radius;
        return distanceSquared <= radiusSum * radiusSum;
    }
    
    public boolean intersects(final Vec3d point) {
        final double distanceSquared = this.center.distanceSquared(point);
        return distanceSquared <= this.radius * this.radius;
    }
    
    public AABB toAABB() {
        final double minX = this.center.getX() - this.radius;
        final double minY = this.center.getY() - this.radius;
        final double minZ = this.center.getZ() - this.radius;
        final double maxX = this.center.getX() + this.radius;
        final double maxY = this.center.getY() + this.radius;
        final double maxZ = this.center.getZ() + this.radius;
        return new AABB(minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    private double clamp(final double value, final double min, final double max) {
        return Math.max(min, Math.min(max, value));
    }
    
    public Sphere setRadius(final double radius) {
        return new Sphere(this.center, radius);
    }
    
    public Sphere setCenter(final Vec3d center) {
        return new Sphere(center, this.radius);
    }
    
    public Vec3d getCenter() {
        return this.center;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Vec3d.CODEC.fieldOf("center").forGetter(Sphere::getCenter), Codec.DOUBLE.fieldOf("radius").forGetter(Sphere::getRadius)).apply(instance, Sphere::new));
    }
}
