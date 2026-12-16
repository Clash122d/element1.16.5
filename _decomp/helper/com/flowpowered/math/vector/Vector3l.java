// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector3l implements Vectorl, Comparable<Vector3l>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector3l ZERO;
    public static final Vector3l UNIT_X;
    public static final Vector3l UNIT_Y;
    public static final Vector3l UNIT_Z;
    public static final Vector3l ONE;
    public static final Vector3l RIGHT;
    public static final Vector3l UP;
    public static final Vector3l FORWARD;
    private final long x;
    private final long y;
    private final long z;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector3l() {
        this(0L, 0L, 0L);
    }
    
    public Vector3l(final Vector2l v) {
        this(v, 0L);
    }
    
    public Vector3l(final Vector2l v, final double z) {
        this(v, GenericMath.floorl(z));
    }
    
    public Vector3l(final Vector2l v, final long z) {
        this(v.getX(), v.getY(), z);
    }
    
    public Vector3l(final Vector3l v) {
        this(v.x, v.y, v.z);
    }
    
    public Vector3l(final Vector4l v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3l(final VectorNl v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0L);
    }
    
    public Vector3l(final double x, final double y, final double z) {
        this(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l(final long x, final long y, final long z) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public long getX() {
        return this.x;
    }
    
    public long getY() {
        return this.y;
    }
    
    public long getZ() {
        return this.z;
    }
    
    public Vector3l add(final Vector3l v) {
        return this.add(v.x, v.y, v.z);
    }
    
    public Vector3l add(final double x, final double y, final double z) {
        return this.add(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l add(final long x, final long y, final long z) {
        return new Vector3l(this.x + x, this.y + y, this.z + z);
    }
    
    public Vector3l sub(final Vector3l v) {
        return this.sub(v.x, v.y, v.z);
    }
    
    public Vector3l sub(final double x, final double y, final double z) {
        return this.sub(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l sub(final long x, final long y, final long z) {
        return new Vector3l(this.x - x, this.y - y, this.z - z);
    }
    
    public Vector3l mul(final double a) {
        return this.mul(GenericMath.floorl(a));
    }
    
    @Override
    public Vector3l mul(final long a) {
        return this.mul(a, a, a);
    }
    
    public Vector3l mul(final Vector3l v) {
        return this.mul(v.x, v.y, v.z);
    }
    
    public Vector3l mul(final double x, final double y, final double z) {
        return this.mul(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l mul(final long x, final long y, final long z) {
        return new Vector3l(this.x * x, this.y * y, this.z * z);
    }
    
    public Vector3l div(final double a) {
        return this.div(GenericMath.floorl(a));
    }
    
    @Override
    public Vector3l div(final long a) {
        return this.div(a, a, a);
    }
    
    public Vector3l div(final Vector3l v) {
        return this.div(v.x, v.y, v.z);
    }
    
    public Vector3l div(final double x, final double y, final double z) {
        return this.div(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l div(final long x, final long y, final long z) {
        return new Vector3l(this.x / x, this.y / y, this.z / z);
    }
    
    public long dot(final Vector3l v) {
        return this.dot(v.x, v.y, v.z);
    }
    
    public long dot(final double x, final double y, final double z) {
        return this.dot(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public long dot(final long x, final long y, final long z) {
        return this.x * x + this.y * y + this.z * z;
    }
    
    public Vector3l project(final Vector3l v) {
        return this.project(v.x, v.y, v.z);
    }
    
    public Vector3l project(final double x, final double y, final double z) {
        return this.project(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l project(final long x, final long y, final long z) {
        final long lengthSquared = x * x + y * y + z * z;
        if (lengthSquared == 0L) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y, z) / (double)lengthSquared;
        return new Vector3l(a * x, a * y, a * z);
    }
    
    public Vector3l cross(final Vector3l v) {
        return this.cross(v.x, v.y, v.z);
    }
    
    public Vector3l cross(final double x, final double y, final double z) {
        return this.cross(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l cross(final long x, final long y, final long z) {
        return new Vector3l(this.y * z - this.z * y, this.z * x - this.x * z, this.x * y - this.y * x);
    }
    
    public Vector3l pow(final double pow) {
        return this.pow(GenericMath.floorl(pow));
    }
    
    @Override
    public Vector3l pow(final long power) {
        return new Vector3l(Math.pow((double)this.x, (double)power), Math.pow((double)this.y, (double)power), Math.pow((double)this.z, (double)power));
    }
    
    @Override
    public Vector3l abs() {
        return new Vector3l(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Override
    public Vector3l negate() {
        return new Vector3l(-this.x, -this.y, -this.z);
    }
    
    public Vector3l min(final Vector3l v) {
        return this.min(v.x, v.y, v.z);
    }
    
    public Vector3l min(final double x, final double y, final double z) {
        return this.min(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l min(final long x, final long y, final long z) {
        return new Vector3l(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z));
    }
    
    public Vector3l max(final Vector3l v) {
        return this.max(v.x, v.y, v.z);
    }
    
    public Vector3l max(final double x, final double y, final double z) {
        return this.max(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public Vector3l max(final long x, final long y, final long z) {
        return new Vector3l(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z));
    }
    
    public long distanceSquared(final Vector3l v) {
        return this.distanceSquared(v.x, v.y, v.z);
    }
    
    public long distanceSquared(final double x, final double y, final double z) {
        return this.distanceSquared(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public long distanceSquared(final long x, final long y, final long z) {
        final long dx = this.x - x;
        final long dy = this.y - y;
        final long dz = this.z - z;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public double distance(final Vector3l v) {
        return this.distance(v.x, v.y, v.z);
    }
    
    public double distance(final double x, final double y, final double z) {
        return this.distance(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z));
    }
    
    public double distance(final long x, final long y, final long z) {
        return Math.sqrt((double)this.distanceSquared(x, y, z));
    }
    
    @Override
    public long lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    @Override
    public double length() {
        return Math.sqrt((double)this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        return (this.x < this.y) ? ((this.x < this.z) ? 0 : 2) : ((this.y < this.z) ? 1 : 2);
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x < this.y) ? ((this.y < this.z) ? 2 : 1) : ((this.x < this.z) ? 2 : 0);
    }
    
    public Vector2l toVector2() {
        return new Vector2l(this);
    }
    
    public Vector2l toVector2(final boolean useZ) {
        return new Vector2l(this.x, useZ ? this.z : this.y);
    }
    
    public Vector4l toVector4() {
        return this.toVector4(0L);
    }
    
    public Vector4l toVector4(final double w) {
        return this.toVector4(GenericMath.floorl(w));
    }
    
    public Vector4l toVector4(final long w) {
        return new Vector4l(this, w);
    }
    
    public VectorNl toVectorN() {
        return new VectorNl(this);
    }
    
    @Override
    public long[] toArray() {
        return new long[] { this.x, this.y, this.z };
    }
    
    @Override
    public Vector3i toInt() {
        return new Vector3i((double)this.x, (double)this.y, (double)this.z);
    }
    
    @Override
    public Vector3l toLong() {
        return new Vector3l(this.x, this.y, this.z);
    }
    
    @Override
    public Vector3f toFloat() {
        return new Vector3f((float)this.x, (float)this.y, (float)this.z);
    }
    
    @Override
    public Vector3d toDouble() {
        return new Vector3d((float)this.x, (float)this.y, (float)this.z);
    }
    
    @Override
    public int compareTo(final Vector3l v) {
        return (int)(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector3l)) {
            return false;
        }
        final Vector3l vector3 = (Vector3l)o;
        return vector3.x == this.x && vector3.y == this.y && vector3.z == this.z;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            this.hashCode = (HashFunctions.hash(this.x) * 211 + HashFunctions.hash(this.y)) * 97 + HashFunctions.hash(this.z);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector3l clone() {
        return new Vector3l(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ")";
    }
    
    public static Vector3l from(final long n) {
        return (n == 0L) ? Vector3l.ZERO : new Vector3l(n, n, n);
    }
    
    public static Vector3l from(final long x, final long y, final long z) {
        return (x == 0L && y == 0L && z == 0L) ? Vector3l.ZERO : new Vector3l(x, y, z);
    }
    
    static {
        ZERO = new Vector3l(0L, 0L, 0L);
        UNIT_X = new Vector3l(1L, 0L, 0L);
        UNIT_Y = new Vector3l(0L, 1L, 0L);
        UNIT_Z = new Vector3l(0L, 0L, 1L);
        ONE = new Vector3l(1L, 1L, 1L);
        RIGHT = Vector3l.UNIT_X;
        UP = Vector3l.UNIT_Y;
        FORWARD = Vector3l.UNIT_Z;
    }
}
