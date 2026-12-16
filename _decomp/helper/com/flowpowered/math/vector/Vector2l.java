// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector2l implements Vectorl, Comparable<Vector2l>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector2l ZERO;
    public static final Vector2l UNIT_X;
    public static final Vector2l UNIT_Y;
    public static final Vector2l ONE;
    private final long x;
    private final long y;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector2l() {
        this(0L, 0L);
    }
    
    public Vector2l(final Vector2l v) {
        this(v.x, v.y);
    }
    
    public Vector2l(final Vector3l v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2l(final Vector4l v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2l(final VectorNl v) {
        this(v.get(0), v.get(1));
    }
    
    public Vector2l(final double x, final double y) {
        this(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l(final long x, final long y) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
    }
    
    public long getX() {
        return this.x;
    }
    
    public long getY() {
        return this.y;
    }
    
    public Vector2l add(final Vector2l v) {
        return this.add(v.x, v.y);
    }
    
    public Vector2l add(final double x, final double y) {
        return this.add(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l add(final long x, final long y) {
        return new Vector2l(this.x + x, this.y + y);
    }
    
    public Vector2l sub(final Vector2l v) {
        return this.sub(v.x, v.y);
    }
    
    public Vector2l sub(final double x, final double y) {
        return this.sub(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l sub(final long x, final long y) {
        return new Vector2l(this.x - x, this.y - y);
    }
    
    public Vector2l mul(final double a) {
        return this.mul(GenericMath.floorl(a));
    }
    
    @Override
    public Vector2l mul(final long a) {
        return this.mul(a, a);
    }
    
    public Vector2l mul(final Vector2l v) {
        return this.mul(v.x, v.y);
    }
    
    public Vector2l mul(final double x, final double y) {
        return this.mul(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l mul(final long x, final long y) {
        return new Vector2l(this.x * x, this.y * y);
    }
    
    public Vector2l div(final double a) {
        return this.div(GenericMath.floorl(a));
    }
    
    @Override
    public Vector2l div(final long a) {
        return this.div(a, a);
    }
    
    public Vector2l div(final Vector2l v) {
        return this.div(v.x, v.y);
    }
    
    public Vector2l div(final double x, final double y) {
        return this.div(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l div(final long x, final long y) {
        return new Vector2l(this.x / x, this.y / y);
    }
    
    public long dot(final Vector2l v) {
        return this.dot(v.x, v.y);
    }
    
    public long dot(final double x, final double y) {
        return this.dot(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public long dot(final long x, final long y) {
        return this.x * x + this.y * y;
    }
    
    public Vector2l project(final Vector2l v) {
        return this.project(v.x, v.y);
    }
    
    public Vector2l project(final double x, final double y) {
        return this.project(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l project(final long x, final long y) {
        final long lengthSquared = x * x + y * y;
        if (lengthSquared == 0L) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final double a = this.dot(x, y) / (double)lengthSquared;
        return new Vector2l(a * x, a * y);
    }
    
    public Vector2l pow(final double pow) {
        return this.pow(GenericMath.floorl(pow));
    }
    
    @Override
    public Vector2l pow(final long power) {
        return new Vector2l(Math.pow((double)this.x, (double)power), Math.pow((double)this.y, (double)power));
    }
    
    @Override
    public Vector2l abs() {
        return new Vector2l(Math.abs(this.x), Math.abs(this.y));
    }
    
    @Override
    public Vector2l negate() {
        return new Vector2l(-this.x, -this.y);
    }
    
    public Vector2l min(final Vector2l v) {
        return this.min(v.x, v.y);
    }
    
    public Vector2l min(final double x, final double y) {
        return this.min(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l min(final long x, final long y) {
        return new Vector2l(Math.min(this.x, x), Math.min(this.y, y));
    }
    
    public Vector2l max(final Vector2l v) {
        return this.max(v.x, v.y);
    }
    
    public Vector2l max(final double x, final double y) {
        return this.max(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public Vector2l max(final long x, final long y) {
        return new Vector2l(Math.max(this.x, x), Math.max(this.y, y));
    }
    
    public long distanceSquared(final Vector2l v) {
        return this.distanceSquared(v.x, v.y);
    }
    
    public long distanceSquared(final double x, final double y) {
        return this.distanceSquared(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public long distanceSquared(final long x, final long y) {
        final long dx = this.x - x;
        final long dy = this.y - y;
        return dx * dx + dy * dy;
    }
    
    public double distance(final Vector2l v) {
        return this.distance(v.x, v.y);
    }
    
    public double distance(final double x, final double y) {
        return this.distance(GenericMath.floorl(x), GenericMath.floorl(y));
    }
    
    public double distance(final long x, final long y) {
        return Math.sqrt((double)this.distanceSquared(x, y));
    }
    
    @Override
    public long lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }
    
    @Override
    public double length() {
        return Math.sqrt((double)this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        return (this.x >= this.y) ? 1 : 0;
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x <= this.y) ? 1 : 0;
    }
    
    public Vector3l toVector3() {
        return this.toVector3(0L);
    }
    
    public Vector3l toVector3(final double z) {
        return this.toVector3(GenericMath.floorl(z));
    }
    
    public Vector3l toVector3(final long z) {
        return new Vector3l(this, z);
    }
    
    public Vector4l toVector4() {
        return this.toVector4(0L, 0L);
    }
    
    public Vector4l toVector4(final double z, final double w) {
        return this.toVector4(GenericMath.floorl(z), GenericMath.floorl(w));
    }
    
    public Vector4l toVector4(final long z, final long w) {
        return new Vector4l(this, z, w);
    }
    
    public VectorNl toVectorN() {
        return new VectorNl(this);
    }
    
    @Override
    public long[] toArray() {
        return new long[] { this.x, this.y };
    }
    
    @Override
    public Vector2i toInt() {
        return new Vector2i((double)this.x, (double)this.y);
    }
    
    @Override
    public Vector2l toLong() {
        return new Vector2l(this.x, this.y);
    }
    
    @Override
    public Vector2f toFloat() {
        return new Vector2f((float)this.x, (float)this.y);
    }
    
    @Override
    public Vector2d toDouble() {
        return new Vector2d((float)this.x, (float)this.y);
    }
    
    @Override
    public int compareTo(final Vector2l v) {
        return (int)(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector2l)) {
            return false;
        }
        final Vector2l vector2 = (Vector2l)o;
        return vector2.x == this.x && vector2.y == this.y;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            final int result = (this.x != 0.0f) ? HashFunctions.hash(this.x) : 0;
            this.hashCode = 31 * result + ((this.y != 0.0f) ? HashFunctions.hash(this.y) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Vector2l clone() {
        return new Vector2l(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    public static Vector2l from(final long n) {
        return (n == 0L) ? Vector2l.ZERO : new Vector2l(n, n);
    }
    
    public static Vector2l from(final long x, final long y) {
        return (x == 0L && y == 0L) ? Vector2l.ZERO : new Vector2l(x, y);
    }
    
    static {
        ZERO = new Vector2l(0L, 0L);
        UNIT_X = new Vector2l(1L, 0L);
        UNIT_Y = new Vector2l(0L, 1L);
        ONE = new Vector2l(1L, 1L);
    }
}
