// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.geom;

import blib.com.mojang.datafixers.util.Function6;
import blib.com.mojang.datafixers.kinds.Applicative;
import blib.com.mojang.datafixers.kinds.App;
import blib.com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.util.Direction;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;
import blib.com.mojang.serialization.Codec;

public class AABB
{
    public static final Codec<AABB> CODEC;
    private double minX;
    private double minY;
    private double minZ;
    private double maxX;
    private double maxY;
    private double maxZ;
    
    public AABB(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        this.minX = x1;
        this.minY = y1;
        this.minZ = z1;
        this.maxX = x2;
        this.maxY = y2;
        this.maxZ = z2;
        this.resize();
    }
    
    public AABB(final Vec3d v, final Vec3d v1) {
        this.resize(v.getX(), v.getY(), v.getZ(), v1.getX(), v1.getY(), v1.getZ());
    }
    
    public AABB(final Vector v, final Vector v1) {
        this.resize(v.getX(), v.getY(), v.getZ(), v1.getX(), v1.getY(), v1.getZ());
    }
    
    public void resize() {
        final double minX = this.minX;
        final double minY = this.minY;
        final double minZ = this.minZ;
        final double maxX = this.maxX;
        final double maxY = this.maxY;
        final double maxZ = this.maxZ;
        this.minX = Math.min(minX, maxX);
        this.minY = Math.min(minY, maxY);
        this.minZ = Math.min(minZ, maxZ);
        this.maxX = Math.max(minX, maxX);
        this.maxY = Math.max(minY, maxY);
        this.maxZ = Math.max(minZ, maxZ);
    }
    
    public void resize(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        this.minX = Math.min(x1, x2);
        this.minY = Math.min(y1, y2);
        this.minZ = Math.min(z1, z2);
        this.maxX = Math.max(x1, x2);
        this.maxY = Math.max(y1, y2);
        this.maxZ = Math.max(z1, z2);
    }
    
    public BoundingBox toBoundingBox() {
        return new BoundingBox(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
    
    public void expand(final Direction direction, final double d) {
        switch (direction) {
            case DOWN: {
                this.minY -= d;
                break;
            }
            case UP: {
                this.maxY += d;
                break;
            }
            case WEST: {
                this.minX -= d;
                break;
            }
            case EAST: {
                this.maxX += d;
                break;
            }
            case NORTH: {
                this.minZ -= d;
                break;
            }
            case SOUTH: {
                this.maxZ += d;
                break;
            }
        }
        this.resize();
    }
    
    public boolean isPointInsideAABB(final Vec3d vec3d) {
        return vec3d.getX() >= this.minX && vec3d.getX() <= this.maxX && vec3d.getY() >= this.minY && vec3d.getY() <= this.maxY && vec3d.getZ() >= this.minZ && vec3d.getZ() <= this.maxZ;
    }
    
    public boolean intersect(final AABB aabb) {
        return this.minX <= aabb.maxX && this.maxX >= aabb.minX && this.minY <= aabb.maxY && this.maxY >= aabb.minY && this.minZ <= aabb.maxZ && this.maxZ >= aabb.minZ;
    }
    
    public double getMinX() {
        return this.minX;
    }
    
    public double getMinY() {
        return this.minY;
    }
    
    public double getMinZ() {
        return this.minZ;
    }
    
    public double getMaxX() {
        return this.maxX;
    }
    
    public double getMaxY() {
        return this.maxY;
    }
    
    public double getMaxZ() {
        return this.maxZ;
    }
    
    public void setMinX(final double minX) {
        this.minX = minX;
    }
    
    public void setMinY(final double minY) {
        this.minY = minY;
    }
    
    public void setMinZ(final double minZ) {
        this.minZ = minZ;
    }
    
    public void setMaxX(final double maxX) {
        this.maxX = maxX;
    }
    
    public void setMaxY(final double maxY) {
        this.maxY = maxY;
    }
    
    public void setMaxZ(final double maxZ) {
        this.maxZ = maxZ;
    }
    
    public double getWidthX() {
        return this.maxX - this.minX;
    }
    
    public double getWidthZ() {
        return this.maxZ - this.minZ;
    }
    
    public double getHeight() {
        return this.maxY - this.minY;
    }
    
    public double getCenterX() {
        return this.minX + this.getWidthX() * 0.5;
    }
    
    public double getCenterY() {
        return this.minY + this.getHeight() * 0.5;
    }
    
    public double getCenterZ() {
        return this.minZ + this.getWidthZ() * 0.5;
    }
    
    @NotNull
    public Vector getCenterAsVector() {
        return new Vector(this.getCenterX(), this.getCenterY(), this.getCenterZ());
    }
    
    @NotNull
    public Vec3d getCenter() {
        return new Vec3d(this.getCenterX(), this.getCenterY(), this.getCenterZ());
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        long temp = Double.doubleToLongBits(this.maxX);
        result = 31 * result + (int)(temp ^ temp >>> 32);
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
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AABB aabb = (AABB)o;
        return Double.compare(this.minX, aabb.minX) == 0 && Double.compare(this.minY, aabb.minY) == 0 && Double.compare(this.minZ, aabb.minZ) == 0 && Double.compare(this.maxX, aabb.maxX) == 0 && Double.compare(this.maxY, aabb.maxY) == 0 && Double.compare(this.maxZ, aabb.maxZ) == 0;
    }
    
    @Override
    public String toString() {
        return "AABB{minX=" + this.minX + ", minY=" + this.minY + ", minZ=" + this.minZ + ", maxX=" + this.maxX + ", maxY=" + this.maxY + ", maxZ=" + this.maxZ;
    }
    
    static {
        CODEC = RecordCodecBuilder.create(instance -> instance.group(Codec.DOUBLE.fieldOf("minX").forGetter(AABB::getMinX), Codec.DOUBLE.fieldOf("minY").forGetter(AABB::getMinY), Codec.DOUBLE.fieldOf("minZ").forGetter(AABB::getMinZ), Codec.DOUBLE.fieldOf("maxX").forGetter(AABB::getMaxX), Codec.DOUBLE.fieldOf("maxY").forGetter(AABB::getMaxY), Codec.DOUBLE.fieldOf("maxZ").forGetter(AABB::getMaxZ)).apply(instance, AABB::new));
    }
}
