// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

import com.flowpowered.math.matrix.Matrix3d;
import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.vector.Vector3d;
import java.io.Serializable;

public class Quaterniond implements Imaginaryd, Comparable<Quaterniond>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Quaterniond ZERO;
    public static final Quaterniond IDENTITY;
    private final double x;
    private final double y;
    private final double z;
    private final double w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Quaterniond() {
        this(0.0f, 0.0f, 0.0f, 1.0f);
    }
    
    public Quaterniond(final float x, final float y, final float z, final float w) {
        this(x, y, z, (double)w);
    }
    
    public Quaterniond(final double x, final double y, final double z, final double w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }
    
    public Quaterniond(final Quaterniond q) {
        this(q.x, q.y, q.z, q.w);
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public double getW() {
        return this.w;
    }
    
    public Quaterniond add(final Quaterniond q) {
        return this.add(q.x, q.y, q.z, q.w);
    }
    
    public Quaterniond add(final float x, final float y, final float z, final float w) {
        return this.add(x, y, z, (double)w);
    }
    
    public Quaterniond add(final double x, final double y, final double z, final double w) {
        return new Quaterniond(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Quaterniond sub(final Quaterniond q) {
        return this.sub(q.x, q.y, q.z, q.w);
    }
    
    public Quaterniond sub(final float x, final float y, final float z, final float w) {
        return this.sub(x, y, z, (double)w);
    }
    
    public Quaterniond sub(final double x, final double y, final double z, final double w) {
        return new Quaterniond(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Quaterniond mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Quaterniond mul(final double a) {
        return new Quaterniond(this.x * a, this.y * a, this.z * a, this.w * a);
    }
    
    public Quaterniond mul(final Quaterniond q) {
        return this.mul(q.x, q.y, q.z, q.w);
    }
    
    public Quaterniond mul(final float x, final float y, final float z, final float w) {
        return this.mul(x, y, z, (double)w);
    }
    
    public Quaterniond mul(final double x, final double y, final double z, final double w) {
        return new Quaterniond(this.w * x + this.x * w + this.y * z - this.z * y, this.w * y + this.y * w + this.z * x - this.x * z, this.w * z + this.z * w + this.x * y - this.y * x, this.w * w - this.x * x - this.y * y - this.z * z);
    }
    
    public Quaterniond div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Quaterniond div(final double a) {
        return new Quaterniond(this.x / a, this.y / a, this.z / a, this.w / a);
    }
    
    public Quaterniond div(final Quaterniond q) {
        return this.div(q.x, q.y, q.z, q.w);
    }
    
    public Quaterniond div(final float x, final float y, final float z, final float w) {
        return this.div(x, y, z, (double)w);
    }
    
    public Quaterniond div(final double x, final double y, final double z, final double w) {
        final double d = x * x + y * y + z * z + w * w;
        return new Quaterniond((this.x * w - this.w * x - this.z * y + this.y * z) / d, (this.y * w + this.z * x - this.w * y - this.x * z) / d, (this.z * w - this.y * x + this.x * y - this.w * z) / d, (this.w * w + this.x * x + this.y * y + this.z * z) / d);
    }
    
    public double dot(final Quaterniond q) {
        return this.dot(q.x, q.y, q.z, q.w);
    }
    
    public double dot(final float x, final float y, final float z, final float w) {
        return this.dot(x, y, z, (double)w);
    }
    
    public double dot(final double x, final double y, final double z, final double w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector3d rotate(final Vector3d v) {
        return this.rotate(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3d rotate(final float x, final float y, final float z) {
        return this.rotate(x, y, (double)z);
    }
    
    public Vector3d rotate(final double x, final double y, final double z) {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot rotate by the zero quaternion");
        }
        final double nx = this.x / length;
        final double ny = this.y / length;
        final double nz = this.z / length;
        final double nw = this.w / length;
        final double px = nw * x + ny * z - nz * y;
        final double py = nw * y + nz * x - nx * z;
        final double pz = nw * z + nx * y - ny * x;
        final double pw = -nx * x - ny * y - nz * z;
        return new Vector3d(pw * -nx + px * nw - py * nz + pz * ny, pw * -ny + py * nw - pz * nx + px * nz, pw * -nz + pz * nw - px * ny + py * nx);
    }
    
    public Vector3d getDirection() {
        return this.rotate(Vector3d.FORWARD);
    }
    
    public Vector3d getAxis() {
        final double q = Math.sqrt(1.0 - this.w * this.w);
        return new Vector3d(this.x / q, this.y / q, this.z / q);
    }
    
    public Vector3d getAxesAnglesDeg() {
        return this.getAxesAnglesRad().mul(57.29577951308232);
    }
    
    public Vector3d getAxesAnglesRad() {
        final double test = this.w * this.x - this.y * this.z;
        double roll;
        double pitch;
        double yaw;
        if (Math.abs(test) < 0.4999) {
            roll = TrigMath.atan2(2.0 * (this.w * this.z + this.x * this.y), 1.0 - 2.0 * (this.x * this.x + this.z * this.z));
            pitch = TrigMath.asin(2.0 * test);
            yaw = TrigMath.atan2(2.0 * (this.w * this.y + this.z * this.x), 1.0 - 2.0 * (this.x * this.x + this.y * this.y));
        }
        else {
            final int sign = (test < 0.0) ? -1 : 1;
            roll = 0.0;
            pitch = sign * 3.141592653589793 / 2.0;
            yaw = -sign * 2 * TrigMath.atan2(this.z, this.w);
        }
        return new Vector3d(pitch, yaw, roll);
    }
    
    @Override
    public Quaterniond conjugate() {
        return new Quaterniond(-this.x, -this.y, -this.z, this.w);
    }
    
    @Override
    public Quaterniond invert() {
        final double lengthSquared = this.lengthSquared();
        if (Math.abs(lengthSquared) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot invert a quaternion of length zero");
        }
        return this.conjugate().div(lengthSquared);
    }
    
    @Override
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
    }
    
    @Override
    public double length() {
        return Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public Quaterniond normalize() {
        final double length = this.length();
        if (Math.abs(length) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero quaternion");
        }
        return new Quaterniond(this.x / length, this.y / length, this.z / length, this.w / length);
    }
    
    public Complexd toComplex() {
        final double w2 = this.w * this.w;
        return new Complexd(2.0 * w2 - 1.0, 2.0 * this.w * Math.sqrt(1.0 - w2));
    }
    
    @Override
    public Quaternionf toFloat() {
        return new Quaternionf(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public Quaterniond toDouble() {
        return new Quaterniond(this.x, this.y, this.z, this.w);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Quaterniond)) {
            return false;
        }
        final Quaterniond quaternion = (Quaterniond)o;
        return Double.compare(quaternion.w, this.w) == 0 && Double.compare(quaternion.x, this.x) == 0 && Double.compare(quaternion.y, this.y) == 0 && Double.compare(quaternion.z, this.z) == 0;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            int result = (this.x != 0.0) ? HashFunctions.hash(this.x) : 0;
            result = 31 * result + ((this.y != 0.0) ? HashFunctions.hash(this.y) : 0);
            result = 31 * result + ((this.z != 0.0) ? HashFunctions.hash(this.z) : 0);
            this.hashCode = 31 * result + ((this.w != 0.0) ? HashFunctions.hash(this.w) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    @Override
    public int compareTo(final Quaterniond q) {
        return (int)Math.signum(this.lengthSquared() - q.lengthSquared());
    }
    
    public Quaterniond clone() {
        return new Quaterniond(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Quaterniond fromReal(final double w) {
        return (w == 0.0) ? Quaterniond.ZERO : new Quaterniond(0.0, 0.0, 0.0, w);
    }
    
    public static Quaterniond fromImaginary(final double x, final double y, final double z) {
        return (x == 0.0 && y == 0.0 && z == 0.0) ? Quaterniond.ZERO : new Quaterniond(x, y, z, 0.0);
    }
    
    public static Quaterniond from(final double x, final double y, final double z, final double w) {
        return (x == 0.0 && y == 0.0 && z == 0.0 && w == 0.0) ? Quaterniond.ZERO : new Quaterniond(x, y, z, w);
    }
    
    public static Quaterniond fromAxesAnglesDeg(final float pitch, final float yaw, final float roll) {
        return fromAxesAnglesDeg(pitch, yaw, (double)roll);
    }
    
    public static Quaterniond fromAxesAnglesRad(final float pitch, final float yaw, final float roll) {
        return fromAxesAnglesRad(pitch, yaw, (double)roll);
    }
    
    public static Quaterniond fromAxesAnglesDeg(final double pitch, final double yaw, final double roll) {
        return fromAngleDegAxis(yaw, Vector3d.UNIT_Y).mul(fromAngleDegAxis(pitch, Vector3d.UNIT_X)).mul(fromAngleDegAxis(roll, Vector3d.UNIT_Z));
    }
    
    public static Quaterniond fromAxesAnglesRad(final double pitch, final double yaw, final double roll) {
        return fromAngleRadAxis(yaw, Vector3d.UNIT_Y).mul(fromAngleRadAxis(pitch, Vector3d.UNIT_X)).mul(fromAngleRadAxis(roll, Vector3d.UNIT_Z));
    }
    
    public static Quaterniond fromRotationTo(final Vector3d from, final Vector3d to) {
        return fromAngleRadAxis(TrigMath.acos(from.dot(to) / (from.length() * to.length())), from.cross(to));
    }
    
    public static Quaterniond fromAngleDegAxis(final float angle, final Vector3d axis) {
        return fromAngleRadAxis(Math.toRadians(angle), axis);
    }
    
    public static Quaterniond fromAngleRadAxis(final float angle, final Vector3d axis) {
        return fromAngleRadAxis((double)angle, axis);
    }
    
    public static Quaterniond fromAngleDegAxis(final double angle, final Vector3d axis) {
        return fromAngleRadAxis(Math.toRadians(angle), axis);
    }
    
    public static Quaterniond fromAngleRadAxis(final double angle, final Vector3d axis) {
        return fromAngleRadAxis(angle, axis.getX(), axis.getY(), axis.getZ());
    }
    
    public static Quaterniond fromAngleDegAxis(final float angle, final float x, final float y, final float z) {
        return fromAngleRadAxis(Math.toRadians(angle), x, y, z);
    }
    
    public static Quaterniond fromAngleRadAxis(final float angle, final float x, final float y, final float z) {
        return fromAngleRadAxis(angle, x, y, (double)z);
    }
    
    public static Quaterniond fromAngleDegAxis(final double angle, final double x, final double y, final double z) {
        return fromAngleRadAxis(Math.toRadians(angle), x, y, z);
    }
    
    public static Quaterniond fromAngleRadAxis(final double angle, final double x, final double y, final double z) {
        final double halfAngle = angle / 2.0;
        final double q = TrigMath.sin(halfAngle) / Math.sqrt(x * x + y * y + z * z);
        return new Quaterniond(x * q, y * q, z * q, TrigMath.cos(halfAngle));
    }
    
    public static Quaterniond fromRotationMatrix(final Matrix3d matrix) {
        final double trace = matrix.trace();
        if (trace >= 0.0) {
            final double r = Math.sqrt(trace + 1.0);
            final double s = 0.5 / r;
            return new Quaterniond((matrix.get(2, 1) - matrix.get(1, 2)) * s, (matrix.get(0, 2) - matrix.get(2, 0)) * s, (matrix.get(1, 0) - matrix.get(0, 1)) * s, 0.5 * r);
        }
        if (matrix.get(1, 1) > matrix.get(0, 0)) {
            if (matrix.get(2, 2) > matrix.get(1, 1)) {
                final double r = Math.sqrt(matrix.get(2, 2) - matrix.get(0, 0) - matrix.get(1, 1) + 1.0);
                final double s = 0.5 / r;
                return new Quaterniond((matrix.get(2, 0) + matrix.get(0, 2)) * s, (matrix.get(1, 2) + matrix.get(2, 1)) * s, 0.5 * r, (matrix.get(1, 0) - matrix.get(0, 1)) * s);
            }
            final double r = Math.sqrt(matrix.get(1, 1) - matrix.get(2, 2) - matrix.get(0, 0) + 1.0);
            final double s = 0.5 / r;
            return new Quaterniond((matrix.get(0, 1) + matrix.get(1, 0)) * s, 0.5 * r, (matrix.get(1, 2) + matrix.get(2, 1)) * s, (matrix.get(0, 2) - matrix.get(2, 0)) * s);
        }
        else {
            if (matrix.get(2, 2) > matrix.get(0, 0)) {
                final double r = Math.sqrt(matrix.get(2, 2) - matrix.get(0, 0) - matrix.get(1, 1) + 1.0);
                final double s = 0.5 / r;
                return new Quaterniond((matrix.get(2, 0) + matrix.get(0, 2)) * s, (matrix.get(1, 2) + matrix.get(2, 1)) * s, 0.5 * r, (matrix.get(1, 0) - matrix.get(0, 1)) * s);
            }
            final double r = Math.sqrt(matrix.get(0, 0) - matrix.get(1, 1) - matrix.get(2, 2) + 1.0);
            final double s = 0.5 / r;
            return new Quaterniond(0.5 * r, (matrix.get(0, 1) + matrix.get(1, 0)) * s, (matrix.get(2, 0) - matrix.get(0, 2)) * s, (matrix.get(2, 1) - matrix.get(1, 2)) * s);
        }
    }
    
    static {
        ZERO = new Quaterniond(0.0f, 0.0f, 0.0f, 0.0f);
        IDENTITY = new Quaterniond(0.0f, 0.0f, 0.0f, 1.0f);
    }
}
