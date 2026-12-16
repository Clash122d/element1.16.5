// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math;

import com.google.common.collect.ComparisonChain;
import com.google.common.base.Preconditions;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.fastasyncworldedit.core.util.MathMan;
import java.util.Comparator;
import com.fastasyncworldedit.core.math.Vector3Impl;

public abstract class Vector3
{
    public static final Vector3 ZERO;
    public static final Vector3 UNIT_X;
    public static final Vector3 UNIT_Y;
    public static final Vector3 UNIT_Z;
    public static final Vector3 ONE;
    
    public static Vector3 at(final double x, final double y, final double z) {
        return new Vector3Impl(x, y, z);
    }
    
    public static Comparator<Vector3> sortByCoordsYzx() {
        return YzxOrderComparator.YZX_ORDER;
    }
    
    public int getBlockX() {
        return MathMan.roundInt(this.getX());
    }
    
    public int getBlockY() {
        return MathMan.roundInt(this.getY());
    }
    
    public int getBlockZ() {
        return MathMan.roundInt(this.getZ());
    }
    
    public MutableVector3 setComponents(final Vector3 other) {
        return new MutableVector3(other);
    }
    
    public MutableVector3 setComponents(final int x, final int y, final int z) {
        return new MutableVector3((float)x, (float)y, (float)z);
    }
    
    public MutableVector3 setComponents(final double x, final double y, final double z) {
        return new MutableVector3(x, y, z);
    }
    
    public MutableVector3 mutX(final int x) {
        return new MutableVector3(x, this.getY(), this.getZ());
    }
    
    public MutableVector3 mutX(final double x) {
        return new MutableVector3(x, this.getY(), this.getZ());
    }
    
    public MutableVector3 mutY(final int y) {
        return new MutableVector3(this.getX(), y, this.getZ());
    }
    
    public MutableVector3 mutY(final double y) {
        return new MutableVector3(this.getX(), y, this.getZ());
    }
    
    public MutableVector3 mutZ(final int z) {
        return new MutableVector3(this.getX(), this.getY(), z);
    }
    
    public MutableVector3 mutZ(final double z) {
        return new MutableVector3(this.getX(), this.getY(), z);
    }
    
    public abstract double getX();
    
    public Vector3 withX(final double x) {
        return at(x, this.getY(), this.getZ());
    }
    
    public abstract double getY();
    
    public Vector3 withY(final double y) {
        return at(this.getX(), y, this.getZ());
    }
    
    public abstract double getZ();
    
    public Vector3 withZ(final double z) {
        return at(this.getX(), this.getY(), z);
    }
    
    public Vector3 add(final Vector3 other) {
        return this.add(other.getX(), other.getY(), other.getZ());
    }
    
    public Vector3 add(final double x, final double y, final double z) {
        return at(this.getX() + x, this.getY() + y, this.getZ() + z);
    }
    
