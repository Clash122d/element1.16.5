// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.TrigMath;
import java.util.Random;
import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector3d implements Vectord, Comparable<Vector3d>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector3d ZERO;
    public static final Vector3d UNIT_X;
    public static final Vector3d UNIT_Y;
    public static final Vector3d UNIT_Z;
    public static final Vector3d ONE;
    public static final Vector3d RIGHT;
    public static final Vector3d UP;
    public static final Vector3d FORWARD;
    private final double x;
    private final double y;
    private final double z;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector3d() {
        this(0.0f, 0.0f, 0.0f);
    }
    
    public Vector3d(final Vector2d v) {
        this(v, 0.0f);
    }
    
    public Vector3d(final Vector2d v, final float z) {
        this(v, (double)z);
    }
    
    public Vector3d(final Vector2d v, final double z) {
        this(v.getX(), v.getY(), z);
    }
    
    public Vector3d(final Vector3d v) {
        this(v.x, v.y, v.z);
    }
    
    public Vector3d(final Vector4d v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3d(final VectorNd v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0.0);
    }
    
    public Vector3d(final float x, final float y, final float z) {
        this(x, y, (double)z);
    }
    
    public Vector3d(final double x, final double y, final double z) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public int getFloorX() {
        return GenericMath.floor(this.x);
    }
    
    public int getFloorY() {
        return GenericMath.floor(this.y);
    }
    
    public int getFloorZ() {
        return GenericMath.floor(this.z);
    }
    
    public Vector3d add(final Vector3d v) {
        return this.add(v.x, v.y, v.z);
    }
    
    public Vector3d add(final float x, final float y, final float z) {
        return this.add(x, y, (double)z);
    }
    
    public Vector3d add(final double x, final double y, final double z) {
        return new Vector3d(this.x + x, this.y + y, this.z + z);
    }
    
    public Vector3d sub(final Vector3d v) {
        return this.sub(v.x, v.y, v.z);
    }
    
    public Vector3d sub(final float x, final float y, final float z) {
        return this.sub(x, y, (double)z);
    }
    
    public Vector3d sub(final double x, final double y, final double z) {
        return new Vector3d(this.x - x, this.y - y, this.z - z);
    }
    
    public Vector3d mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Vector3d mul(final double a) {
        return this.mul(a, a, a);
    }
    
    public Vector3d mul(final Vector3d v) {
        return this.mul(v.x, v.y, v.z);
    }
    
    public Vector3d mul(final float x, final float y, final float z) {
        return this.mul(x, y, (double)z);
    }
    
    public Vector3d mul(final double x, final double y, final double z) {
        return new Vector3d(this.x * x, this.y * y, this.z * z);
    }
    
    public Vector3d div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Vector3d div(final double a) {
        return this.div(a, a, a);
    }
    
    public Vector3d div(final Vector3d v) {
        return this.div(v.x, v.y, v.z);
    }
    
    public Vector3d div(final float x, final float y, final float z) {
        return this.div(x, y, (double)z);
    }
    
    public Vector3d div(final double x, final double y, final double z) {
        return new Vector3d(this.x / x, this.y / y, this.z / z);
    }
    
    public double dot(final Vector3d v) {
        return this.dot(v.x, v.y, v.z);
    }
    
    public double dot(final float x, final float y, final float z) {
        return this.dot(x, y, (double)z);
    }
    
    public double dot(final double x, final double y, final double z) {
        return this.x * x + this.y * y + this.z * z;
    }
    
    public Vector3d project(final Vector3d v) {
        return this.project(v.x, v.y, v.z);
    }
    
    public Vector3d project(final float x, final float y, final float z) {
        return this.project(x, y, (double)z);
    }
    
    public Vector3d project(final double x, final double y, final double z) {
        final double lengthSquared = x * x + y * y + z * z;
        if (Math.abs(lengthSquared) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y, z) / lengthSquared;
        return new Vector3d(a * x, a * y, a * z);
    }
    
    public Vector3d cross(final Vector3d v) {
        return this.cross(v.x, v.y, v.z);
    }
    
    public Vector3d cross(final float x, final float y, final float z) {
        return this.cross(x, y, (double)z);
    }
    
    public Vector3d cross(final double x, final double y, final double z) {
        return new Vector3d(this.y * z - this.z * y, this.z * x - this.x * z, this.x * y - this.y * x);
    }
    
    public Vector3d pow(final float pow) {
        return this.pow((double)pow);
    }
    
    @Override
    public Vector3d pow(final double power) {
        return new Vector3d(Math.pow(this.x, power), Math.pow(this.y, power), Math.pow(this.z, power));
    }
    
    @Override
    public Vector3d ceil() {
        return new Vector3d(Math.ceil(this.x), Math.ceil(this.y), Math.ceil(this.z));
    }
    
    @Override
    public Vector3d floor() {
        return new Vector3d((float)GenericMath.floor(this.x), (float)GenericMath.floor(this.y), (float)GenericMath.floor(this.z));
    }
    
    @Override
    public Vector3d round() {
        return new Vector3d((float)Math.round(this.x), (float)Math.round(this.y), (float)Math.round(this.z));
    }
    
    @Override
    public Vector3d abs() {
        return new Vector3d(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Override
    public Vector3d negate() {
        return new Vector3d(-this.x, -this.y, -this.z);
    }
    
    public Vector3d min(final Vector3d v) {
        return this.min(v.x, v.y, v.z);
    }
    
    public Vector3d min(final float x, final float y, final float z) {
        return this.min(x, y, (double)z);
    }
    
    public Vector3d min(final double x, final double y, final double z) {
        return new Vector3d(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z));
    }
    
    public Vector3d max(final Vector3d v) {
        return this.max(v.x, v.y, v.z);
    }
    
    public Vector3d max(final float x, final float y, final float z) {
        return this.max(x, y, (double)z);
    }
    
    public Vector3d max(final double x, final double y, final double z) {
        return new Vector3d(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z));
    }
    
    public double distanceSquared(final Vector3d v) {
        return this.distanceSquared(v.x, v.y, v.z);
    }
    
    public double distanceSquared(final float x, final float y, final float z) {
        return this.distanceSquared(x, y, (double)z);
    }
    
    public double distanceSquared(final double x, final double y, final double z) {
        final double dx = this.x - x;
        final double dy = this.y - y;
        final double dz = this.z - z;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public double distance(final Vector3d v) {
        return this.distance(v.x, v.y, v.z);
    }
    
    public double distance(final float x, final float y, final float z) {
        return this.distance(x, y, (double)z);
    }
    
    public double distance(final double x, final double y, final double z) {
        return Math.sqrt(this.distanceSquared(x, y, z));
    }
    
    @Override
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    @Override
    public double length() {
        return Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Vector3d normalize() {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero vector");
        }
        return new Vector3d(this.x / length, this.y / length, this.z / length);
    }
    
    @Override
    public int getMinAxis() {
        return (this.x < this.y) ? ((this.x < this.z) ? 0 : 2) : ((this.y < this.z) ? 1 : 2);
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x < this.y) ? ((this.y < this.z) ? 2 : 1) : ((this.x < this.z) ? 2 : 0);
    }
    
    public Vector2d toVector2() {
        return new Vector2d(this);
    }
    
    public Vector2d toVector2(final boolean useZ) {
        return new Vector2d(this.x, useZ ? this.z : this.y);
    }
    
    public Vector4d toVector4() {
        return this.toVector4(0.0f);
    }
    
    public Vector4d toVector4(final float w) {
        return this.toVector4((double)w);
    }
    
    public Vector4d toVector4(final double w) {
        return new Vector4d(this, w);
    }
    
    public VectorNd toVectorN() {
        return new VectorNd(this);
    }
    
    @Override
    public double[] toArray() {
        return new double[] { this.x, this.y, this.z };
    }
    
    @Override
    public Vector3i toInt() {
        return new Vector3i(this.x, this.y, this.z);
    }
    
    @Override
    public Vector3l toLong() {
        return new Vector3l(this.x, this.y, this.z);
    }
    
    @Override
    public Vector3f toFloat() {
        return new Vector3f(this.x, this.y, this.z);
    }
    
    @Override
    public Vector3d toDouble() {
        return new Vector3d(this.x, this.y, this.z);
    }
    
    @Override
    public int compareTo(final Vector3d v) {
        return (int)Math.signum(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector3d)) {
            return false;
        }
        final Vector3d vector3 = (Vector3d)o;
        return Double.compare(vector3.x, this.x) == 0 && Double.compare(vector3.y, this.y) == 0 && Double.compare(vector3.z, this.z) == 0;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            int result = (this.x != 0.0) ? HashFunctions.hash(this.x) : 0;
            result = 31 * result + ((this.y != 0.0) ? HashFunctions.hash(this.y) : 0);
            this.hashCode = 31 * result + ((this.z != 0.0) ? HashFunctions.hash(this.z) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector3d clone() {
        return new Vector3d(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ")";
    }
    
    public static Vector3d from(final double n) {
        return (n == 0.0) ? Vector3d.ZERO : new Vector3d(n, n, n);
    }
    
    public static Vector3d from(final double x, final double y, final double z) {
        return (x == 0.0 && y == 0.0 && z == 0.0) ? Vector3d.ZERO : new Vector3d(x, y, z);
    }
    
    public static Vector3d createRandomDirection(final Random random) {
        return createDirectionRad(random.nextDouble() * 6.283185307179586, random.nextDouble() * 6.283185307179586);
    }
    
    public static Vector3d createDirectionDeg(final float theta, final float phi) {
        return createDirectionDeg(theta, (double)phi);
    }
    
    public static Vector3d createDirectionDeg(final double theta, final double phi) {
        return createDirectionRad(Math.toRadians(theta), Math.toRadians(phi));
    }
    
    public static Vector3d createDirectionRad(final float theta, final float phi) {
        return createDirectionRad(theta, (double)phi);
    }
    
    public static Vector3d createDirectionRad(final double theta, final double phi) {
        final double f = TrigMath.sin(phi);
        return new Vector3d(f * TrigMath.cos(theta), f * TrigMath.sin(theta), TrigMath.cos(phi));
    }
    
    static {
        ZERO = new Vector3d(0.0f, 0.0f, 0.0f);
        UNIT_X = new Vector3d(1.0f, 0.0f, 0.0f);
        UNIT_Y = new Vector3d(0.0f, 1.0f, 0.0f);
        UNIT_Z = new Vector3d(0.0f, 0.0f, 1.0f);
        ONE = new Vector3d(1.0f, 1.0f, 1.0f);
        RIGHT = Vector3d.UNIT_X;
        UP = Vector3d.UNIT_Y;
        FORWARD = Vector3d.UNIT_Z;
    }
}
