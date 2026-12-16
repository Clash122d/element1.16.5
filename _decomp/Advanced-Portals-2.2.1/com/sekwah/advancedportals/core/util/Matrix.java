// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import com.sekwah.advancedportals.core.serializeddata.Vector;

public class Matrix
{
    public double m00;
    public double m01;
    public double m02;
    public double m10;
    public double m11;
    public double m12;
    public double m20;
    public double m21;
    public double m22;
    
    public Matrix() {
    }
    
    public Matrix(final double m00, final double m01, final double m02, final double m10, final double m11, final double m12, final double m20, final double m21, final double m22) {
        this.setMatrix(m00, m01, m02, m10, m11, m12, m20, m21, m22);
    }
    
    public static Matrix identity() {
        return new Matrix(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0);
    }
    
    public Matrix clone() {
        return new Matrix(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22);
    }
    
    public void setMatrix(final double m00, final double m01, final double m02, final double m10, final double m11, final double m12, final double m20, final double m21, final double m22) {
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
    
    public Matrix rotX(double x) {
        x = Math.toRadians(x);
        final double sin = Math.sin(x);
        final double cos = Math.cos(x);
        this.mul(1.0, 0.0, 0.0, 0.0, cos, -sin, 0.0, sin, cos);
        return this;
    }
    
    public Matrix rotY(double y) {
        y = Math.toRadians(y);
        final double sin = Math.sin(y);
        final double cos = Math.cos(y);
        this.mul(cos, 0.0, sin, 0.0, 1.0, 0.0, -sin, 0.0, cos);
        return this;
    }
    
    public Matrix rotZ(double z) {
        z = Math.toRadians(z);
        final double sin = Math.sin(z);
        final double cos = Math.cos(z);
        this.mul(cos, -sin, 0.0, sin, cos, 0.0, 0.0, 0.0, 1.0);
        return this;
    }
    
    public void mul(final double m00, final double m01, final double m02, final double m10, final double m11, final double m12, final double m20, final double m21, final double m22) {
        final double t00 = this.m00 * m00 + this.m01 * m10 + this.m02 * m20;
        final double t2 = this.m00 * m01 + this.m01 * m11 + this.m02 * m21;
        final double t3 = this.m00 * m02 + this.m01 * m12 + this.m02 * m22;
        final double t4 = this.m10 * m00 + this.m11 * m10 + this.m12 * m20;
        final double t5 = this.m10 * m01 + this.m11 * m11 + this.m12 * m21;
        final double t6 = this.m10 * m02 + this.m11 * m12 + this.m12 * m22;
        final double t7 = this.m20 * m00 + this.m21 * m10 + this.m22 * m20;
        final double t8 = this.m20 * m01 + this.m21 * m11 + this.m22 * m21;
        final double t9 = this.m20 * m02 + this.m21 * m12 + this.m22 * m22;
        this.setMatrix(t00, t2, t3, t4, t5, t6, t7, t8, t9);
    }
    
    public void mul(final Matrix mat) {
        this.mul(mat.m00, mat.m01, mat.m02, mat.m10, mat.m11, mat.m12, mat.m20, mat.m21, mat.m22);
    }
    
    public Vector transform(final Vector vec) {
        return this.transform(vec.getX(), vec.getY(), vec.getZ());
    }
    
    public Vector transform(final double x, final double y, final double z) {
        return new Vector(this.m00 * x + this.m01 * y + this.m02 * z, this.m10 * x + this.m11 * y + this.m12 * z, this.m20 * x + this.m21 * y + this.m22 * z);
    }
}
