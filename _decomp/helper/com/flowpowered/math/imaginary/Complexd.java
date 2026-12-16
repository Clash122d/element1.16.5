// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.vector.Vector3d;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.vector.Vector2d;
import java.io.Serializable;

public class Complexd implements Imaginaryd, Comparable<Complexd>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Complexd ZERO;
    public static final Complexd IDENTITY;
    private final double x;
    private final double y;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Complexd() {
        this(1.0f, 0.0f);
    }
    
    public Complexd(final float x, final float y) {
        this(x, (double)y);
    }
    
    public Complexd(final double x, final double y) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
    }
    
    public Complexd(final Complexd c) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = c.x;
        this.y = c.y;
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public Complexd add(final Complexd c) {
        return this.add(c.x, c.y);
    }
    
    public Complexd add(final float x, final float y) {
        return this.add(x, (double)y);
    }
    
    public Complexd add(final double x, final double y) {
        return new Complexd(this.x + x, this.y + y);
    }
    
    public Complexd sub(final Complexd c) {
        return this.sub(c.x, c.y);
    }
    
    public Complexd sub(final float x, final float y) {
        return this.sub(x, (double)y);
    }
    
    public Complexd sub(final double x, final double y) {
        return new Complexd(this.x - x, this.y - y);
    }
    
    public Complexd mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Complexd mul(final double a) {
        return new Complexd(this.x * a, this.y * a);
    }
    
    public Complexd mul(final Complexd c) {
        return this.mul(c.x, c.y);
    }
    
    public Complexd mul(final float x, final float y) {
        return this.mul(x, (double)y);
    }
    
    public Complexd mul(final double x, final double y) {
        return new Complexd(this.x * x - this.y * y, this.x * y + this.y * x);
    }
    
    public Complexd div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Complexd div(final double a) {
        return new Complexd(this.x / a, this.y / a);
    }
    
    public Complexd div(final Complexd c) {
        return this.div(c.x, c.y);
    }
    
    public Complexd div(final float x, final float y) {
        return this.div(x, (double)y);
    }
    
    public Complexd div(final double x, final double y) {
        final double d = x * x + y * y;
        return new Complexd((this.x * x + this.y * y) / d, (this.y * x - this.x * y) / d);
    }
    
    public double dot(final Complexd c) {
        return this.dot(c.x, c.y);
    }
    
    public double dot(final float x, final float y) {
        return this.dot(x, (double)y);
    }
    
    public double dot(final double x, final double y) {
        return this.x * x + this.y * y;
    }
    
    public Vector2d rotate(final Vector2d v) {
        return this.rotate(v.getX(), v.getY());
    }
    
    public Vector2d rotate(final float x, final float y) {
        return this.rotate(x, (double)y);
    }
    
    public Vector2d rotate(final double x, final double y) {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot rotate by the zero complex");
        }
        final double nx = this.x / length;
        final double ny = this.y / length;
        return new Vector2d(x * nx - y * ny, y * nx + x * ny);
    }
    
    public Vector2d getDirection() {
        return new Vector2d(this.x, this.y).normalize();
    }
    
    public double getAngleRad() {
        return TrigMath.atan2(this.y, this.x);
    }
    
    public double getAngleDeg() {
        return Math.toDegrees(this.getAngleRad());
    }
    
    @Override
    public Complexd conjugate() {
        return new Complexd(this.x, -this.y);
    }
    
    @Override
    public Complexd invert() {
        final double lengthSquared = this.lengthSquared();
        if (Math.abs(lengthSquared) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot invert a complex of length zero");
        }
        return this.conjugate().div(lengthSquared);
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
    public Complexd normalize() {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero complex");
        }
        return new Complexd(this.x / length, this.y / length);
    }
    
    public Quaterniond toQuaternion() {
        return this.toQuaternion(Vector3d.UNIT_Z);
    }
    
    public Quaterniond toQuaternion(final Vector3d axis) {
        return this.toQuaternion(axis.getX(), axis.getY(), axis.getZ());
    }
    
    public Quaterniond toQuaternion(final float x, final float y, final float z) {
        return this.toQuaternion(x, y, (double)z);
    }
    
    public Quaterniond toQuaternion(final double x, final double y, final double z) {
        return Quaterniond.fromAngleRadAxis(this.getAngleRad(), x, y, z);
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
        if (!(o instanceof Complexd)) {
            return false;
        }
        final Complexd complex = (Complexd)o;
        return Double.compare(complex.x, this.x) == 0 && Double.compare(complex.y, this.y) == 0;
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
    
    @Override
    public int compareTo(final Complexd c) {
        return (int)Math.signum(this.lengthSquared() - c.lengthSquared());
    }
    
    public Complexd clone() {
        return new Complexd(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    public static Complexd fromReal(final double x) {
        return (x == 0.0) ? Complexd.ZERO : new Complexd(x, 0.0);
    }
    
    public static Complexd fromImaginary(final double y) {
        return (y == 0.0) ? Complexd.ZERO : new Complexd(0.0, y);
    }
    
    public static Complexd from(final double x, final double y) {
        return (x == 0.0 && y == 0.0) ? Complexd.ZERO : new Complexd(x, y);
    }
    
    public static Complexd fromRotationTo(final Vector2d from, final Vector2d to) {
        return fromAngleRad(TrigMath.acos(from.dot(to) / (from.length() * to.length())));
    }
    
    public static Complexd fromRotationTo(final Vector3d from, final Vector3d to) {
        return fromAngleRad(TrigMath.acos(from.dot(to) / (from.length() * to.length())));
    }
    
    public static Complexd fromAngleDeg(final float angle) {
        return fromAngleRad(Math.toRadians(angle));
    }
    
    public static Complexd fromAngleRad(final float angle) {
        return fromAngleRad((double)angle);
    }
    
    public static Complexd fromAngleDeg(final double angle) {
        return fromAngleRad(Math.toRadians(angle));
    }
    
    public static Complexd fromAngleRad(final double angle) {
        return new Complexd(TrigMath.cos(angle), TrigMath.sin(angle));
    }
    
    static {
        ZERO = new Complexd(0.0f, 0.0f);
        IDENTITY = new Complexd(1.0f, 0.0f);
    }
}
