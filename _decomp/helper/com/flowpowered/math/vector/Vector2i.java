// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector2i implements Vectori, Comparable<Vector2i>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector2i ZERO;
    public static final Vector2i UNIT_X;
    public static final Vector2i UNIT_Y;
    public static final Vector2i ONE;
    private final int x;
    private final int y;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector2i() {
        this(0, 0);
    }
    
    public Vector2i(final Vector2i v) {
        this(v.x, v.y);
    }
    
    public Vector2i(final Vector3i v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2i(final Vector4i v) {
        this(v.getX(), v.getY());
    }
    
    public Vector2i(final VectorNi v) {
        this(v.get(0), v.get(1));
    }
    
    public Vector2i(final double x, final double y) {
        this(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i(final int x, final int y) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public Vector2i add(final Vector2i v) {
        return this.add(v.x, v.y);
    }
    
    public Vector2i add(final double x, final double y) {
        return this.add(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i add(final int x, final int y) {
        return new Vector2i(this.x + x, this.y + y);
    }
    
    public Vector2i sub(final Vector2i v) {
        return this.sub(v.x, v.y);
    }
    
    public Vector2i sub(final double x, final double y) {
        return this.sub(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i sub(final int x, final int y) {
        return new Vector2i(this.x - x, this.y - y);
    }
    
    public Vector2i mul(final double a) {
        return this.mul(GenericMath.floor(a));
    }
    
    @Override
    public Vector2i mul(final int a) {
        return this.mul(a, a);
    }
    
    public Vector2i mul(final Vector2i v) {
        return this.mul(v.x, v.y);
    }
    
    public Vector2i mul(final double x, final double y) {
        return this.mul(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i mul(final int x, final int y) {
        return new Vector2i(this.x * x, this.y * y);
    }
    
    public Vector2i div(final double a) {
        return this.div(GenericMath.floor(a));
    }
    
    @Override
    public Vector2i div(final int a) {
        return this.div(a, a);
    }
    
    public Vector2i div(final Vector2i v) {
        return this.div(v.x, v.y);
    }
    
    public Vector2i div(final double x, final double y) {
        return this.div(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i div(final int x, final int y) {
        return new Vector2i(this.x / x, this.y / y);
    }
    
    public int dot(final Vector2i v) {
        return this.dot(v.x, v.y);
    }
    
    public int dot(final double x, final double y) {
        return this.dot(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public int dot(final int x, final int y) {
        return this.x * x + this.y * y;
    }
    
    public Vector2i project(final Vector2i v) {
        return this.project(v.x, v.y);
    }
    
    public Vector2i project(final double x, final double y) {
        return this.project(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i project(final int x, final int y) {
        final int lengthSquared = x * x + y * y;
        if (lengthSquared == 0) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final float a = this.dot(x, y) / (float)lengthSquared;
        return new Vector2i(a * x, a * y);
    }
    
    public Vector2i pow(final double pow) {
        return this.pow(GenericMath.floor(pow));
    }
    
    @Override
    public Vector2i pow(final int power) {
        return new Vector2i(Math.pow(this.x, power), Math.pow(this.y, power));
    }
    
    @Override
    public Vector2i abs() {
        return new Vector2i(Math.abs(this.x), Math.abs(this.y));
    }
    
    @Override
    public Vector2i negate() {
        return new Vector2i(-this.x, -this.y);
    }
    
    public Vector2i min(final Vector2i v) {
        return this.min(v.x, v.y);
    }
    
    public Vector2i min(final double x, final double y) {
        return this.min(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i min(final int x, final int y) {
        return new Vector2i(Math.min(this.x, x), Math.min(this.y, y));
    }
    
    public Vector2i max(final Vector2i v) {
        return this.max(v.x, v.y);
    }
    
    public Vector2i max(final double x, final double y) {
        return this.max(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public Vector2i max(final int x, final int y) {
        return new Vector2i(Math.max(this.x, x), Math.max(this.y, y));
    }
    
    public int distanceSquared(final Vector2i v) {
        return this.distanceSquared(v.x, v.y);
    }
    
    public int distanceSquared(final double x, final double y) {
        return this.distanceSquared(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public int distanceSquared(final int x, final int y) {
        final int dx = this.x - x;
        final int dy = this.y - y;
        return dx * dx + dy * dy;
    }
    
    public float distance(final Vector2i v) {
        return this.distance(v.x, v.y);
    }
    
    public float distance(final double x, final double y) {
        return this.distance(GenericMath.floor(x), GenericMath.floor(y));
    }
    
    public float distance(final int x, final int y) {
        return (float)Math.sqrt(this.distanceSquared(x, y));
    }
    
    @Override
    public int lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        return (this.x >= this.y) ? 1 : 0;
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x <= this.y) ? 1 : 0;
    }
    
    public Vector3i toVector3() {
        return this.toVector3(0);
    }
    
    public Vector3i toVector3(final double z) {
        return this.toVector3(GenericMath.floor(z));
    }
    
    public Vector3i toVector3(final int z) {
        return new Vector3i(this, z);
    }
    
    public Vector4i toVector4() {
        return this.toVector4(0, 0);
    }
    
    public Vector4i toVector4(final double z, final double w) {
        return this.toVector4(GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i toVector4(final int z, final int w) {
        return new Vector4i(this, z, w);
    }
    
    public VectorNi toVectorN() {
        return new VectorNi(this);
    }
    
    @Override
    public int[] toArray() {
        return new int[] { this.x, this.y };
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
        return new Vector2f((float)this.x, (float)this.y);
    }
    
    @Override
    public Vector2d toDouble() {
        return new Vector2d((float)this.x, (float)this.y);
    }
    
    @Override
    public int compareTo(final Vector2i v) {
        return this.lengthSquared() - v.lengthSquared();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector2i)) {
            return false;
        }
        final Vector2i vector2 = (Vector2i)o;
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
    
    public Vector2i clone() {
        return new Vector2i(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    public static Vector2i from(final int n) {
        return (n == 0) ? Vector2i.ZERO : new Vector2i(n, n);
    }
    
    public static Vector2i from(final int x, final int y) {
        return (x == 0 && y == 0) ? Vector2i.ZERO : new Vector2i(x, y);
    }
    
    static {
        ZERO = new Vector2i(0, 0);
        UNIT_X = new Vector2i(1, 0);
        UNIT_Y = new Vector2i(0, 1);
        ONE = new Vector2i(1, 1);
    }
}
