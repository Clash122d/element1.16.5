// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.TrigMath;
import java.util.Random;
import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector2d implements Vectord, Comparable<Vector2d>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector2d ZERO;
    public static final Vector2d UNIT_X;
    public static final Vector2d UNIT_Y;
    public static final Vector2d ONE;
    private final double x;
    private final double y;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector2d() {
        this(0.0f, 0.0f);
    }
    
    public Vector2d(final Vector2d v) {
        this(v.x, v.y);
    }
    
    public Vector2d(final Vector3d v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2d(final Vector4d v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2d(final VectorNd v) {
        this(v.get(0), v.get(1));
    }
    
    public Vector2d(final float x, final float y) {
        this(x, (double)y);
    }
    
    public Vector2d(final double x, final double y) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public int getFloorX() {
        return GenericMath.floor(this.x);
    }
    
    public int getFloorY() {
        return GenericMath.floor(this.y);
    }
    
    public Vector2d add(final Vector2d v) {
        return this.add(v.x, v.y);
    }
    
    public Vector2d add(final float x, final float y) {
        return this.add(x, (double)y);
    }
    
    public Vector2d add(final double x, final double y) {
        return new Vector2d(this.x + x, this.y + y);
    }
    
    public Vector2d sub(final Vector2d v) {
        return this.sub(v.x, v.y);
    }
    
    public Vector2d sub(final float x, final float y) {
        return this.sub(x, (double)y);
    }
    
    public Vector2d sub(final double x, final double y) {
        return new Vector2d(this.x - x, this.y - y);
    }
    
    public Vector2d mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Vector2d mul(final double a) {
        return this.mul(a, a);
    }
    
    public Vector2d mul(final Vector2d v) {
        return this.mul(v.x, v.y);
    }
    
    public Vector2d mul(final float x, final float y) {
        return this.mul(x, (double)y);
    }
    
    public Vector2d mul(final double x, final double y) {
        return new Vector2d(this.x * x, this.y * y);
    }
    
    public Vector2d div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Vector2d div(final double a) {
        return this.div(a, a);
    }
    
    public Vector2d div(final Vector2d v) {
        return this.div(v.x, v.y);
    }
    
    public Vector2d div(final float x, final float y) {
        return this.div(x, (double)y);
    }
    
    public Vector2d div(final double x, final double y) {
        return new Vector2d(this.x / x, this.y / y);
    }
    
    public double dot(final Vector2d v) {
        return this.dot(v.x, v.y);
    }
    
    public double dot(final float x, final float y) {
        return this.dot(x, (double)y);
    }
    
    public double dot(final double x, final double y) {
        return this.x * x + this.y * y;
    }
    
    public Vector2d project(final Vector2d v) {
        return this.project(v.x, v.y);
    }
    
    public Vector2d project(final float x, final float y) {
        return this.project(x, (double)y);
    }
    
    public Vector2d project(final double x, final double y) {
        final double lengthSquared = x * x + y * y;
        if (Math.abs(lengthSquared) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y) / lengthSquared;
        return new Vector2d(a * x, a * y);
    }
    
    public Vector2d pow(final float pow) {
        return this.pow((double)pow);
    }
    
    @Override
    public Vector2d pow(final double power) {
        return new Vector2d(Math.pow(this.x, power), Math.pow(this.y, power));
    }
    
    @Override
    public Vector2d ceil() {
        return new Vector2d(Math.ceil(this.x), Math.ceil(this.y));
    }
    
    @Override
    public Vector2d floor() {
        return new Vector2d((float)GenericMath.floor(this.x), (float)GenericMath.floor(this.y));
    }
    
    @Override
    public Vector2d round() {
        return new Vector2d((float)Math.round(this.x), (float)Math.round(this.y));
    }
    
    @Override
    public Vector2d abs() {
        return new Vector2d(Math.abs(this.x), Math.abs(this.y));
    }
    
    @Override
    public Vector2d negate() {
        return new Vector2d(-this.x, -this.y);
    }
    
    public Vector2d min(final Vector2d v) {
        return this.min(v.x, v.y);
    }
    
    public Vector2d min(final float x, final float y) {
        return this.min(x, (double)y);
    }
    
    public Vector2d min(final double x, final double y) {
        return new Vector2d(Math.min(this.x, x), Math.min(this.y, y));
    }
    
    public Vector2d max(final Vector2d v) {
        return this.max(v.x, v.y);
    }
    
    public Vector2d max(final float x, final float y) {
        return this.max(x, (double)y);
    }
    
    public Vector2d max(final double x, final double y) {
        return new Vector2d(Math.max(this.x, x), Math.max(this.y, y));
    }
    
    public double distanceSquared(final Vector2d v) {
        return this.distanceSquared(v.x, v.y);
    }
    
    public double distanceSquared(final float x, final float y) {
        return this.distanceSquared(x, (double)y);
    }
    
    public double distanceSquared(final double x, final double y) {
        final double dx = this.x - x;
        final double dy = this.y - y;
        return dx * dx + dy * dy;
    }
    
    public double distance(final Vector2d v) {
        return this.distance(v.x, v.y);
    }
    
    public double distance(final float x, final float y) {
        return this.distance(x, (double)y);
    }
    
    public double distance(final double x, final double y) {
        return Math.sqrt(this.distanceSquared(x, y));
    }
    
    @Override
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }
    
    @Override
    public double length() {
        return Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Vector2d normalize() {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero vector");
        }
        return new Vector2d(this.x / length, this.y / length);
    }
    
    @Override
    public int getMinAxis() {
        return (this.x >= this.y) ? 1 : 0;
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x <= this.y) ? 1 : 0;
    }
    
    public Vector3d toVector3() {
        return this.toVector3(0.0f);
    }
    
    public Vector3d toVector3(final float z) {
        return this.toVector3((double)z);
    }
    
    public Vector3d toVector3(final double z) {
        return new Vector3d(this, z);
    }
    
    public Vector4d toVector4() {
        return this.toVector4(0.0f, 0.0f);
    }
    
    public Vector4d toVector4(final float z, final float w) {
        return this.toVector4(z, (double)w);
    }
    
    public Vector4d toVector4(final double z, final double w) {
        return new Vector4d(this, z, w);
    }
    
    public VectorNd toVectorN() {
        return new VectorNd(this);
    }
    
    @Override
    public double[] toArray() {
        return new double[] { this.x, this.y };
    }
    
    @Override
    public Vector2i toInt() {
        return new Vector2i(this.x, this.y);
    }
    
    @Override
    public Vector2l toLong() {
        return new Vector2l(this.x, this.y);
    }
    
    @Override
    public Vector2f toFloat() {
        return new Vector2f(this.x, this.y);
    }
    
    @Override
    public Vector2d toDouble() {
        return new Vector2d(this.x, this.y);
    }
    
    @Override
    public int compareTo(final Vector2d v) {
        return (int)Math.signum(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector2d)) {
            return false;
        }
        final Vector2d vector2 = (Vector2d)o;
        return Double.compare(vector2.x, this.x) == 0 && Double.compare(vector2.y, this.y) == 0;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            final int result = (this.x != 0.0) ? HashFunctions.hash(this.x) : 0;
            this.hashCode = 31 * result + ((this.y != 0.0) ? HashFunctions.hash(this.y) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector2d clone() {
        return new Vector2d(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    public static Vector2d from(final double n) {
        return (n == 0.0) ? Vector2d.ZERO : new Vector2d(n, n);
    }
    
    public static Vector2d from(final double x, final double y) {
        return (x == 0.0 && y == 0.0) ? Vector2d.ZERO : new Vector2d(x, y);
    }
    
    public static Vector2d createRandomDirection(final Random random) {
        return createDirectionRad(random.nextDouble() * 6.283185307179586);
    }
    
    public static Vector2d createDirectionDeg(final float angle) {
        return createDirectionDeg((double)angle);
    }
    
    public static Vector2d createDirectionDeg(final double angle) {
        return createDirectionRad(Math.toRadians(angle));
    }
    
    public static Vector2d createDirectionRad(final float angle) {
        return createDirectionRad((double)angle);
    }
    
    public static Vector2d createDirectionRad(final double angle) {
        return new Vector2d(TrigMath.cos(angle), TrigMath.sin(angle));
    }
    
    static {
        ZERO = new Vector2d(0.0f, 0.0f);
        UNIT_X = new Vector2d(1.0f, 0.0f);
        UNIT_Y = new Vector2d(0.0f, 1.0f);
        ONE = new Vector2d(1.0f, 1.0f);
    }
}
