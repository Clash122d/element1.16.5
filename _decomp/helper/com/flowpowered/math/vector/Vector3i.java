// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector3i implements Vectori, Comparable<Vector3i>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector3i ZERO;
    public static final Vector3i UNIT_X;
    public static final Vector3i UNIT_Y;
    public static final Vector3i UNIT_Z;
    public static final Vector3i ONE;
    public static final Vector3i RIGHT;
    public static final Vector3i UP;
    public static final Vector3i FORWARD;
    private final int x;
    private final int y;
    private final int z;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector3i() {
        this(0, 0, 0);
    }
    
    public Vector3i(final Vector2i v) {
        this(v, 0);
    }
    
    public Vector3i(final Vector2i v, final double z) {
        this(v, GenericMath.floor(z));
    }
    
    public Vector3i(final Vector2i v, final int z) {
        this(v.getX(), v.getY(), z);
    }
    
    public Vector3i(final Vector3i v) {
        this(v.x, v.y, v.z);
    }
    
    public Vector3i(final Vector4i v) {
        this(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3i(final VectorNi v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0);
    }
    
    public Vector3i(final double x, final double y, final double z) {
        this(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i(final int x, final int y, final int z) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public Vector3i add(final Vector3i v) {
        return this.add(v.x, v.y, v.z);
    }
    
    public Vector3i add(final double x, final double y, final double z) {
        return this.add(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i add(final int x, final int y, final int z) {
        return new Vector3i(this.x + x, this.y + y, this.z + z);
    }
    
    public Vector3i sub(final Vector3i v) {
        return this.sub(v.x, v.y, v.z);
    }
    
    public Vector3i sub(final double x, final double y, final double z) {
        return this.sub(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i sub(final int x, final int y, final int z) {
        return new Vector3i(this.x - x, this.y - y, this.z - z);
    }
    
    public Vector3i mul(final double a) {
        return this.mul(GenericMath.floor(a));
    }
    
    @Override
    public Vector3i mul(final int a) {
        return this.mul(a, a, a);
    }
    
    public Vector3i mul(final Vector3i v) {
        return this.mul(v.x, v.y, v.z);
    }
    
    public Vector3i mul(final double x, final double y, final double z) {
        return this.mul(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i mul(final int x, final int y, final int z) {
        return new Vector3i(this.x * x, this.y * y, this.z * z);
    }
    
    public Vector3i div(final double a) {
        return this.div(GenericMath.floor(a));
    }
    
    @Override
    public Vector3i div(final int a) {
        return this.div(a, a, a);
    }
    
    public Vector3i div(final Vector3i v) {
        return this.div(v.x, v.y, v.z);
    }
    
    public Vector3i div(final double x, final double y, final double z) {
        return this.div(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i div(final int x, final int y, final int z) {
        return new Vector3i(this.x / x, this.y / y, this.z / z);
    }
    
    public int dot(final Vector3i v) {
        return this.dot(v.x, v.y, v.z);
    }
    
    public int dot(final double x, final double y, final double z) {
        return this.dot(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public int dot(final int x, final int y, final int z) {
        return this.x * x + this.y * y + this.z * z;
    }
    
    public Vector3i project(final Vector3i v) {
        return this.project(v.x, v.y, v.z);
    }
    
    public Vector3i project(final double x, final double y, final double z) {
        return this.project(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i project(final int x, final int y, final int z) {
        final int lengthSquared = x * x + y * y + z * z;
        if (lengthSquared == 0) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final float a = this.dot(x, y, z) / (float)lengthSquared;
        return new Vector3i(a * x, a * y, a * z);
    }
    
    public Vector3i cross(final Vector3i v) {
        return this.cross(v.x, v.y, v.z);
    }
    
    public Vector3i cross(final double x, final double y, final double z) {
        return this.cross(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i cross(final int x, final int y, final int z) {
        return new Vector3i(this.y * z - this.z * y, this.z * x - this.x * z, this.x * y - this.y * x);
    }
    
    public Vector3i pow(final double pow) {
        return this.pow(GenericMath.floor(pow));
    }
    
    @Override
    public Vector3i pow(final int power) {
        return new Vector3i(Math.pow(this.x, power), Math.pow(this.y, power), Math.pow(this.z, power));
    }
    
    @Override
    public Vector3i abs() {
        return new Vector3i(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z));
    }
    
    @Override
    public Vector3i negate() {
        return new Vector3i(-this.x, -this.y, -this.z);
    }
    
    public Vector3i min(final Vector3i v) {
        return this.min(v.x, v.y, v.z);
    }
    
    public Vector3i min(final double x, final double y, final double z) {
        return this.min(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i min(final int x, final int y, final int z) {
        return new Vector3i(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z));
    }
    
    public Vector3i max(final Vector3i v) {
        return this.max(v.x, v.y, v.z);
    }
    
    public Vector3i max(final double x, final double y, final double z) {
        return this.max(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public Vector3i max(final int x, final int y, final int z) {
        return new Vector3i(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z));
    }
    
    public int distanceSquared(final Vector3i v) {
        return this.distanceSquared(v.x, v.y, v.z);
    }
    
    public int distanceSquared(final double x, final double y, final double z) {
        return this.distanceSquared(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public int distanceSquared(final int x, final int y, final int z) {
        final int dx = this.x - x;
        final int dy = this.y - y;
        final int dz = this.z - z;
        return dx * dx + dy * dy + dz * dz;
    }
    
    public float distance(final Vector3i v) {
        return this.distance(v.x, v.y, v.z);
    }
    
    public float distance(final double x, final double y, final double z) {
        return this.distance(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z));
    }
    
    public float distance(final int x, final int y, final int z) {
        return (float)Math.sqrt(this.distanceSquared(x, y, z));
    }
    
    @Override
    public int lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        return (this.x < this.y) ? ((this.x < this.z) ? 0 : 2) : ((this.y < this.z) ? 1 : 2);
    }
    
    @Override
    public int getMaxAxis() {
        return (this.x < this.y) ? ((this.y < this.z) ? 2 : 1) : ((this.x < this.z) ? 2 : 0);
    }
    
    public Vector2i toVector2() {
        return new Vector2i(this);
    }
    
    public Vector2i toVector2(final boolean useZ) {
        return new Vector2i(this.x, useZ ? this.z : this.y);
    }
    
    public Vector4i toVector4() {
        return this.toVector4(0);
    }
    
    public Vector4i toVector4(final double w) {
        return this.toVector4(GenericMath.floor(w));
    }
    
    public Vector4i toVector4(final int w) {
        return new Vector4i(this, w);
    }
    
    public VectorNi toVectorN() {
        return new VectorNi(this);
    }
    
    @Override
    public int[] toArray() {
        return new int[] { this.x, this.y, this.z };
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
        return new Vector3f((float)this.x, (float)this.y, (float)this.z);
    }
    
    @Override
    public Vector3d toDouble() {
        return new Vector3d((float)this.x, (float)this.y, (float)this.z);
    }
    
    @Override
    public int compareTo(final Vector3i v) {
        return this.lengthSquared() - v.lengthSquared();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector3i)) {
            return false;
        }
        final Vector3i vector3 = (Vector3i)o;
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
    
    public Vector3i clone() {
        return new Vector3i(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ")";
    }
    
    public static Vector3i from(final int n) {
        return (n == 0) ? Vector3i.ZERO : new Vector3i(n, n, n);
    }
    
    public static Vector3i from(final int x, final int y, final int z) {
        return (x == 0 && y == 0 && z == 0) ? Vector3i.ZERO : new Vector3i(x, y, z);
    }
    
    static {
        ZERO = new Vector3i(0, 0, 0);
        UNIT_X = new Vector3i(1, 0, 0);
        UNIT_Y = new Vector3i(0, 1, 0);
        UNIT_Z = new Vector3i(0, 0, 1);
        ONE = new Vector3i(1, 1, 1);
        RIGHT = Vector3i.UNIT_X;
        UP = Vector3i.UNIT_Y;
        FORWARD = Vector3i.UNIT_Z;
    }
}
