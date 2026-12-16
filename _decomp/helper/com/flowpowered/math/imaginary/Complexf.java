// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.vector.Vector3f;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.vector.Vector2f;
import java.io.Serializable;

public class Complexf implements Imaginaryf, Comparable<Complexf>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Complexf ZERO;
    public static final Complexf IDENTITY;
    private final float x;
    private final float y;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Complexf() {
        this(1.0f, 0.0f);
    }
    
    public Complexf(final double x, final double y) {
        this((float)x, (float)y);
    }
    
    public Complexf(final float x, final float y) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
    }
    
    public Complexf(final Complexf c) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = c.x;
        this.y = c.y;
    }
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public Complexf add(final Complexf c) {
        return this.add(c.x, c.y);
    }
    
    public Complexf add(final double x, final double y) {
        return this.add((float)x, (float)y);
    }
    
    public Complexf add(final float x, final float y) {
        return new Complexf(this.x + x, this.y + y);
    }
    
    public Complexf sub(final Complexf c) {
        return this.sub(c.x, c.y);
    }
    
    public Complexf sub(final double x, final double y) {
        return this.sub((float)x, (float)y);
    }
    
    public Complexf sub(final float x, final float y) {
        return new Complexf(this.x - x, this.y - y);
    }
    
    public Complexf mul(final double a) {
        return this.mul((float)a);
    }
    
    @Override
    public Complexf mul(final float a) {
        return new Complexf(this.x * a, this.y * a);
    }
    
    public Complexf mul(final Complexf c) {
        return this.mul(c.x, c.y);
    }
    
    public Complexf mul(final double x, final double y) {
        return this.mul((float)x, (float)y);
    }
    
    public Complexf mul(final float x, final float y) {
        return new Complexf(this.x * x - this.y * y, this.x * y + this.y * x);
    }
    
    public Complexf div(final double a) {
        return this.div((float)a);
    }
    
    @Override
    public Complexf div(final float a) {
        return new Complexf(this.x / a, this.y / a);
    }
    
    public Complexf div(final Complexf c) {
        return this.div(c.x, c.y);
    }
    
    public Complexf div(final double x, final double y) {
        return this.div((float)x, (float)y);
    }
    
    public Complexf div(final float x, final float y) {
        final float d = x * x + y * y;
        return new Complexf((this.x * x + this.y * y) / d, (this.y * x - this.x * y) / d);
    }
    
    public float dot(final Complexf c) {
        return this.dot(c.x, c.y);
    }
    
    public float dot(final double x, final double y) {
        return this.dot((float)x, (float)y);
    }
    
    public float dot(final float x, final float y) {
        return this.x * x + this.y * y;
    }
    
    public Vector2f rotate(final Vector2f v) {
        return this.rotate(v.getX(), v.getY());
    }
    
    public Vector2f rotate(final double x, final double y) {
        return this.rotate((float)x, (float)y);
    }
    
    public Vector2f rotate(final float x, final float y) {
        final float length = this.length();
        if (Math.abs(length) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot rotate by the zero complex");
        }
        final float nx = this.x / length;
        final float ny = this.y / length;
        return new Vector2f(x * nx - y * ny, y * nx + x * ny);
    }
    
    public Vector2f getDirection() {
        return new Vector2f(this.x, this.y).normalize();
    }
    
    public float getAngleRad() {
        return (float)TrigMath.atan2(this.y, this.x);
    }
    
    public float getAngleDeg() {
        return (float)Math.toDegrees(this.getAngleRad());
    }
    
    @Override
    public Complexf conjugate() {
        return new Complexf(this.x, -this.y);
    }
    
    @Override
    public Complexf invert() {
        final float lengthSquared = this.lengthSquared();
        if (Math.abs(lengthSquared) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot invert a complex of length zero");
        }
        return this.conjugate().div(lengthSquared);
    }
    
    @Override
    public float lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Complexf normalize() {
        final float length = this.length();
        if (Math.abs(length) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero complex");
        }
        return new Complexf(this.x / length, this.y / length);
    }
    
    public Quaternionf toQuaternion() {
        return this.toQuaternion(Vector3f.UNIT_Z);
    }
    
    public Quaternionf toQuaternion(final Vector3f axis) {
        return this.toQuaternion(axis.getX(), axis.getY(), axis.getZ());
    }
    
    public Quaternionf toQuaternion(final double x, final double y, final double z) {
        return this.toQuaternion((float)x, (float)y, (float)z);
    }
    
    public Quaternionf toQuaternion(final float x, final float y, final float z) {
        return Quaternionf.fromAngleRadAxis(this.getAngleRad(), x, y, z);
    }
    
    @Override
    public Complexf toFloat() {
        return new Complexf(this.x, this.y);
    }
    
    @Override
    public Complexd toDouble() {
        return new Complexd(this.x, this.y);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Complexf)) {
            return false;
        }
        final Complexf complex = (Complexf)o;
        return Float.compare(complex.x, this.x) == 0 && Float.compare(complex.y, this.y) == 0;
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
    
    @Override
    public int compareTo(final Complexf c) {
        return (int)Math.signum(this.lengthSquared() - c.lengthSquared());
    }
    
    public Complexf clone() {
        return new Complexf(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    public static Complexf fromReal(final float x) {
        return (x == 0.0f) ? Complexf.ZERO : new Complexf(x, 0.0f);
    }
    
    public static Complexf fromImaginary(final float y) {
        return (y == 0.0f) ? Complexf.ZERO : new Complexf(0.0f, y);
    }
    
    public static Complexf from(final float x, final float y) {
        return (x == 0.0f && y == 0.0f) ? Complexf.ZERO : new Complexf(x, y);
    }
    
    public static Complexf fromRotationTo(final Vector2f from, final Vector2f to) {
        return fromAngleRad(TrigMath.acos(from.dot(to) / (from.length() * to.length())));
    }
    
    public static Complexf fromRotationTo(final Vector3f from, final Vector3f to) {
        return fromAngleRad(TrigMath.acos(from.dot(to) / (from.length() * to.length())));
    }
    
    public static Complexf fromAngleDeg(final double angle) {
        return fromAngleRad(Math.toRadians(angle));
    }
    
    public static Complexf fromAngleRad(final double angle) {
        return fromAngleRad((float)angle);
    }
    
    public static Complexf fromAngleDeg(final float angle) {
        return fromAngleRad((float)Math.toRadians(angle));
    }
    
    public static Complexf fromAngleRad(final float angle) {
        return new Complexf(TrigMath.cos(angle), TrigMath.sin(angle));
    }
    
    static {
        ZERO = new Complexf(0.0f, 0.0f);
        IDENTITY = new Complexf(1.0f, 0.0f);
    }
}
