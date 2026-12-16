// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector4l implements Vectorl, Comparable<Vector4l>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector4l ZERO;
    public static final Vector4l UNIT_X;
    public static final Vector4l UNIT_Y;
    public static final Vector4l UNIT_Z;
    public static final Vector4l UNIT_W;
    public static final Vector4l ONE;
    private final long x;
    private final long y;
    private final long z;
    private final long w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector4l() {
        this(0L, 0L, 0L, 0L);
    }
    
    public Vector4l(final Vector2l v) {
        this(v, 0L, 0L);
    }
    
    public Vector4l(final Vector2l v, final double z, final double w) {
        this(v, GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l(final Vector2l v, final long z, final long w) {
        this(v.getX(), v.getY(), z, w);
    }
    
    public Vector4l(final Vector3l v) {
        this(v, 0L);
    }
    
    public Vector4l(final Vector3l v, final double w) {
        this(v, GenericMath.floorl(w));
    }
    
    public Vector4l(final Vector3l v, final long w) {
        this(v.getX(), v.getY(), v.getZ(), w);
    }
    
    public Vector4l(final Vector4l v) {
        this(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l(final VectorNl v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0L, (v.size() > 3) ? v.get(3) : 0L);
    }
    
    public Vector4l(final double x, final double y, final double z, final double w) {
        this(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l(final long x, final long y, final long z, final long w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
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
    
    public long getW() {
        return this.w;
    }
    
    public Vector4l add(final Vector4l v) {
        return this.add(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l add(final double x, final double y, final double z, final double w) {
        return this.add(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l add(final long x, final long y, final long z, final long w) {
        return new Vector4l(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Vector4l sub(final Vector4l v) {
        return this.sub(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l sub(final double x, final double y, final double z, final double w) {
        return this.sub(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l sub(final long x, final long y, final long z, final long w) {
        return new Vector4l(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Vector4l mul(final double a) {
        return this.mul(GenericMath.floorl(a));
    }
    
    @Override
    public Vector4l mul(final long a) {
        return this.mul(a, a, a, a);
    }
    
    public Vector4l mul(final Vector4l v) {
        return this.mul(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l mul(final double x, final double y, final double z, final double w) {
        return this.mul(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l mul(final long x, final long y, final long z, final long w) {
        return new Vector4l(this.x * x, this.y * y, this.z * z, this.w * w);
    }
    
    public Vector4l div(final double a) {
        return this.div(GenericMath.floorl(a));
    }
    
    @Override
    public Vector4l div(final long a) {
        return this.div(a, a, a, a);
    }
    
    public Vector4l div(final Vector4l v) {
        return this.div(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l div(final double x, final double y, final double z, final double w) {
        return this.div(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l div(final long x, final long y, final long z, final long w) {
        return new Vector4l(this.x / x, this.y / y, this.z / z, this.w / w);
    }
    
    public long dot(final Vector4l v) {
        return this.dot(v.x, v.y, v.z, v.w);
    }
    
    public long dot(final double x, final double y, final double z, final double w) {
        return this.dot(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public long dot(final long x, final long y, final long z, final long w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector4l project(final Vector4l v) {
        return this.project(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l project(final double x, final double y, final double z, final double w) {
        return this.project(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l project(final long x, final long y, final long z, final long w) {
        final long lengthSquared = x * x + y * y + z * z + w * w;
        if (lengthSquared == 0L) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y, z, w) / (double)lengthSquared;
        return new Vector4l(a * x, a * y, a * z, a * w);
    }
    
    public Vector4l pow(final double pow) {
        return this.pow(GenericMath.floorl(pow));
    }
    
    @Override
    public Vector4l pow(final long power) {
        return new Vector4l(Math.pow((double)this.x, (double)power), Math.pow((double)this.y, (double)power), Math.pow((double)this.z, (double)power), Math.pow((double)this.w, (double)power));
    }
    
    @Override
    public Vector4l abs() {
        return new Vector4l(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z), Math.abs(this.w));
    }
    
    @Override
    public Vector4l negate() {
        return new Vector4l(-this.x, -this.y, -this.z, -this.w);
    }
    
    public Vector4l min(final Vector4l v) {
        return this.min(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l min(final double x, final double y, final double z, final double w) {
        return this.min(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l min(final long x, final long y, final long z, final long w) {
        return new Vector4l(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w));
    }
    
    public Vector4l max(final Vector4l v) {
        return this.max(v.x, v.y, v.z, v.w);
    }
    
    public Vector4l max(final double x, final double y, final double z, final double w) {
        return this.max(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l max(final long x, final long y, final long z, final long w) {
        return new Vector4l(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w));
    }
    
    public long distanceSquared(final Vector4l v) {
        return this.distanceSquared(v.x, v.y, v.z, v.w);
    }
    
    public long distanceSquared(final double x, final double y, final double z, final double w) {
        return this.distanceSquared(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public long distanceSquared(final long x, final long y, final long z, final long w) {
        final long dx = this.x - x;
        final long dy = this.y - y;
        final long dz = this.z - z;
        final long dw = this.w - w;
        return dx * dx + dy * dy + dz * dz + dw * dw;
    }
    
    public double distance(final Vector4l v) {
        return this.distance(v.x, v.y, v.z, v.w);
    }
    
    public double distance(final double x, final double y, final double z, final double w) {
        return this.distance(GenericMath.floorl(x), GenericMath.floorl(y), GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public double distance(final long x, final long y, final long z, final long w) {
        return Math.sqrt((double)this.distanceSquared(x, y, z, w));
    }
    
    @Override
    public long lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }
    
    @Override
    public double length() {
        return Math.sqrt((double)this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        long value = this.x;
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
        long value = this.x;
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
    
    public Vector2l toVector2() {
        return new Vector2l(this);
    }
    
    public Vector3l toVector3() {
        return new Vector3l(this);
    }
    
    public VectorNl toVectorN() {
        return new VectorNl(this);
    }
    
    @Override
    public long[] toArray() {
        return new long[] { this.x, this.y, this.z, this.w };
    }
    
    @Override
    public Vector4i toInt() {
        return new Vector4i((double)this.x, (double)this.y, (double)this.z, (double)this.w);
    }
    
    @Override
    public Vector4l toLong() {
        return new Vector4l(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public Vector4f toFloat() {
        return new Vector4f((float)this.x, (float)this.y, (float)this.z, (float)this.w);
    }
    
    @Override
    public Vector4d toDouble() {
        return new Vector4d((float)this.x, (float)this.y, (float)this.z, (float)this.w);
    }
    
    @Override
    public int compareTo(final Vector4l v) {
        return (int)(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector4l)) {
            return false;
        }
        final Vector4l vector4 = (Vector4l)o;
        return vector4.x == this.x && vector4.y == this.y && vector4.z == this.z && vector4.w == this.w;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            int result = (this.x != 0.0f) ? HashFunctions.hash(this.x) : 0;
            result = 31 * result + ((this.y != 0.0f) ? HashFunctions.hash(this.y) : 0);
            result = 31 * result + ((this.z != 0.0f) ? HashFunctions.hash(this.z) : 0);
            this.hashCode = 31 * result + ((this.w != 0.0f) ? HashFunctions.hash(this.w) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector4l clone() {
        return new Vector4l(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Vector4l from(final long n) {
        return (n == 0L) ? Vector4l.ZERO : new Vector4l(n, n, n, n);
    }
    
    public static Vector4l from(final long x, final long y, final long z, final long w) {
        return (x == 0L && y == 0L && z == 0L && w == 0L) ? Vector4l.ZERO : new Vector4l(x, y, z, w);
    }
    
    static {
        ZERO = new Vector4l(0L, 0L, 0L, 0L);
        UNIT_X = new Vector4l(1L, 0L, 0L, 0L);
        UNIT_Y = new Vector4l(0L, 1L, 0L, 0L);
        UNIT_Z = new Vector4l(0L, 0L, 1L, 0L);
        UNIT_W = new Vector4l(0L, 0L, 0L, 1L);
        ONE = new Vector4l(1L, 1L, 1L, 1L);
    }
}
