// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.imaginary;

import com.flowpowered.math.matrix.Matrix3f;
import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.vector.Vector3f;
import java.io.Serializable;

public class Quaternionf implements Imaginaryf, Comparable<Quaternionf>, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Quaternionf ZERO;
    public static final Quaternionf IDENTITY;
    private final float x;
    private final float y;
    private final float z;
    private final float w;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Quaternionf() {
        this(0.0f, 0.0f, 0.0f, 1.0f);
    }
    
    public Quaternionf(final double x, final double y, final double z, final double w) {
        this((float)x, (float)y, (float)z, (float)w);
    }
    
    public Quaternionf(final float x, final float y, final float z, final float w) {
        this.hashed = false;
        this.hashCode = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }
    
    public Quaternionf(final Quaternionf q) {
        this(q.x, q.y, q.z, q.w);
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
    
    public Quaternionf add(final Quaternionf q) {
        return this.add(q.x, q.y, q.z, q.w);
    }
    
    public Quaternionf add(final double x, final double y, final double z, final double w) {
        return this.add((float)x, (float)y, (float)z, (float)w);
    }
    
    public Quaternionf add(final float x, final float y, final float z, final float w) {
        return new Quaternionf(this.x + x, this.y + y, this.z + z, this.w + w);
    }
    
    public Quaternionf sub(final Quaternionf q) {
        return this.sub(q.x, q.y, q.z, q.w);
    }
    
    public Quaternionf sub(final double x, final double y, final double z, final double w) {
        return this.sub((float)x, (float)y, (float)z, (float)w);
    }
    
    public Quaternionf sub(final float x, final float y, final float z, final float w) {
        return new Quaternionf(this.x - x, this.y - y, this.z - z, this.w - w);
    }
    
    public Quaternionf mul(final double a) {
        return this.mul((float)a);
    }
    
    @Override
    public Quaternionf mul(final float a) {
        return new Quaternionf(this.x * a, this.y * a, this.z * a, this.w * a);
    }
    
    public Quaternionf mul(final Quaternionf q) {
        return this.mul(q.x, q.y, q.z, q.w);
    }
    
    public Quaternionf mul(final double x, final double y, final double z, final double w) {
        return this.mul((float)x, (float)y, (float)z, (float)w);
    }
    
    public Quaternionf mul(final float x, final float y, final float z, final float w) {
        return new Quaternionf(this.w * x + this.x * w + this.y * z - this.z * y, this.w * y + this.y * w + this.z * x - this.x * z, this.w * z + this.z * w + this.x * y - this.y * x, this.w * w - this.x * x - this.y * y - this.z * z);
    }
    
    public Quaternionf div(final double a) {
        return this.div((float)a);
    }
    
    @Override
    public Quaternionf div(final float a) {
        return new Quaternionf(this.x / a, this.y / a, this.z / a, this.w / a);
    }
    
    public Quaternionf div(final Quaternionf q) {
        return this.div(q.x, q.y, q.z, q.w);
    }
    
    public Quaternionf div(final double x, final double y, final double z, final double w) {
        return this.div((float)x, (float)y, (float)z, (float)w);
    }
    
    public Quaternionf div(final float x, final float y, final float z, final float w) {
        final float d = x * x + y * y + z * z + w * w;
        return new Quaternionf((this.x * w - this.w * x - this.z * y + this.y * z) / d, (this.y * w + this.z * x - this.w * y - this.x * z) / d, (this.z * w - this.y * x + this.x * y - this.w * z) / d, (this.w * w + this.x * x + this.y * y + this.z * z) / d);
    }
    
    public float dot(final Quaternionf q) {
        return this.dot(q.x, q.y, q.z, q.w);
    }
    
    public float dot(final double x, final double y, final double z, final double w) {
        return this.dot((float)x, (float)y, (float)z, (float)w);
    }
    
    public float dot(final float x, final float y, final float z, final float w) {
        return this.x * x + this.y * y + this.z * z + this.w * w;
    }
    
    public Vector3f rotate(final Vector3f v) {
        return this.rotate(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3f rotate(final double x, final double y, final double z) {
        return this.rotate((float)x, (float)y, (float)z);
    }
    
    public Vector3f rotate(final float x, final float y, final float z) {
        final float length = this.length();
        if (Math.abs(length) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot rotate by the zero quaternion");
        }
        final float nx = this.x / length;
        final float ny = this.y / length;
        final float nz = this.z / length;
        final float nw = this.w / length;
        final float px = nw * x + ny * z - nz * y;
        final float py = nw * y + nz * x - nx * z;
        final float pz = nw * z + nx * y - ny * x;
        final float pw = -nx * x - ny * y - nz * z;
        return new Vector3f(pw * -nx + px * nw - py * nz + pz * ny, pw * -ny + py * nw - pz * nx + px * nz, pw * -nz + pz * nw - px * ny + py * nx);
    }
    
    public Vector3f getDirection() {
        return this.rotate(Vector3f.FORWARD);
    }
    
    public Vector3f getAxis() {
        final float q = (float)Math.sqrt(1.0f - this.w * this.w);
        return new Vector3f(this.x / q, this.y / q, this.z / q);
    }
    
    public Vector3f getAxesAnglesDeg() {
        return this.getAxesAnglesRad().mul(57.29577951308232);
    }
    
    public Vector3f getAxesAnglesRad() {
        final double test = this.w * this.x - this.y * this.z;
        double roll;
        double pitch;
        double yaw;
        if (Math.abs(test) < 0.4999) {
            roll = TrigMath.atan2(2.0f * (this.w * this.z + this.x * this.y), 1.0f - 2.0f * (this.x * this.x + this.z * this.z));
            pitch = TrigMath.asin(2.0 * test);
            yaw = TrigMath.atan2(2.0f * (this.w * this.y + this.z * this.x), 1.0f - 2.0f * (this.x * this.x + this.y * this.y));
        }
        else {
            final int sign = (test < 0.0) ? -1 : 1;
            roll = 0.0;
            pitch = sign * 3.141592653589793 / 2.0;
            yaw = -sign * 2 * TrigMath.atan2(this.z, this.w);
        }
        return new Vector3f(pitch, yaw, roll);
    }
    
    @Override
    public Quaternionf conjugate() {
        return new Quaternionf(-this.x, -this.y, -this.z, this.w);
    }
    
    @Override
    public Quaternionf invert() {
        final float lengthSquared = this.lengthSquared();
        if (Math.abs(lengthSquared) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot invert a quaternion of length zero");
        }
        return this.conjugate().div(lengthSquared);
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
    public Quaternionf normalize() {
        final float length = this.length();
        if (Math.abs(length) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot normalize the zero quaternion");
        }
        return new Quaternionf(this.x / length, this.y / length, this.z / length, this.w / length);
    }
    
    public Complexf toComplex() {
        final float w2 = this.w * this.w;
        return new Complexf(2.0f * w2 - 1.0f, 2.0f * this.w * (float)Math.sqrt(1.0f - w2));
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
        if (!(o instanceof Quaternionf)) {
            return false;
        }
        final Quaternionf quaternion = (Quaternionf)o;
        return Float.compare(quaternion.w, this.w) == 0 && Float.compare(quaternion.x, this.x) == 0 && Float.compare(quaternion.y, this.y) == 0 && Float.compare(quaternion.z, this.z) == 0;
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
    
    @Override
    public int compareTo(final Quaternionf q) {
        return (int)Math.signum(this.lengthSquared() - q.lengthSquared());
    }
    
    public Quaternionf clone() {
        return new Quaternionf(this);
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }
    
    public static Quaternionf fromReal(final float w) {
        return (w == 0.0f) ? Quaternionf.ZERO : new Quaternionf(0.0f, 0.0f, 0.0f, w);
    }
    
    public static Quaternionf fromImaginary(final float x, final float y, final float z) {
        return (x == 0.0f && y == 0.0f && z == 0.0f) ? Quaternionf.ZERO : new Quaternionf(x, y, z, 0.0f);
    }
    
    public static Quaternionf from(final float x, final float y, final float z, final float w) {
        return (x == 0.0f && y == 0.0f && z == 0.0f && w == 0.0f) ? Quaternionf.ZERO : new Quaternionf(x, y, z, w);
    }
    
    public static Quaternionf fromAxesAnglesDeg(final double pitch, final double yaw, final double roll) {
        return fromAxesAnglesDeg((float)pitch, (float)yaw, (float)roll);
    }
    
    public static Quaternionf fromAxesAnglesRad(final double pitch, final double yaw, final double roll) {
        return fromAxesAnglesRad((float)pitch, (float)yaw, (float)roll);
    }
    
    public static Quaternionf fromAxesAnglesDeg(final float pitch, final float yaw, final float roll) {
        return fromAngleDegAxis(yaw, Vector3f.UNIT_Y).mul(fromAngleDegAxis(pitch, Vector3f.UNIT_X)).mul(fromAngleDegAxis(roll, Vector3f.UNIT_Z));
    }
    
    public static Quaternionf fromAxesAnglesRad(final float pitch, final float yaw, final float roll) {
        return fromAngleRadAxis(yaw, Vector3f.UNIT_Y).mul(fromAngleRadAxis(pitch, Vector3f.UNIT_X)).mul(fromAngleRadAxis(roll, Vector3f.UNIT_Z));
    }
    
    public static Quaternionf fromRotationTo(final Vector3f from, final Vector3f to) {
        return fromAngleRadAxis(TrigMath.acos(from.dot(to) / (from.length() * to.length())), from.cross(to));
    }
    
    public static Quaternionf fromAngleDegAxis(final double angle, final Vector3f axis) {
        return fromAngleRadAxis(Math.toRadians(angle), axis);
    }
    
    public static Quaternionf fromAngleRadAxis(final double angle, final Vector3f axis) {
        return fromAngleRadAxis((float)angle, axis);
    }
    
    public static Quaternionf fromAngleDegAxis(final float angle, final Vector3f axis) {
        return fromAngleRadAxis((float)Math.toRadians(angle), axis);
    }
    
    public static Quaternionf fromAngleRadAxis(final float angle, final Vector3f axis) {
        return fromAngleRadAxis(angle, axis.getX(), axis.getY(), axis.getZ());
    }
    
    public static Quaternionf fromAngleDegAxis(final double angle, final double x, final double y, final double z) {
        return fromAngleRadAxis(Math.toRadians(angle), x, y, z);
    }
    
    public static Quaternionf fromAngleRadAxis(final double angle, final double x, final double y, final double z) {
        return fromAngleRadAxis((float)angle, (float)x, (float)y, (float)z);
    }
    
    public static Quaternionf fromAngleDegAxis(final float angle, final float x, final float y, final float z) {
        return fromAngleRadAxis((float)Math.toRadians(angle), x, y, z);
    }
    
    public static Quaternionf fromAngleRadAxis(final float angle, final float x, final float y, final float z) {
        final float halfAngle = angle / 2.0f;
        final float q = TrigMath.sin(halfAngle) / (float)Math.sqrt(x * x + y * y + z * z);
        return new Quaternionf(x * q, y * q, z * q, TrigMath.cos(halfAngle));
    }
    
    public static Quaternionf fromRotationMatrix(final Matrix3f matrix) {
        final float trace = matrix.trace();
        if (trace >= 0.0f) {
            final float r = (float)Math.sqrt(trace + 1.0f);
            final float s = 0.5f / r;
            return new Quaternionf((matrix.get(2, 1) - matrix.get(1, 2)) * s, (matrix.get(0, 2) - matrix.get(2, 0)) * s, (matrix.get(1, 0) - matrix.get(0, 1)) * s, 0.5f * r);
        }
        if (matrix.get(1, 1) > matrix.get(0, 0)) {
            if (matrix.get(2, 2) > matrix.get(1, 1)) {
                final float r = (float)Math.sqrt(matrix.get(2, 2) - matrix.get(0, 0) - matrix.get(1, 1) + 1.0f);
                final float s = 0.5f / r;
                return new Quaternionf((matrix.get(2, 0) + matrix.get(0, 2)) * s, (matrix.get(1, 2) + matrix.get(2, 1)) * s, 0.5f * r, (matrix.get(1, 0) - matrix.get(0, 1)) * s);
            }
            final float r = (float)Math.sqrt(matrix.get(1, 1) - matrix.get(2, 2) - matrix.get(0, 0) + 1.0f);
            final float s = 0.5f / r;
            return new Quaternionf((matrix.get(0, 1) + matrix.get(1, 0)) * s, 0.5f * r, (matrix.get(1, 2) + matrix.get(2, 1)) * s, (matrix.get(0, 2) - matrix.get(2, 0)) * s);
        }
        else {
            if (matrix.get(2, 2) > matrix.get(0, 0)) {
                final float r = (float)Math.sqrt(matrix.get(2, 2) - matrix.get(0, 0) - matrix.get(1, 1) + 1.0f);
                final float s = 0.5f / r;
                return new Quaternionf((matrix.get(2, 0) + matrix.get(0, 2)) * s, (matrix.get(1, 2) + matrix.get(2, 1)) * s, 0.5f * r, (matrix.get(1, 0) - matrix.get(0, 1)) * s);
            }
            final float r = (float)Math.sqrt(matrix.get(0, 0) - matrix.get(1, 1) - matrix.get(2, 2) + 1.0f);
            final float s = 0.5f / r;
            return new Quaternionf(0.5f * r, (matrix.get(0, 1) + matrix.get(1, 0)) * s, (matrix.get(2, 0) - matrix.get(0, 2)) * s, (matrix.get(2, 1) - matrix.get(1, 2)) * s);
        }
    }
    
    static {
        ZERO = new Quaternionf(0.0f, 0.0f, 0.0f, 0.0f);
        IDENTITY = new Quaternionf(0.0f, 0.0f, 0.0f, 1.0f);
    }
}
