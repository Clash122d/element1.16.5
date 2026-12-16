// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.matrix;

import com.flowpowered.math.vector.Vectord;
import com.flowpowered.math.HashFunctions;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.imaginary.Quaterniond;
import com.flowpowered.math.imaginary.Complexd;
import com.flowpowered.math.vector.Vector2d;
import com.flowpowered.math.vector.Vector3d;
import java.io.Serializable;

public class Matrix3d implements Matrixd, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final Matrix3d ZERO;
    public static final Matrix3d IDENTITY;
    private final double m00;
    private final double m01;
    private final double m02;
    private final double m10;
    private final double m11;
    private final double m12;
    private final double m20;
    private final double m21;
    private final double m22;
    private transient volatile boolean hashed;
    private transient volatile int hashCode;
    
    public Matrix3d() {
        this(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
    }
    
    public Matrix3d(final Matrix2d m) {
        this(m.get(0, 0), m.get(0, 1), 0.0, m.get(1, 0), m.get(1, 1), 0.0, 0.0, 0.0, 0.0);
    }
    
    public Matrix3d(final Matrix3d m) {
        this(m.m00, m.m01, m.m02, m.m10, m.m11, m.m12, m.m20, m.m21, m.m22);
    }
    
    public Matrix3d(final Matrix4d m) {
        this(m.get(0, 0), m.get(0, 1), m.get(0, 2), m.get(1, 0), m.get(1, 1), m.get(1, 2), m.get(2, 0), m.get(2, 1), m.get(2, 2));
    }
    
    public Matrix3d(final MatrixNd m) {
        this.hashed = false;
        this.hashCode = 0;
        this.m00 = m.get(0, 0);
        this.m01 = m.get(0, 1);
        this.m10 = m.get(1, 0);
        this.m11 = m.get(1, 1);
        if (m.size() > 2) {
            this.m02 = m.get(0, 2);
            this.m12 = m.get(1, 2);
            this.m20 = m.get(2, 0);
            this.m21 = m.get(2, 1);
            this.m22 = m.get(2, 2);
        }
        else {
            this.m02 = 0.0;
            this.m12 = 0.0;
            this.m20 = 0.0;
            this.m21 = 0.0;
            this.m22 = 0.0;
        }
    }
    
    public Matrix3d(final float m00, final float m01, final float m02, final float m10, final float m11, final float m12, final float m20, final float m21, final float m22) {
        this(m00, m01, m02, m10, m11, m12, m20, m21, (double)m22);
    }
    
    public Matrix3d(final double m00, final double m01, final double m02, final double m10, final double m11, final double m12, final double m20, final double m21, final double m22) {
        this.hashed = false;
        this.hashCode = 0;
        this.m00 = m00;
        this.m01 = m01;
        this.m02 = m02;
        this.m10 = m10;
        this.m11 = m11;
        this.m12 = m12;
        this.m20 = m20;
        this.m21 = m21;
        this.m22 = m22;
    }
    
    @Override
    public double get(final int row, final int col) {
        Label_0115: {
            switch (row) {
                case 0: {
                    switch (col) {
                        case 0: {
                            return this.m00;
                        }
                        case 1: {
                            return this.m01;
                        }
                        case 2: {
                            return this.m02;
                        }
                        default: {
                            break Label_0115;
                        }
                    }
                    break;
                }
                case 1: {
                    switch (col) {
                        case 0: {
                            return this.m10;
                        }
                        case 1: {
                            return this.m11;
                        }
                        case 2: {
                            return this.m12;
                        }
                        default: {
                            break Label_0115;
                        }
                    }
                    break;
                }
                case 2: {
                    switch (col) {
                        case 0: {
                            return this.m20;
                        }
                        case 1: {
                            return this.m21;
                        }
                        case 2: {
                            return this.m22;
                        }
                        default: {
                            break Label_0115;
                        }
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException(((row < 0 || row > 2) ? "row must be greater than zero and smaller than 3. " : "") + ((col < 0 || col > 2) ? "col must be greater than zero and smaller than 3." : ""));
    }
    
    @Override
    public Vector3d getRow(final int row) {
        return new Vector3d(this.get(row, 0), this.get(row, 1), this.get(row, 2));
    }
    
    @Override
    public Vector3d getColumn(final int col) {
        return new Vector3d(this.get(0, col), this.get(1, col), this.get(2, col));
    }
    
    public Matrix3d add(final Matrix3d m) {
        return new Matrix3d(this.m00 + m.m00, this.m01 + m.m01, this.m02 + m.m02, this.m10 + m.m10, this.m11 + m.m11, this.m12 + m.m12, this.m20 + m.m20, this.m21 + m.m21, this.m22 + m.m22);
    }
    
    public Matrix3d sub(final Matrix3d m) {
        return new Matrix3d(this.m00 - m.m00, this.m01 - m.m01, this.m02 - m.m02, this.m10 - m.m10, this.m11 - m.m11, this.m12 - m.m12, this.m20 - m.m20, this.m21 - m.m21, this.m22 - m.m22);
    }
    
    public Matrix3d mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public Matrix3d mul(final double a) {
        return new Matrix3d(this.m00 * a, this.m01 * a, this.m02 * a, this.m10 * a, this.m11 * a, this.m12 * a, this.m20 * a, this.m21 * a, this.m22 * a);
    }
    
    public Matrix3d mul(final Matrix3d m) {
        return new Matrix3d(this.m00 * m.m00 + this.m01 * m.m10 + this.m02 * m.m20, this.m00 * m.m01 + this.m01 * m.m11 + this.m02 * m.m21, this.m00 * m.m02 + this.m01 * m.m12 + this.m02 * m.m22, this.m10 * m.m00 + this.m11 * m.m10 + this.m12 * m.m20, this.m10 * m.m01 + this.m11 * m.m11 + this.m12 * m.m21, this.m10 * m.m02 + this.m11 * m.m12 + this.m12 * m.m22, this.m20 * m.m00 + this.m21 * m.m10 + this.m22 * m.m20, this.m20 * m.m01 + this.m21 * m.m11 + this.m22 * m.m21, this.m20 * m.m02 + this.m21 * m.m12 + this.m22 * m.m22);
    }
    
    public Matrix3d div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public Matrix3d div(final double a) {
        return new Matrix3d(this.m00 / a, this.m01 / a, this.m02 / a, this.m10 / a, this.m11 / a, this.m12 / a, this.m20 / a, this.m21 / a, this.m22 / a);
    }
    
    public Matrix3d div(final Matrix3d m) {
        return this.mul(m.invert());
    }
    
    public Matrix3d pow(final float pow) {
        return this.pow((double)pow);
    }
    
    @Override
    public Matrix3d pow(final double pow) {
        return new Matrix3d(Math.pow(this.m00, pow), Math.pow(this.m01, pow), Math.pow(this.m02, pow), Math.pow(this.m10, pow), Math.pow(this.m11, pow), Math.pow(this.m12, pow), Math.pow(this.m20, pow), Math.pow(this.m21, pow), Math.pow(this.m22, pow));
    }
    
    public Matrix3d translate(final Vector2d v) {
        return this.translate(v.getX(), v.getY());
    }
    
    public Matrix3d translate(final float x, final float y) {
        return this.translate(x, (double)y);
    }
    
    public Matrix3d translate(final double x, final double y) {
        return createTranslation(x, y).mul(this);
    }
    
    public Matrix3d scale(final float scale) {
        return this.scale((double)scale);
    }
    
    public Matrix3d scale(final double scale) {
        return this.scale(scale, scale, scale);
    }
    
    public Matrix3d scale(final Vector3d v) {
        return this.scale(v.getX(), v.getY(), v.getZ());
    }
    
    public Matrix3d scale(final float x, final float y, final float z) {
        return this.scale(x, y, (double)z);
    }
    
    public Matrix3d scale(final double x, final double y, final double z) {
        return createScaling(x, y, z).mul(this);
    }
    
    public Matrix3d rotate(final Complexd rot) {
        return createRotation(rot).mul(this);
    }
    
    public Matrix3d rotate(final Quaterniond rot) {
        return createRotation(rot).mul(this);
    }
    
    public Vector3d transform(final Vector3d v) {
        return this.transform(v.getX(), v.getY(), v.getZ());
    }
    
    public Vector3d transform(final float x, final float y, final float z) {
        return this.transform(x, y, (double)z);
    }
    
    public Vector3d transform(final double x, final double y, final double z) {
        return new Vector3d(this.m00 * x + this.m01 * y + this.m02 * z, this.m10 * x + this.m11 * y + this.m12 * z, this.m20 * x + this.m21 * y + this.m22 * z);
    }
    
    @Override
    public Matrix3d floor() {
        return new Matrix3d((float)GenericMath.floor(this.m00), (float)GenericMath.floor(this.m01), (float)GenericMath.floor(this.m02), (float)GenericMath.floor(this.m10), (float)GenericMath.floor(this.m11), (float)GenericMath.floor(this.m12), (float)GenericMath.floor(this.m20), (float)GenericMath.floor(this.m21), (float)GenericMath.floor(this.m22));
    }
    
    @Override
    public Matrix3d ceil() {
        return new Matrix3d(Math.ceil(this.m00), Math.ceil(this.m01), Math.ceil(this.m02), Math.ceil(this.m10), Math.ceil(this.m11), Math.ceil(this.m12), Math.ceil(this.m20), Math.ceil(this.m21), Math.ceil(this.m22));
    }
    
    @Override
    public Matrix3d round() {
        return new Matrix3d((float)Math.round(this.m00), (float)Math.round(this.m01), (float)Math.round(this.m02), (float)Math.round(this.m10), (float)Math.round(this.m11), (float)Math.round(this.m12), (float)Math.round(this.m20), (float)Math.round(this.m21), (float)Math.round(this.m22));
    }
    
    @Override
    public Matrix3d abs() {
        return new Matrix3d(Math.abs(this.m00), Math.abs(this.m01), Math.abs(this.m02), Math.abs(this.m10), Math.abs(this.m11), Math.abs(this.m12), Math.abs(this.m20), Math.abs(this.m21), Math.abs(this.m22));
    }
    
    @Override
    public Matrix3d negate() {
        return new Matrix3d(-this.m00, -this.m01, -this.m02, -this.m10, -this.m11, -this.m12, -this.m20, -this.m21, -this.m22);
    }
    
    @Override
    public Matrix3d transpose() {
        return new Matrix3d(this.m00, this.m10, this.m20, this.m01, this.m11, this.m21, this.m02, this.m12, this.m22);
    }
    
    @Override
    public double trace() {
        return this.m00 + this.m11 + this.m22;
    }
    
    @Override
    public double determinant() {
        return this.m00 * (this.m11 * this.m22 - this.m12 * this.m21) - this.m01 * (this.m10 * this.m22 - this.m12 * this.m20) + this.m02 * (this.m10 * this.m21 - this.m11 * this.m20);
    }
    
    @Override
    public Matrix3d invert() {
        final double det = this.determinant();
        if (Math.abs(det) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot inverse a matrix with a zero determinant");
        }
        return new Matrix3d((this.m11 * this.m22 - this.m21 * this.m12) / det, -(this.m01 * this.m22 - this.m21 * this.m02) / det, (this.m01 * this.m12 - this.m02 * this.m11) / det, -(this.m10 * this.m22 - this.m20 * this.m12) / det, (this.m00 * this.m22 - this.m20 * this.m02) / det, -(this.m00 * this.m12 - this.m10 * this.m02) / det, (this.m10 * this.m21 - this.m20 * this.m11) / det, -(this.m00 * this.m21 - this.m20 * this.m01) / det, (this.m00 * this.m11 - this.m01 * this.m10) / det);
    }
    
    public Matrix2d toMatrix2() {
        return new Matrix2d(this);
    }
    
    public Matrix4d toMatrix4() {
        return new Matrix4d(this);
    }
    
    public MatrixNd toMatrixN() {
        return new MatrixNd(this);
    }
    
    public double[] toArray() {
        return this.toArray(false);
    }
    
    @Override
    public double[] toArray(final boolean columnMajor) {
        if (columnMajor) {
            return new double[] { this.m00, this.m10, this.m20, this.m01, this.m11, this.m21, this.m02, this.m12, this.m22 };
        }
        return new double[] { this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22 };
    }
    
    @Override
    public Matrix3f toFloat() {
        return new Matrix3f(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22);
    }
    
    @Override
    public Matrix3d toDouble() {
        return new Matrix3d(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22);
    }
    
    @Override
    public String toString() {
        return this.m00 + " " + this.m01 + " " + this.m02 + "\n" + this.m10 + " " + this.m11 + " " + this.m12 + "\n" + this.m20 + " " + this.m21 + " " + this.m22 + "\n";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Matrix3d)) {
            return false;
        }
        final Matrix3d matrix3 = (Matrix3d)o;
        return Double.compare(matrix3.m00, this.m00) == 0 && Double.compare(matrix3.m01, this.m01) == 0 && Double.compare(matrix3.m02, this.m02) == 0 && Double.compare(matrix3.m10, this.m10) == 0 && Double.compare(matrix3.m11, this.m11) == 0 && Double.compare(matrix3.m12, this.m12) == 0 && Double.compare(matrix3.m20, this.m20) == 0 && Double.compare(matrix3.m21, this.m21) == 0 && Double.compare(matrix3.m22, this.m22) == 0;
    }
    
    @Override
    public int hashCode() {
        if (!this.hashed) {
            int result = (this.m00 != 0.0) ? HashFunctions.hash(this.m00) : 0;
            result = 31 * result + ((this.m01 != 0.0) ? HashFunctions.hash(this.m01) : 0);
            result = 31 * result + ((this.m02 != 0.0) ? HashFunctions.hash(this.m02) : 0);
            result = 31 * result + ((this.m10 != 0.0) ? HashFunctions.hash(this.m10) : 0);
            result = 31 * result + ((this.m11 != 0.0) ? HashFunctions.hash(this.m11) : 0);
            result = 31 * result + ((this.m12 != 0.0) ? HashFunctions.hash(this.m12) : 0);
            result = 31 * result + ((this.m20 != 0.0) ? HashFunctions.hash(this.m20) : 0);
            result = 31 * result + ((this.m21 != 0.0) ? HashFunctions.hash(this.m21) : 0);
            this.hashCode = 31 * result + ((this.m22 != 0.0) ? HashFunctions.hash(this.m22) : 0);
            this.hashed = true;
        }
        return this.hashCode;
    }
    
    public Matrix3d clone() {
        return new Matrix3d(this);
    }
    
    public static Matrix3d from(final double n) {
        return (n == 0.0) ? Matrix3d.ZERO : new Matrix3d(n, n, n, n, n, n, n, n, n);
    }
    
    public static Matrix3d from(final double m00, final double m01, final double m02, final double m10, final double m11, final double m12, final double m20, final double m21, final double m22) {
        return (m00 == 0.0 && m01 == 0.0 && m02 == 0.0 && m10 == 0.0 && m11 == 0.0 && m12 == 0.0 && m20 == 0.0 && m21 == 0.0 && m22 == 0.0) ? Matrix3d.ZERO : new Matrix3d(m00, m01, m02, m10, m11, m12, m20, m21, m22);
    }
    
    public static Matrix3d fromDiagonal(final double m00, final double m11, final double m22) {
        return (m00 == 0.0 && m11 == 0.0 && m22 == 0.0) ? Matrix3d.ZERO : new Matrix3d(m00, 0.0, 0.0, 0.0, m11, 0.0, 0.0, 0.0, m22);
    }
    
    public static Matrix3d createScaling(final float scale) {
        return createScaling((double)scale);
    }
    
    public static Matrix3d createScaling(final double scale) {
        return createScaling(scale, scale, scale);
    }
    
    public static Matrix3d createScaling(final Vector3d v) {
        return createScaling(v.getX(), v.getY(), v.getZ());
    }
    
    public static Matrix3d createScaling(final float x, final float y, final float z) {
        return createScaling(x, y, (double)z);
    }
    
    public static Matrix3d createScaling(final double x, final double y, final double z) {
        return new Matrix3d(x, 0.0, 0.0, 0.0, y, 0.0, 0.0, 0.0, z);
    }
    
    public static Matrix3d createTranslation(final Vector2d v) {
        return createTranslation(v.getX(), v.getY());
    }
    
    public static Matrix3d createTranslation(final float x, final float y) {
        return createTranslation(x, (double)y);
    }
    
    public static Matrix3d createTranslation(final double x, final double y) {
        return new Matrix3d(1.0, 0.0, x, 0.0, 1.0, y, 0.0, 0.0, 1.0);
    }
    
    public static Matrix3d createRotation(Complexd rot) {
        rot = rot.normalize();
        return new Matrix3d(rot.getX(), -rot.getY(), 0.0, rot.getY(), rot.getX(), 0.0, 0.0, 0.0, 1.0);
    }
    
    public static Matrix3d createRotation(Quaterniond rot) {
        rot = rot.normalize();
        return new Matrix3d(1.0 - 2.0 * rot.getY() * rot.getY() - 2.0 * rot.getZ() * rot.getZ(), 2.0 * rot.getX() * rot.getY() - 2.0 * rot.getW() * rot.getZ(), 2.0 * rot.getX() * rot.getZ() + 2.0 * rot.getW() * rot.getY(), 2.0 * rot.getX() * rot.getY() + 2.0 * rot.getW() * rot.getZ(), 1.0 - 2.0 * rot.getX() * rot.getX() - 2.0 * rot.getZ() * rot.getZ(), 2.0 * rot.getY() * rot.getZ() - 2.0 * rot.getW() * rot.getX(), 2.0 * rot.getX() * rot.getZ() - 2.0 * rot.getW() * rot.getY(), 2.0 * rot.getY() * rot.getZ() + 2.0 * rot.getX() * rot.getW(), 1.0 - 2.0 * rot.getX() * rot.getX() - 2.0 * rot.getY() * rot.getY());
    }
    
    static {
        ZERO = new Matrix3d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        IDENTITY = new Matrix3d();
    }
}
