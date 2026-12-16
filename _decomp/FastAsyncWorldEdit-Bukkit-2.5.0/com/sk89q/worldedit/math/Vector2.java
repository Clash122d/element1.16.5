// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

public final class Vector2
{
    public static final Vector2 ZERO;
    public static final Vector2 UNIT_X;
    public static final Vector2 UNIT_Z;
    public static final Vector2 ONE;
    private final double x;
    private final double z;
    
    public static Vector2 at(final double x, final double z) {
        final int xTrunc = (int)x;
        switch (xTrunc) {
            case 0: {
                if (x == 0.0 && z == 0.0) {
                    return Vector2.ZERO;
                }
                break;
            }
            case 1: {
                if (x == 1.0 && z == 1.0) {
                    return Vector2.ONE;
                }
                break;
            }
        }
        return new Vector2(x, z);
    }
    
    private Vector2(final double x, final double z) {
        this.x = x;
        this.z = z;
    }
    
    public double getX() {
        return this.x;
    }
    
    public Vector2 withX(final double x) {
        return at(x, this.z);
    }
    
    public double getZ() {
        return this.z;
    }
    
    public Vector2 withZ(final double z) {
        return at(this.x, z);
    }
    
    public Vector2 add(final Vector2 other) {
        return this.add(other.x, other.z);
    }
    
    public Vector2 add(final double x, final double z) {
        return at(this.x + x, this.z + z);
    }
    
    public Vector2 add(final Vector2... others) {
        double newX = this.x;
        double newZ = this.z;
        for (final Vector2 other : others) {
            newX += other.x;
            newZ += other.z;
        }
        return at(newX, newZ);
    }
    
    public Vector2 subtract(final Vector2 other) {
        return this.subtract(other.x, other.z);
    }
    
    public Vector2 subtract(final double x, final double z) {
        return at(this.x - x, this.z - z);
    }
    
    public Vector2 subtract(final Vector2... others) {
        double newX = this.x;
        double newZ = this.z;
        for (final Vector2 other : others) {
            newX -= other.x;
            newZ -= other.z;
        }
        return at(newX, newZ);
    }
    
    public Vector2 multiply(final Vector2 other) {
        return this.multiply(other.x, other.z);
    }
    
    public Vector2 multiply(final double x, final double z) {
        return at(this.x * x, this.z * z);
    }
    
    public Vector2 multiply(final Vector2... others) {
        double newX = this.x;
        double newZ = this.z;
        for (final Vector2 other : others) {
            newX *= other.x;
            newZ *= other.z;
        }
        return at(newX, newZ);
    }
    
    public Vector2 multiply(final double n) {
        return this.multiply(n, n);
    }
    
    public Vector2 divide(final Vector2 other) {
        return this.divide(other.x, other.z);
    }
    
    public Vector2 divide(final double x, final double z) {
        return at(this.x / x, this.z / z);
    }
    
    public Vector2 divide(final double n) {
        return this.divide(n, n);
    }
    
    public double length() {
        return Math.sqrt(this.lengthSq());
    }
    
    public double lengthSq() {
        return this.x * this.x + this.z * this.z;
    }
    
    public double distance(final Vector2 other) {
        return Math.sqrt(this.distanceSq(other));
    }
    
    public double distanceSq(final Vector2 other) {
        final double dx = other.x - this.x;
        final double dz = other.z - this.z;
        return dx * dx + dz * dz;
    }
    
    public Vector2 normalize() {
        return this.divide(this.length());
    }
    
    public double dot(final Vector2 other) {
        return this.x * other.x + this.z * other.z;
    }
    
    public boolean containedWithin(final Vector2 min, final Vector2 max) {
        return this.x >= min.x && this.x <= max.x && this.z >= min.z && this.z <= max.z;
    }
    
    public Vector2 floor() {
        return at(Math.floor(this.x), Math.floor(this.z));
    }
    
    public Vector2 ceil() {
        return at(Math.ceil(this.x), Math.ceil(this.z));
    }
    
    public Vector2 round() {
        return at(Math.floor(this.x + 0.5), Math.floor(this.z + 0.5));
    }
    
    public Vector2 abs() {
        return at(Math.abs(this.x), Math.abs(this.z));
    }
    
    public Vector2 transform2D(double angle, final double aboutX, final double aboutZ, final double translateX, final double translateZ) {
        angle = Math.toRadians(angle);
        final double x = this.x - aboutX;
        final double z = this.z - aboutZ;
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x2 = x * cos - z * sin;
        final double z2 = x * sin + z * cos;
        return new Vector2(x2 + aboutX + translateX, z2 + aboutZ + translateZ);
    }
    
    public Vector2 getMinimum(final Vector2 v2) {
        return new Vector2(Math.min(this.x, v2.x), Math.min(this.z, v2.z));
    }
    
    public Vector2 getMaximum(final Vector2 v2) {
        return new Vector2(Math.max(this.x, v2.x), Math.max(this.z, v2.z));
    }
    
    public static BlockVector2 toBlockPoint(final double x, final double z) {
        return BlockVector2.at(x, z);
    }
    
    public BlockVector2 toBlockPoint() {
        return toBlockPoint(this.x, this.z);
    }
    
    public Vector3 toVector3() {
        return this.toVector3(0.0);
    }
    
    public Vector3 toVector3(final double y) {
        return Vector3.at(this.x, y, this.z);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Vector2)) {
            return false;
        }
        final Vector2 other = (Vector2)obj;
        return other.x == this.x && other.z == this.z;
    }
    
    @Override
    public int hashCode() {
        return (int)this.x << 16 ^ (int)this.z;
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.z;
    }
    
    public String toParserString() {
        return this.x + "," + this.z;
    }
    
    static {
        ZERO = new Vector2(0.0, 0.0);
        UNIT_X = new Vector2(1.0, 0.0);
        UNIT_Z = new Vector2(0.0, 1.0);
        ONE = new Vector2(1.0, 1.0);
    }
}