    public Vector3 add(final Vector3... others) {
        double newX = this.getX();
        double newY = this.getY();
        double newZ = this.getZ();
        for (final Vector3 other : others) {
            newX += other.getX();
            newY += other.getY();
            newZ += other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public Vector3 subtract(final Vector3 other) {
        return this.subtract(other.getX(), other.getY(), other.getZ());
    }
    
    public Vector3 subtract(final double x, final double y, final double z) {
        return at(this.getX() - x, this.getY() - y, this.getZ() - z);
    }
    
    public Vector3 subtract(final Vector3... others) {
        double newX = this.getX();
        double newY = this.getY();
        double newZ = this.getZ();
        for (final Vector3 other : others) {
            newX -= other.getX();
            newY -= other.getY();
            newZ -= other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public Vector3 multiply(final Vector3 other) {
        return this.multiply(other.getX(), other.getY(), other.getZ());
    }
    
    public Vector3 multiply(final double x, final double y, final double z) {
        return at(this.getX() * x, this.getY() * y, this.getZ() * z);
    }
    
    public Vector3 multiply(final Vector3... others) {
        double newX = this.getX();
        double newY = this.getY();
        double newZ = this.getZ();
        for (final Vector3 other : others) {
            newX *= other.getX();
            newY *= other.getY();
            newZ *= other.getZ();
        }
        return at(newX, newY, newZ);
    }
    
    public Vector3 multiply(final double n) {
        return this.multiply(n, n, n);
    }
    
    public Vector3 divide(final Vector3 other) {
        return this.divide(other.getX(), other.getY(), other.getZ());
    }
    
    public Vector3 divide(final double x, final double y, final double z) {
        return at(this.getX() / x, this.getY() / y, this.getZ() / z);
    }
    
    public Vector3 divide(final double n) {
        return this.divide(n, n, n);
    }
    
    public double length() {
        return Math.sqrt(this.lengthSq());
    }
    
    public double lengthSq() {
        return this.getX() * this.getX() + this.getY() * this.getY() + this.getZ() * this.getZ();
    }
    
    public double distance(final Vector3 other) {
        return Math.sqrt(this.distanceSq(other));
    }
    
    public double distanceSq(final Vector3 other) {
        final double dx = other.getX() - this.getX();
        final double dy = other.getY() - this.getY();
        final double dz = other.getZ() - this.getZ();
        return dx * dx + dy * dy + dz * dz;
    }
    
    public Vector3 normalize() {
        return this.divide(this.length());
    }
    
    public double dot(final Vector3 other) {
        return this.getX() * other.getX() + this.getY() * other.getY() + this.getZ() * other.getZ();
    }
    
    public Vector3 cross(final Vector3 other) {
        return at(this.getY() * other.getZ() - this.getZ() * other.getY(), this.getZ() * other.getX() - this.getX() * other.getZ(), this.getX() * other.getY() - this.getY() * other.getX());
    }
    
    public boolean containedWithin(final Vector3 min, final Vector3 max) {
        return this.getX() >= min.getX() && this.getX() <= max.getX() && this.getY() >= min.getY() && this.getY() <= max.getY() && this.getZ() >= min.getZ() && this.getZ() <= max.getZ();
    }
    
    public Vector3 clampY(final int min, final int max) {
        Preconditions.checkArgument(min <= max, (Object)"minimum cannot be greater than maximum");
        if (this.getY() < min) {
            return at(this.getX(), min, this.getZ());
        }
        if (this.getY() > max) {
            return at(this.getX(), max, this.getZ());
        }
        return this;
    }
    
    public Vector3 floor() {
        return at(Math.floor(this.getX()), Math.floor(this.getY()), Math.floor(this.getZ()));
    }
    
    public Vector3 ceil() {
        return at(Math.ceil(this.getX()), Math.ceil(this.getY()), Math.ceil(this.getZ()));
    }
    
    public Vector3 round() {
        return at(Math.floor(this.getX() + 0.5), Math.floor(this.getY() + 0.5), Math.floor(this.getZ() + 0.5));
    }
    
    public Vector3 roundHalfUp() {
        return at(MathUtils.roundHalfUp(this.getX()), MathUtils.roundHalfUp(this.getY()), MathUtils.roundHalfUp(this.getZ()));
    }
    
    public Vector3 abs() {
        return at(Math.abs(this.getX()), Math.abs(this.getY()), Math.abs(this.getZ()));
    }
    
    public Vector3 transform2D(double angle, final double aboutX, final double aboutZ, final double translateX, final double translateZ) {
        angle = Math.toRadians(angle);
        final double x = this.getX() - aboutX;
        final double z = this.getZ() - aboutZ;
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x2 = x * cos - z * sin;
        final double z2 = x * sin + z * cos;
        return at(x2 + aboutX + translateX, this.getY(), z2 + aboutZ + translateZ);
    }
    
    public double toPitch() {
        final double x = this.getX();
        final double z = this.getZ();
        if (x == 0.0 && z == 0.0) {
            return (this.getY() > 0.0) ? -90.0 : 90.0;
        }
        final double x2 = x * x;
        final double z2 = z * z;
        final double xz = Math.sqrt(x2 + z2);
        return Math.toDegrees(Math.atan(-this.getY() / xz));
    }
    
    public double toYaw() {
        final double x = this.getX();
        final double z = this.getZ();
        final double t = Math.atan2(-x, z);
        final double tau = 6.283185307179586;
        return Math.toDegrees((t + tau) % tau);
    }
    
    public Vector3 getMinimum(final Vector3 v2) {
        return at(Math.min(this.getX(), v2.getX()), Math.min(this.getY(), v2.getY()), Math.min(this.getZ(), v2.getZ()));
    }
    
    public Vector3 getMaximum(final Vector3 v2) {
        return at(Math.max(this.getX(), v2.getX()), Math.max(this.getY(), v2.getY()), Math.max(this.getZ(), v2.getZ()));
    }
    
    public static BlockVector3 toBlockPoint(final double x, final double y, final double z) {
        return BlockVector3.at(x, y, z);
    }
    
    public BlockVector3 toBlockPoint() {
        return toBlockPoint(this.getX(), this.getY(), this.getZ());
    }
    
    public Vector2 toVector2() {
        return Vector2.at(this.getX(), this.getZ());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Vector3)) {
            return false;
        }
        final Vector3 other = (Vector3)obj;
        return other.getX() == this.getX() && other.getY() == this.getY() && other.getZ() == this.getZ();
    }
    
    public boolean equalsFuzzy(final Vector3 other) {
        return this.equals(other) || (Math.abs(this.getX() - other.getX()) <= 1.0E-6 && Math.abs(this.getY() - other.getY()) <= 1.0E-6 && Math.abs(this.getZ() - other.getZ()) <= 1.0E-6);
    }
    
    @Override
    public int hashCode() {
        return (int)this.getX() ^ (int)this.getZ() << 12 ^ (int)this.getY() << 24;
    }
    
    @Override
    public String toString() {
        final String x = (this.getX() == this.getBlockX()) ? ("" + this.getBlockX()) : ("" + this.getX());
        final String y = (this.getY() == this.getBlockY()) ? ("" + this.getBlockY()) : ("" + this.getY());
        final String z = (this.getZ() == this.getBlockZ()) ? ("" + this.getBlockZ()) : ("" + this.getZ());
        return "(" + x + ", " + y + ", " + z;
    }
    
    public String toParserString() {
        return this.getX() + "," + this.getY() + "," + this.getZ();
    }
    
    static {
        ZERO = at(0.0, 0.0, 0.0);
        UNIT_X = at(1.0, 0.0, 0.0);
        UNIT_Y = at(0.0, 1.0, 0.0);
        UNIT_Z = at(0.0, 0.0, 1.0);
        ONE = at(1.0, 1.0, 1.0);
    }
    
    private static final class YzxOrderComparator
    {
        private static final Comparator<Vector3> YZX_ORDER;
        
        static {
            YZX_ORDER = ((a, b) -> ComparisonChain.start().compare(a.getY(), b.getY()).compare(a.getZ(), b.getZ()).compare(a.getX(), b.getX()).result());
        }
    }
}
