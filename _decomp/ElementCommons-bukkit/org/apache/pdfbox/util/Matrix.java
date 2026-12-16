// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSFloat;
import java.awt.geom.Point2D;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSBase;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;

public final class Matrix implements Cloneable
{
    public static final int SIZE = 9;
    private float[] single;
    private static final float MAX_FLOAT_VALUE = Float.MAX_VALUE;
    
    public Matrix() {
        this.single = new float[] { 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f };
    }
    
    private Matrix(final float[] src) {
        this.single = src;
    }
    
    public Matrix(final COSArray array) {
        (this.single = new float[9])[0] = ((COSNumber)array.getObject(0)).floatValue();
        this.single[1] = ((COSNumber)array.getObject(1)).floatValue();
        this.single[3] = ((COSNumber)array.getObject(2)).floatValue();
        this.single[4] = ((COSNumber)array.getObject(3)).floatValue();
        this.single[6] = ((COSNumber)array.getObject(4)).floatValue();
        this.single[7] = ((COSNumber)array.getObject(5)).floatValue();
        this.single[8] = 1.0f;
    }
    
    public Matrix(final float a, final float b, final float c, final float d, final float e, final float f) {
        (this.single = new float[9])[0] = a;
        this.single[1] = b;
        this.single[3] = c;
        this.single[4] = d;
        this.single[6] = e;
        this.single[7] = f;
        this.single[8] = 1.0f;
    }
    
    public Matrix(final AffineTransform at) {
        (this.single = new float[9])[0] = (float)at.getScaleX();
        this.single[1] = (float)at.getShearY();
        this.single[3] = (float)at.getShearX();
        this.single[4] = (float)at.getScaleY();
        this.single[6] = (float)at.getTranslateX();
        this.single[7] = (float)at.getTranslateY();
        this.single[8] = 1.0f;
    }
    
    public static Matrix createMatrix(final COSBase base) {
        if (!(base instanceof COSArray)) {
            return new Matrix();
        }
        final COSArray array = (COSArray)base;
        if (array.size() < 6) {
            return new Matrix();
        }
        for (int i = 0; i < 6; ++i) {
            if (!(array.getObject(i) instanceof COSNumber)) {
                return new Matrix();
            }
        }
        return new Matrix(array);
    }
    
    @Deprecated
    public void reset() {
        Arrays.fill(this.single, 0.0f);
        this.single[0] = 1.0f;
        this.single[4] = 1.0f;
        this.single[8] = 1.0f;
    }
    
    public AffineTransform createAffineTransform() {
        return new AffineTransform(this.single[0], this.single[1], this.single[3], this.single[4], this.single[6], this.single[7]);
    }
    
    @Deprecated
    public void setFromAffineTransform(final AffineTransform af) {
        this.single[0] = (float)af.getScaleX();
        this.single[1] = (float)af.getShearY();
        this.single[3] = (float)af.getShearX();
        this.single[4] = (float)af.getScaleY();
        this.single[6] = (float)af.getTranslateX();
        this.single[7] = (float)af.getTranslateY();
    }
    
    public float getValue(final int row, final int column) {
        return this.single[row * 3 + column];
    }
    
    public void setValue(final int row, final int column, final float value) {
        this.single[row * 3 + column] = value;
    }
    
    public float[][] getValues() {
        final float[][] retval = new float[3][3];
        retval[0][0] = this.single[0];
        retval[0][1] = this.single[1];
        retval[0][2] = this.single[2];
        retval[1][0] = this.single[3];
        retval[1][1] = this.single[4];
        retval[1][2] = this.single[5];
        retval[2][0] = this.single[6];
        retval[2][1] = this.single[7];
        retval[2][2] = this.single[8];
        return retval;
    }
    
    @Deprecated
    public double[][] getValuesAsDouble() {
        final double[][] retval = new double[3][3];
        retval[0][0] = this.single[0];
        retval[0][1] = this.single[1];
        retval[0][2] = this.single[2];
        retval[1][0] = this.single[3];
        retval[1][1] = this.single[4];
        retval[1][2] = this.single[5];
        retval[2][0] = this.single[6];
        retval[2][1] = this.single[7];
        retval[2][2] = this.single[8];
        return retval;
    }
    
    public void concatenate(final Matrix matrix) {
        matrix.multiply(this, this);
    }
    
    public void translate(final Vector vector) {
        this.concatenate(getTranslateInstance(vector.getX(), vector.getY()));
    }
    
    public void translate(final float tx, final float ty) {
        this.concatenate(getTranslateInstance(tx, ty));
    }
    
    public void scale(final float sx, final float sy) {
        this.concatenate(getScaleInstance(sx, sy));
    }
    
    public void rotate(final double theta) {
        this.concatenate(getRotateInstance(theta, 0.0f, 0.0f));
    }
    
    public Matrix multiply(final Matrix other) {
        return this.multiply(other, new Matrix());
    }
    
    @Deprecated
    public Matrix multiply(final Matrix other, final Matrix result) {
        final float[] c = (result != null && result != other && result != this) ? result.single : new float[9];
        this.multiplyArrays(this.single, other.single, c);
        if (!isFinite(c[0]) || !isFinite(c[1]) || !isFinite(c[2]) || !isFinite(c[3]) || !isFinite(c[4]) || !isFinite(c[5]) || !isFinite(c[6]) || !isFinite(c[7]) || !isFinite(c[8])) {
            throw new IllegalArgumentException("Multiplying two matrices produces illegal values");
        }
        if (result == null) {
            return new Matrix(c);
        }
        result.single = c;
        return result;
    }
    
