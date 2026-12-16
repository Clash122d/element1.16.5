// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import java.io.Serializable;

public class Vector4f implements Vectorf, Comparable<Vector4f>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Vector4f ZERO;
    public static final Vector4f UNIT_X;
    public static final Vector4f UNIT_Y;
    public static final Vector4f UNIT_Z;
    public static final Vector4f UNIT_W;
    public static final Vector4f ONE;
    private final float x;
    private final float y;
    private final float z;
    private final float w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Vector4f() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }
    
    public Vector4f(final Vector2f v) {
        this(v, 0.0f, 0.0f);
    }
    
    public Vector4f(final Vector2f v, final double z, final double w) {
        this(v, (float)z, (float)w);
    }
    
    public Vector4f(final Vector2f v, final float z, final float w) {
        this(v.getX(), v.getY(), z, w);
    }
    
    public Vector4f(final Vector3f v) {
        this(v, 0.0f);
    }
    
    public Vector4f(final Vector3f v, final double w) {
        this(v, (float)w);
    }
    
    public Vector4f(final Vector3f v, final float w) {
        this(v.getX(), v.getY(), v.getZ(), w);
    }
    
    public Vector4f(final Vector4f v) {
        this(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f(final VectorNf v) {
        this(v.get(0), v.get(1), (v.size() > 2) ? v.get(2) : 0.0f, (v.size() > 3) ? v.get(3) : 0.0f);
    }
    
    public Vector4f(final double x, final double y, final double z, final double w) {
        this((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f(final float x, final float y, final float z, final float w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public float getZ() {
        return this.z;
    }
    
    public float getW() {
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
    
    public Vector4f add(final Vector4f v) {
        return this.add(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f add(final double x, final double y, final double z, final double w) {
        return this.add((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f add(final float x, final float y, final float z, final float w) {
        return new Vector4f(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Vector4f sub(final Vector4f v) {
        return this.sub(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f sub(final double x, final double y, final double z, final double w) {
        return this.sub((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f sub(final float x, final float y, final float z, final float w) {
        return new Vector4f(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Vector4f mul(final double a) {
        return this.mul((float)a);
    }
    
    @Override
    public Vector4f mul(final float a) {
        return this.mul(a, a, a, a);
    }
    
    public Vector4f mul(final Vector4f v) {
        return this.mul(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f mul(final double x, final double y, final double z, final double w) {
        return this.mul((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f mul(final float x, final float y, final float z, final float w) {
        return new Vector4f(this.x * x, this.y * y, this.z * z, this.w * w);
    }
    
    public Vector4f div(final double a) {
        return this.div((float)a);
    }
    
    @Override
    public Vector4f div(final float a) {
        return this.div(a, a, a, a);
    }
    
    public Vector4f div(final Vector4f v) {
        return this.div(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f div(final double x, final double y, final double z, final double w) {
        return this.div((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f div(final float x, final float y, final float z, final float w) {
        return new Vector4f(this.x / x, this.y / y, this.z / z, this.w / w);
    }
    
    public float dot(final Vector4f v) {
        return this.dot(v.x, v.y, v.z, v.w);
    }
    
    public float dot(final double x, final double y, final double z, final double w) {
        return this.dot((float)x, (float)y, (float)z, (float)w);
    }
    
    public float dot(final float x, final float y, final float z, final float w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector4f project(final Vector4f v) {
        return this.project(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f project(final double x, final double y, final double z, final double w) {
        return this.project((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f project(final float x, final float y, final float z, final float w) {
        final float lengthSquared = x * x + y * y + z * z + w * w;
        if (Math.abs(lengthSquared) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final float a = this.dot(x, y, z, w) / lengthSquared;
        return new Vector4f(a * x, a * y, a * z, a * w);
    }
    
    public Vector4f pow(final double pow) {
        return this.pow((float)pow);
    }
    
    @Override
    public Vector4f pow(final float power) {
        return new Vector4f(Math.pow(this.x, power), Math.pow(this.y, power), Math.pow(this.z, power), Math.pow(this.w, power));
    }
    
    @Override
    public Vector4f ceil() {
        return new Vector4f(Math.ceil(this.x), Math.ceil(this.y), Math.ceil(this.z), Math.ceil(this.w));
    }
    
    @Override
    public Vector4f floor() {
        return new Vector4f((float)GenericMath.floor(this.x), (float)GenericMath.floor(this.y), (float)GenericMath.floor(this.z), (float)GenericMath.floor(this.w));
    }
    
    @Override
    public Vector4f round() {
        return new Vector4f((float)Math.round(this.x), (float)Math.round(this.y), (float)Math.round(this.z), (float)Math.round(this.w));
    }
    
    @Override
    public Vector4f abs() {
        return new Vector4f(Math.abs(this.x), Math.abs(this.y), Math.abs(this.z), Math.abs(this.w));
    }
    
    @Override
    public Vector4f negate() {
        return new Vector4f(-this.x, -this.y, -this.z, -this.w);
    }
    
    public Vector4f min(final Vector4f v) {
        return this.min(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f min(final double x, final double y, final double z, final double w) {
        return this.min((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f min(final float x, final float y, final float z, final float w) {
        return new Vector4f(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w));
    }
    
    public Vector4f max(final Vector4f v) {
        return this.max(v.x, v.y, v.z, v.w);
    }
    
    public Vector4f max(final double x, final double y, final double z, final double w) {
        return this.max((float)x, (float)y, (float)z, (float)w);
    }
    
    public Vector4f max(final float x, final float y, final float z, final float w) {
        return new Vector4f(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w));
    }
    
    public float distanceSquared(final Vector4f v) {
        return this.distanceSquared(v.x, v.y, v.z, v.w);
    }
    
    public float distanceSquared(final double x, final double y, final double z, final double w) {
        return this.distanceSquared((float)x, (float)y, (float)z, (float)w);
    }
    
    public float distanceSquared(final float x, final float y, final float z, final float w) {
        final float dx = this.x - x;
        final float dy = this.y - y;
        final float dz = this.z - z;
        final float dw = this.w - w;
        return dx * dx + dy * dy + dz * dz + dw * dw;
    }
    
    public float distance(final Vector4f v) {
        return this.distance(v.x, v.y, v.z, v.w);
    }
    
    public float distance(final double x, final double y, final double z, final double w) {
        return this.distance((float)x, (float)y, (float)z, (float)w);
    }
    
    public float distance(final float x, final float y, final float z, final float w) {
        return (float)Math.sqrt(this.distanceSquared(x, y, z, w));
    }
    
    @Override
    public float lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Vector4f normalize() {
        final float length = this.length();
        if (Math.abs(length) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero vector");
        }
        return new Vector4f(this.x / length, this.y / length, this.z / length, this.w / length);
    }
    
    @Override
    public int getMinAxis() {
        float value = this.x;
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
        float value = this.x;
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
    
    public Vector2f toVector2() {
        return new Vector2f(this);
    }
    
    public Vector3f toVector3() {
        return new Vector3f(this);
    }
    
    public VectorNf toVectorN() {
        return new VectorNf(this);
    }
    
    @Override
    public float[] toArray() {
        return new float[] { this.x, this.y, this.z, this.w };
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
    public int compareTo(final Vector4f v) {
        return (int)Math.signum(this.lengthSquared() - v.lengthSquared());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector4f)) {
            return false;
        }
        final Vector4f vector4 = (Vector4f)o;
        return Float.compare(vector4.w, this.w) == 0 && Float.compare(vector4.x, this.x) == 0 && Float.compare(vector4.y, this.y) == 0 && Float.compare(vector4.z, this.z) == 0;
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
    
    public Vector4f clone() {
        return new Vector4f(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Vector4f from(final float n) {
        return (n == 0.0f) ? Vector4f.ZERO : new Vector4f(n, n, n, n);
    }
    
    public static Vector4f from(final float x, final float y, final float z, final float w) {
        return (x == 0.0f && y == 0.0f && z == 0.0f && w == 0.0f) ? Vector4f.ZERO : new Vector4f(x, y, z, w);
    }
    
    static {
        ZERO = new Vector4f(0.0f, 0.0f, 0.0f, 0.0f);
        UNIT_X = new Vector4f(1.0f, 0.0f, 0.0f, 0.0f);
        UNIT_Y = new Vector4f(0.0f, 1.0f, 0.0f, 0.0f);
        UNIT_Z = new Vector4f(0.0f, 0.0f, 1.0f, 0.0f);
        UNIT_W = new Vector4f(0.0f, 0.0f, 0.0f, 1.0f);
        ONE = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
