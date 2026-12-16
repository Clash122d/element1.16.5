// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector4i implements Vectori, Comparable<Vector4i>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector4i ZERO;
    public static final Vector4i UNIT_X;
    public static final Vector4i UNIT_Y;
    public static final Vector4i UNIT_Z;
    public static final Vector4i UNIT_W;
    public static final Vector4i ONE;
    private final int x;
    private final int y;
    private final int z;
    private final int w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector4i() {
        this(0, 0, 0, 0);
    }
    
    public Vector4i(final Vector2i v) {
        this(v, 0, 0);
    }
    
    public Vector4i(final Vector2i v, final double z, final double w) {
        this(v, GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i(final Vector2i v, final int z, final int w) {
        this(v.getX(), v.getY(), z, w);
    }
    
    public Vector4i(final Vector3i v) {
        this(v, 0);
    }
    
    public Vector4i(final Vector3i v, final double w) {
        this(v, GenericMath.floor(w));
    }
    
    public Vector4i(final Vector3i v, final int w) {
        this(v.getX(), v.getY(), v.getZ(), w);
    }
    
    public Vector4i(final Vector4i v) {
        this(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i(final VectorNi v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0, (v.size() > 3) ? v.get(3) : 0);
    }
    
    public Vector4i(final double x, final double y, final double z, final double w) {
        this(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i(final int x, final int y, final int z, final int w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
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
    
    public int getW() {
        return this.w;
    }
    
    public Vector4i add(final Vector4i v) {
        return this.add(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i add(final double x, final double y, final double z, final double w) {
        return this.add(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i add(final int x, final int y, final int z, final int w) {
        return new Vector4i(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Vector4i sub(final Vector4i v) {
        return this.sub(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i sub(final double x, final double y, final double z, final double w) {
        return this.sub(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i sub(final int x, final int y, final int z, final int w) {
        return new Vector4i(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Vector4i mul(final double a) {
        return this.mul(GenericMath.floor(a));
    }
    
    @Override
    public Vector4i mul(final int a) {
        return this.mul(a, a, a, a);
    }
    
    public Vector4i mul(final Vector4i v) {
        return this.mul(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i mul(final double x, final double y, final double z, final double w) {
        return this.mul(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i mul(final int x, final int y, final int z, final int w) {
        return new Vector4i(this.x * x, this.y * y, this.z * z, this.w * w);
    }
    
    public Vector4i div(final double a) {
        return this.div(GenericMath.floor(a));
    }
    
    @Override
    public Vector4i div(final int a) {
        return this.div(a, a, a, a);
    }
    
    public Vector4i div(final Vector4i v) {
        return this.div(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i div(final double x, final double y, final double z, final double w) {
        return this.div(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i div(final int x, final int y, final int z, final int w) {
        return new Vector4i(this.x / x, this.y / y, this.z / z, this.w / w);
    }
    
    public int dot(final Vector4i v) {
        return this.dot(v.x, v.y, v.z, v.w);
    }
    
    public int dot(final double x, final double y, final double z, final double w) {
        return this.dot(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public int dot(final int x, final int y, final int z, final int w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector4i project(final Vector4i v) {
        return this.project(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i project(final double x, final double y, final double z, final double w) {
        return this.project(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i project(final int x, final int y, final int z, final int w) {
        final int lengthSquared = x * x + y * y + z * z + w * w;
        if (lengthSquared == 0) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final float a = this.dot(x, y, z, w) / (float)lengthSquared;
        return new Vector4i(a * x, a * y, a * z, a * w);
    }
    
    public Vector4i pow(final double pow) {
        return this.pow(GenericMath.floor(pow));
    }
    
    @Override
    public Vector4i pow(final int power) {
        return new Vector4i(Math.pow(this.x, power), Math.pow(this.y, power), Math.pow(this.z, power), Math.pow(this.w, power));
    }
    
    @Override
    public Vector4i abs() {
        return new Vector4i(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z), Math.abs(this.w));
    }
    
    @Override
    public Vector4i negate() {
        return new Vector4i(-this.x, -this.y, -this.z, -this.w);
    }
    
    public Vector4i min(final Vector4i v) {
        return this.min(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i min(final double x, final double y, final double z, final double w) {
        return this.min(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i min(final int x, final int y, final int z, final int w) {
        return new Vector4i(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w));
    }
    
    public Vector4i max(final Vector4i v) {
        return this.max(v.x, v.y, v.z, v.w);
    }
    
    public Vector4i max(final double x, final double y, final double z, final double w) {
        return this.max(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public Vector4i max(final int x, final int y, final int z, final int w) {
        return new Vector4i(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w));
    }
    
    public int distanceSquared(final Vector4i v) {
        return this.distanceSquared(v.x, v.y, v.z, v.w);
    }
    
    public int distanceSquared(final double x, final double y, final double z, final double w) {
        return this.distanceSquared(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public int distanceSquared(final int x, final int y, final int z, final int w) {
        final int dx = this.x - x;
        final int dy = this.y - y;
        final int dz = this.z - z;
        final int dw = this.w - w;
        return dx * dx + dy * dy + dz * dz + dw * dw;
    }
    
    public float distance(final Vector4i v) {
        return this.distance(v.x, v.y, v.z, v.w);
    }
    
    public float distance(final double x, final double y, final double z, final double w) {
        return this.distance(GenericMath.floor(x), GenericMath.floor(y), GenericMath.floor(z), GenericMath.floor(w));
    }
    
    public float distance(final int x, final int y, final int z, final int w) {
        return (float)Math.sqrt(this.distanceSquared(x, y, z, w));
    }
    
    @Override
    public int lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        int value = this.x;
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
        int value = this.x;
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
    
    public Vector2i toVector2() {
        return new Vector2i(this);
    }
    
    public Vector3i toVector3() {
        return new Vector3i(this);
    }
    
    public VectorNi toVectorN() {
        return new VectorNi(this);
    }
    
    @Override
    public int[] toArray() {
        return new int[] { this.x, this.y, this.z, this.w };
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
        return new Vector4f((float)this.x, (float)this.y, (float)this.z, (float)this.w);
    }
    
    @Override
    public Vector4d toDouble() {
        return new Vector4d((float)this.x, (float)this.y, (float)this.z, (float)this.w);
    }
    
    @Override
    public int compareTo(final Vector4i v) {
        return this.lengthSquared() - v.lengthSquared();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector4i)) {
            return false;
        }
        final Vector4i vector4 = (Vector4i)o;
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
    
    public Vector4i clone() {
        return new Vector4i(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Vector4i from(final int n) {
        return (n == 0) ? Vector4i.ZERO : new Vector4i(n, n, n, n);
    }
    
    public static Vector4i from(final int x, final int y, final int z, final int w) {
        return (x == 0 && y == 0 && z == 0 && w == 0) ? Vector4i.ZERO : new Vector4i(x, y, z, w);
    }
    
    static {
        ZERO = new Vector4i(0, 0, 0, 0);
        UNIT_X = new Vector4i(1, 0, 0, 0);
        UNIT_Y = new Vector4i(0, 1, 0, 0);
        UNIT_Z = new Vector4i(0, 0, 1, 0);
        UNIT_W = new Vector4i(0, 0, 0, 1);
        ONE = new Vector4i(1, 1, 1, 1);
    }
}