    private static boolean isFinite(final float f) {
        return Math.abs(f) <= Float.MAX_VALUE;
    }
    
    private void multiplyArrays(final float[] a, final float[] b, final float[] c) {
        c[0] = a[0] * b[0] + a[1] * b[3] + a[2] * b[6];
        c[1] = a[0] * b[1] + a[1] * b[4] + a[2] * b[7];
        c[2] = a[0] * b[2] + a[1] * b[5] + a[2] * b[8];
        c[3] = a[3] * b[0] + a[4] * b[3] + a[5] * b[6];
        c[4] = a[3] * b[1] + a[4] * b[4] + a[5] * b[7];
        c[5] = a[3] * b[2] + a[4] * b[5] + a[5] * b[8];
        c[6] = a[6] * b[0] + a[7] * b[3] + a[8] * b[6];
        c[7] = a[6] * b[1] + a[7] * b[4] + a[8] * b[7];
        c[8] = a[6] * b[2] + a[7] * b[5] + a[8] * b[8];
    }
    
    public void transform(final Point2D point) {
        final float x = (float)point.getX();
        final float y = (float)point.getY();
        final float a = this.single[0];
        final float b = this.single[1];
        final float c = this.single[3];
        final float d = this.single[4];
        final float e = this.single[6];
        final float f = this.single[7];
        point.setLocation(x * a + y * c + e, x * b + y * d + f);
    }
    
    public Point2D.Float transformPoint(final float x, final float y) {
        final float a = this.single[0];
        final float b = this.single[1];
        final float c = this.single[3];
        final float d = this.single[4];
        final float e = this.single[6];
        final float f = this.single[7];
        return new Point2D.Float(x * a + y * c + e, x * b + y * d + f);
    }
    
    public Vector transform(final Vector vector) {
        final float a = this.single[0];
        final float b = this.single[1];
        final float c = this.single[3];
        final float d = this.single[4];
        final float e = this.single[6];
        final float f = this.single[7];
        final float x = vector.getX();
        final float y = vector.getY();
        return new Vector(x * a + y * c + e, x * b + y * d + f);
    }
    
    @Deprecated
    public Matrix extractScaling() {
        final Matrix matrix = new Matrix();
        matrix.single[0] = this.single[0];
        matrix.single[4] = this.single[4];
        return matrix;
    }
    
    public static Matrix getScaleInstance(final float x, final float y) {
        return new Matrix(x, 0.0f, 0.0f, y, 0.0f, 0.0f);
    }
    
    @Deprecated
    public Matrix extractTranslating() {
        final Matrix matrix = new Matrix();
        matrix.single[6] = this.single[6];
        matrix.single[7] = this.single[7];
        return matrix;
    }
    
    @Deprecated
    public static Matrix getTranslatingInstance(final float x, final float y) {
        return new Matrix(1.0f, 0.0f, 0.0f, 1.0f, x, y);
    }
    
    public static Matrix getTranslateInstance(final float x, final float y) {
        return new Matrix(1.0f, 0.0f, 0.0f, 1.0f, x, y);
    }
    
    public static Matrix getRotateInstance(final double theta, final float tx, final float ty) {
        final float cosTheta = (float)Math.cos(theta);
        final float sinTheta = (float)Math.sin(theta);
        return new Matrix(cosTheta, sinTheta, -sinTheta, cosTheta, tx, ty);
    }
    
    public static Matrix concatenate(final Matrix a, final Matrix b) {
        return b.multiply(a);
    }
    
    public Matrix clone() {
        return new Matrix(this.single.clone());
    }
    
    public float getScalingFactorX() {
        if (this.single[1] != 0.0f) {
            return (float)Math.sqrt(Math.pow(this.single[0], 2.0) + Math.pow(this.single[1], 2.0));
        }
        return this.single[0];
    }
    
    public float getScalingFactorY() {
        if (this.single[3] != 0.0f) {
            return (float)Math.sqrt(Math.pow(this.single[3], 2.0) + Math.pow(this.single[4], 2.0));
        }
        return this.single[4];
    }
    
    public float getScaleX() {
        return this.single[0];
    }
    
    public float getShearY() {
        return this.single[1];
    }
    
    public float getShearX() {
        return this.single[3];
    }
    
    public float getScaleY() {
        return this.single[4];
    }
    
    public float getTranslateX() {
        return this.single[6];
    }
    
    public float getTranslateY() {
        return this.single[7];
    }
    
    @Deprecated
    public float getXPosition() {
        return this.single[6];
    }
    
    @Deprecated
    public float getYPosition() {
        return this.single[7];
    }
    
    public COSArray toCOSArray() {
        final COSArray array = new COSArray();
        array.add(new COSFloat(this.single[0]));
        array.add(new COSFloat(this.single[1]));
        array.add(new COSFloat(this.single[3]));
        array.add(new COSFloat(this.single[4]));
        array.add(new COSFloat(this.single[6]));
        array.add(new COSFloat(this.single[7]));
        return array;
    }
    
    @Override
    public String toString() {
        return "[" + this.single[0] + "," + this.single[1] + "," + this.single[3] + "," + this.single[4] + "," + this.single[6] + "," + this.single[7] + "]";
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.single);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return this == obj || (obj != null && this.getClass() == obj.getClass() && Arrays.equals(this.single, ((Matrix)obj).single));
    }
}
