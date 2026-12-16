// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector4d implements Vectord, Comparable<Vector4d>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector4d ZERO;
    public static final Vector4d UNIT_X;
    public static final Vector4d UNIT_Y;
    public static final Vector4d UNIT_Z;
    public static final Vector4d UNIT_W;
    public static final Vector4d ONE;
    private final double x;
    private final double y;
    private final double z;
    private final double w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector4d() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }
    
    public Vector4d(final Vector2d v) {
        this(v, 0.0f, 0.0f);
    }
    
    public Vector4d(final Vector2d v, final float z, final float w) {
        this(v, z, (double)w);
    }
    
    public Vector4d(final Vector2d v, final double z, final double w) {
        this(v.getX(), v.getY(), z, w);
    }
    
    public Vector4d(final Vector3d v) {
        this(v, 0.0f);
    }
    
    public Vector4d(final Vector3d v, final float w) {
        this(v, (double)w);
    }
    
    public Vector4d(final Vector3d v, final double w) {
        this(v.getX(), v.getY(), v.getZ(), w);
    }
    
    public Vector4d(final Vector4d v) {
        this(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d(final VectorNd v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0.0, (v.size() > 3) ? v.get(3) : 0.0);
    }
    
    public Vector4d(final float x, final float y, final float z, final float w) {
        this(x, y, z, (double)w);
    }
    
    public Vector4d(final double x, final double y, final double z, final double w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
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
    
    public double getW() {
        return this.w;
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
    
    public int getFloorW() {
        return GenericMath.floor(this.w);
    }
    
    public Vector4d add(final Vector4d v) {
        return this.add(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d add(final float x, final float y, final float z, final float w) {
        return this.add(x, y, z, (double)w);
    }
    
    public Vector4d add(final double x, final double y, final double z, final double w) {
        return new Vector4d(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Vector4d sub(final Vector4d v) {
        return this.sub(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d sub(final float x, final float y, final float z, final float w) {
        return this.sub(x, y, z, (double)w);
    }
    
    public Vector4d sub(final double x, final double y, final double z, final double w) {
        return new Vector4d(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Vector4d mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Vector4d mul(final double a) {
        return this.mul(a, a, a, a);
    }
    
    public Vector4d mul(final Vector4d v) {
        return this.mul(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d mul(final float x, final float y, final float z, final float w) {
        return this.mul(x, y, z, (double)w);
    }
    
    public Vector4d mul(final double x, final double y, final double z, final double w) {
        return new Vector4d(this.x * x, this.y * y, this.z * z, this.w * w);
    }
    
    public Vector4d div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Vector4d div(final double a) {
        return this.div(a, a, a, a);
    }
    
    public Vector4d div(final Vector4d v) {
        return this.div(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d div(final float x, final float y, final float z, final float w) {
        return this.div(x, y, z, (double)w);
    }
    
    public Vector4d div(final double x, final double y, final double z, final double w) {
        return new Vector4d(this.x / x, this.y / y, this.z / z, this.w / w);
    }
    
    public double dot(final Vector4d v) {
        return this.dot(v.x, v.y, v.z, v.w);
    }
    
    public double dot(final float x, final float y, final float z, final float w) {
        return this.dot(x, y, z, (double)w);
    }
    
    public double dot(final double x, final double y, final double z, final double w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector4d project(final Vector4d v) {
        return this.project(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d project(final float x, final float y, final float z, final float w) {
        return this.project(x, y, z, (double)w);
    }
    
    public Vector4d project(final double x, final double y, final double z, final double w) {
        final double lengthSquared = x * x + y * y + z * z + w * w;
        if (Math.abs(lengthSquared) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y, z, w) / lengthSquared;
        return new Vector4d(a * x, a * y, a * z, a * w);
    }
    
    public Vector4d pow(final float pow) {
        return this.pow((double)pow);
    }
    
    @Override
    public Vector4d pow(final double power) {
        return new Vector4d(Math.pow(this.x, power), Math.pow(this.y, power), Math.pow(this.z, power), Math.pow(this.w, power));
    }
    
    @Override
    public Vector4d ceil() {
        return new Vector4d(Math.ceil(this.x), Math.ceil(this.y), Math.ceil(this.z), Math.ceil(this.w));
    }
    
    @Override
    public Vector4d floor() {
        return new Vector4d((float)GenericMath.floor(this.x), (float)GenericMath.floor(this.y), (float)GenericMath.floor(this.z), (float)GenericMath.floor(this.w));
    }
    
    @Override
    public Vector4d round() {
        return new Vector4d((float)Math.round(this.x), (float)Math.round(this.y), (float)Math.round(this.z), (float)Math.round(this.w));
    }
    
    @Override
    public Vector4d abs() {
        return new Vector4d(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z), Math.abs(this.w));
    }
    
    @Override
    public Vector4d negate() {
        return new Vector4d(-this.x, -this.y, -this.z, -this.w);
    }
    
    public Vector4d min(final Vector4d v) {
        return this.min(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d min(final float x, final float y, final float z, final float w) {
        return this.min(x, y, z, (double)w);
    }
    
    public Vector4d min(final double x, final double y, final double z, final double w) {
        return new Vector4d(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w));
    }
    
    public Vector4d max(final Vector4d v) {
        return this.max(v.x, v.y, v.z, v.w);
    }
    
    public Vector4d max(final float x, final float y, final float z, final float w) {
        return this.max(x, y, z, (double)w);
    }
    
    public Vector4d max(final double x, final double y, final double z, final double w) {
        return new Vector4d(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w));
    }
    
    public double distanceSquared(final Vector4d v) {
        return this.distanceSquared(v.x, v.y, v.z, v.w);
    }
    
    public double distanceSquared(final float x, final float y, final float z, final float w) {
        return this.distanceSquared(x, y, z, (double)w);
    }
    
    public double distanceSquared(final double x, final double y, final double z, final double w) {
        final double dx = this.x - x;
        final double dy = this.y - y;
        final double dz = this.z - z;
        final double dw = this.w - w;
        return dx * dx + dy * dy + dz * dz + dw * dw;
    }
    
    public double distance(final Vector4d v) {
        return this.distance(v.x, v.y, v.z, v.w);
    }
    
    public double distance(final float x, final float y, final float z, final float w) {
        return this.distance(x, y, z, (double)w);
    }
    
    public double distance(final double x, final double y, final double z, final double w) {
        return Math.sqrt(this.distanceSquared(x, y, z, w));
    }
    
    @Override
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }
    
    @Override
    public double length() {
        return Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Vector4d normalize() {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero vector");
        }
        return new Vector4d(this.x / length, this.y / length, this.z / length, this.w / length);
    }
    
    @Override
    public int getMinAxis() {
        double value = this.x;
        int axis = 0;
        if (this.y < value) {
            value = this.y;
            axis = 1;
        }
        if (this.z < value) {
            value = this.z;
            axis = 2;
        }
        if (this.w < value) {
            axis = 3;
        }
        return axis;
    }
    
    @Override
    public int getMaxAxis() {
        double value = this.x;
        int axis = 0;
        if (this.y > value) {
            value = this.y;
            axis = 1;
        }
        if (this.z > value) {
            value = this.z;
            axis = 2;
        }
        if (this.w > value) {
            axis = 3;
        }
        return axis;
    }
    
    public Vector2d toVector2() {
        return new Vector2d(this);
    }
    
    public Vector3d toVector3() {
        return new Vector3d(this);
    }
    
    public VectorNd toVectorN() {
        return new VectorNd(this);
    }
    
    @Override
    public double[] toArray() {
        return new double[] { this.x, this.y, this.z, this.w };
    }
    
    @Override
    public Vector4i toInt() {
        return new Vector4i(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public Vector4l toLong() {
        return new Vector4l(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public Vector4f toFloat() {
        return new Vector4f(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public Vector4d toDouble() {
        return new Vector4d(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public int compareTo(final Vector4d v) {
        return (int)Math.signum(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector4d)) {
            return false;
        }
        final Vector4d vector4 = (Vector4d)o;
        return Double.compare(vector4.w, this.w) == 0 && Double.compare(vector4.x, this.x) == 0 && Double.compare(vector4.y, this.y) == 0 && Double.compare(vector4.z, this.z) == 0;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            int result = (this.x != 0.0) ? HashFunctions.hash(this.x) : 0;
            result = 31 * result + ((this.y != 0.0) ? HashFunctions.hash(this.y) : 0);
            result = 31 * result + ((this.z != 0.0) ? HashFunctions.hash(this.z) : 0);
            this.hashCode = 31 * result + ((this.w != 0.0) ? HashFunctions.hash(this.w) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector4d clone() {
        return new Vector4d(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Vector4d from(final double n) {
        return (n == 0.0) ? Vector4d.ZERO : new Vector4d(n, n, n, n);
    }
    
    public static Vector4d from(final double x, final double y, final double z, final double w) {
        return (x == 0.0 && y == 0.0 && z == 0.0 && w == 0.0) ? Vector4d.ZERO : new Vector4d(x, y, z, w);
    }
    
    static {
        ZERO = new Vector4d(0.0f, 0.0f, 0.0f, 0.0f);
        UNIT_X = new Vector4d(1.0f, 0.0f, 0.0f, 0.0f);
        UNIT_Y = new Vector4d(0.0f, 1.0f, 0.0f, 0.0f);
        UNIT_Z = new Vector4d(0.0f, 0.0f, 1.0f, 0.0f);
        UNIT_W = new Vector4d(0.0f, 0.0f, 0.0f, 1.0f);
        ONE = new Vector4d(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
