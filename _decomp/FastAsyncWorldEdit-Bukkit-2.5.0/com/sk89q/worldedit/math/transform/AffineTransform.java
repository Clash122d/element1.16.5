// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.transform;

import com.sk89q.worldedit.math.MathUtils;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector3;
import java.io.Serializable;

public class AffineTransform implements Transform, Serializable
{
    private final double m00;
    private final double m01;
    private final double m02;
    private final double m03;
    private final double m10;
    private final double m11;
    private final double m12;
    private final double m13;
    private final double m20;
    private final double m21;
    private final double m22;
    private final double m23;
    
    public AffineTransform() {
        final double m00 = 1.0;
        this.m22 = m00;
        this.m11 = m00;
        this.m00 = m00;
        final double m2 = 0.0;
        this.m03 = m2;
        this.m02 = m2;
        this.m01 = m2;
        final double m3 = 0.0;
        this.m13 = m3;
        this.m12 = m3;
        this.m10 = m3;
        final double m4 = 0.0;
        this.m23 = m4;
        this.m21 = m4;
        this.m20 = m4;
    }
    
    public AffineTransform(final double[] coefs) {
        if (coefs.length == 9) {
            this.m00 = coefs[0];
            this.m01 = coefs[1];
            this.m02 = coefs[2];
            this.m10 = coefs[3];
            this.m11 = coefs[4];
            this.m12 = coefs[5];
            this.m20 = coefs[6];
            this.m21 = coefs[7];
            this.m22 = coefs[8];
            final double m03 = 0.0;
            this.m23 = m03;
            this.m13 = m03;
            this.m03 = m03;
        }
        else {
            if (coefs.length != 12) {
                throw new IllegalArgumentException("Input array must have 9 or 12 elements");
            }
            this.m00 = coefs[0];
            this.m01 = coefs[1];
            this.m02 = coefs[2];
            this.m03 = coefs[3];
            this.m10 = coefs[4];
            this.m11 = coefs[5];
            this.m12 = coefs[6];
            this.m13 = coefs[7];
            this.m20 = coefs[8];
            this.m21 = coefs[9];
            this.m22 = coefs[10];
            this.m23 = coefs[11];
        }
    }
    
    public AffineTransform(final double xx, final double yx, final double zx, final double tx, final double xy, final double yy, final double zy, final double ty, final double xz, final double yz, final double zz, final double tz) {
        this.m00 = xx;
        this.m01 = yx;
        this.m02 = zx;
        this.m03 = tx;
        this.m10 = xy;
        this.m11 = yy;
        this.m12 = zy;
        this.m13 = ty;
        this.m20 = xz;
        this.m21 = yz;
        this.m22 = zz;
        this.m23 = tz;
    }
    
    @Override
    public boolean isIdentity() {
        return this.m00 == this.m11 && this.m11 == this.m22 && this.m22 == 1.0 && this.m01 == this.m02 && this.m02 == this.m03 && this.m03 == 0.0 && this.m10 == this.m12 && this.m12 == this.m13 && this.m13 == 0.0 && this.m20 == this.m21 && this.m21 == this.m23 && this.m23 == 0.0;
    }
    
    public double[] coefficients() {
        return new double[] { this.m00, this.m01, this.m02, this.m03, this.m10, this.m11, this.m12, this.m13, this.m20, this.m21, this.m22, this.m23 };
    }
    
    public boolean isOffAxis() {
        final double[] c = this.coefficients();
        for (int i = 0; i < c.length; ++i) {
            if ((i + 1) % 4 != 0 && Math.abs(c[i]) != 1.0 && c[i] != 0.0) {
                return true;
            }
        }
        return false;
    }
    
    private double determinant() {
        return this.m00 * (this.m11 * this.m22 - this.m12 * this.m21) - this.m01 * (this.m10 * this.m22 - this.m20 * this.m12) + this.m02 * (this.m10 * this.m21 - this.m20 * this.m11);
    }
    
    @Override
    public AffineTransform inverse() {
        final double det = this.determinant();
        return new AffineTransform((this.m11 * this.m22 - this.m21 * this.m12) / det, (this.m21 * this.m02 - this.m01 * this.m22) / det, (this.m01 * this.m12 - this.m11 * this.m02) / det, (this.m01 * (this.m22 * this.m13 - this.m12 * this.m23) + this.m02 * (this.m11 * this.m23 - this.m21 * this.m13) - this.m03 * (this.m11 * this.m22 - this.m21 * this.m12)) / det, (this.m20 * this.m12 - this.m10 * this.m22) / det, (this.m00 * this.m22 - this.m20 * this.m02) / det, (this.m10 * this.m02 - this.m00 * this.m12) / det, (this.m00 * (this.m12 * this.m23 - this.m22 * this.m13) - this.m02 * (this.m10 * this.m23 - this.m20 * this.m13) + this.m03 * (this.m10 * this.m22 - this.m20 * this.m12)) / det, (this.m10 * this.m21 - this.m20 * this.m11) / det, (this.m20 * this.m01 - this.m00 * this.m21) / det, (this.m00 * this.m11 - this.m10 * this.m01) / det, (this.m00 * (this.m21 * this.m13 - this.m11 * this.m23) + this.m01 * (this.m10 * this.m23 - this.m20 * this.m13) - this.m03 * (this.m10 * this.m21 - this.m20 * this.m11)) / det);
    }
    
    public AffineTransform concatenate(final AffineTransform that) {
        final double n00 = this.m00 * that.m00 + this.m01 * that.m10 + this.m02 * that.m20;
        final double n2 = this.m00 * that.m01 + this.m01 * that.m11 + this.m02 * that.m21;
        final double n3 = this.m00 * that.m02 + this.m01 * that.m12 + this.m02 * that.m22;
        final double n4 = this.m00 * that.m03 + this.m01 * that.m13 + this.m02 * that.m23 + this.m03;
        final double n5 = this.m10 * that.m00 + this.m11 * that.m10 + this.m12 * that.m20;
        final double n6 = this.m10 * that.m01 + this.m11 * that.m11 + this.m12 * that.m21;
        final double n7 = this.m10 * that.m02 + this.m11 * that.m12 + this.m12 * that.m22;
        final double n8 = this.m10 * that.m03 + this.m11 * that.m13 + this.m12 * that.m23 + this.m13;
        final double n9 = this.m20 * that.m00 + this.m21 * that.m10 + this.m22 * that.m20;
        final double n10 = this.m20 * that.m01 + this.m21 * that.m11 + this.m22 * that.m21;
        final double n11 = this.m20 * that.m02 + this.m21 * that.m12 + this.m22 * that.m22;
        final double n12 = this.m20 * that.m03 + this.m21 * that.m13 + this.m22 * that.m23 + this.m23;
        return new AffineTransform(n00, n2, n3, n4, n5, n6, n7, n8, n9, n10, n11, n12);
    }
    
    public AffineTransform preConcatenate(final AffineTransform that) {
        final double n00 = that.m00 * this.m00 + that.m01 * this.m10 + that.m02 * this.m20;
        final double n2 = that.m00 * this.m01 + that.m01 * this.m11 + that.m02 * this.m21;
        final double n3 = that.m00 * this.m02 + that.m01 * this.m12 + that.m02 * this.m22;
        final double n4 = that.m00 * this.m03 + that.m01 * this.m13 + that.m02 * this.m23 + that.m03;
        final double n5 = that.m10 * this.m00 + that.m11 * this.m10 + that.m12 * this.m20;
        final double n6 = that.m10 * this.m01 + that.m11 * this.m11 + that.m12 * this.m21;
        final double n7 = that.m10 * this.m02 + that.m11 * this.m12 + that.m12 * this.m22;
        final double n8 = that.m10 * this.m03 + that.m11 * this.m13 + that.m12 * this.m23 + that.m13;
        final double n9 = that.m20 * this.m00 + that.m21 * this.m10 + that.m22 * this.m20;
        final double n10 = that.m20 * this.m01 + that.m21 * this.m11 + that.m22 * this.m21;
        final double n11 = that.m20 * this.m02 + that.m21 * this.m12 + that.m22 * this.m22;
        final double n12 = that.m20 * this.m03 + that.m21 * this.m13 + that.m22 * this.m23 + that.m23;
        return new AffineTransform(n00, n2, n3, n4, n5, n6, n7, n8, n9, n10, n11, n12);
    }
    
    public AffineTransform translate(final Vector3 vec) {
        return this.translate(vec.getX(), vec.getY(), vec.getZ());
    }
    
    public AffineTransform translate(final BlockVector3 vec) {
        return this.translate(vec.getX(), vec.getY(), vec.getZ());
    }
    
    public AffineTransform translate(final double x, final double y, final double z) {
        return this.concatenate(new AffineTransform(1.0, 0.0, 0.0, x, 0.0, 1.0, 0.0, y, 0.0, 0.0, 1.0, z));
    }
    
    public AffineTransform rotateX(final double theta) {
        final double cot = MathUtils.dCos(theta);
        final double sit = MathUtils.dSin(theta);
        return this.concatenate(new AffineTransform(1.0, 0.0, 0.0, 0.0, 0.0, cot, -sit, 0.0, 0.0, sit, cot, 0.0));
    }
    
    public AffineTransform rotateY(final double theta) {
        final double cot = MathUtils.dCos(theta);
        final double sit = MathUtils.dSin(theta);
        return this.concatenate(new AffineTransform(cot, 0.0, sit, 0.0, 0.0, 1.0, 0.0, 0.0, -sit, 0.0, cot, 0.0));
    }
    
    public AffineTransform rotateZ(final double theta) {
        final double cot = MathUtils.dCos(theta);
        final double sit = MathUtils.dSin(theta);
        return this.concatenate(new AffineTransform(cot, -sit, 0.0, 0.0, sit, cot, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0));
    }
    
    public AffineTransform scale(final double s) {
        return this.scale(s, s, s);
    }
    
    public AffineTransform scale(final double sx, final double sy, final double sz) {
        return this.concatenate(new AffineTransform(sx, 0.0, 0.0, 0.0, 0.0, sy, 0.0, 0.0, 0.0, 0.0, sz, 0.0));
    }
    
    public AffineTransform scale(final Vector3 vec) {
        return this.scale(vec.getX(), vec.getY(), vec.getZ());
    }
    
    public boolean isScaled(final Vector3 vector) {
        boolean flip = vector.getX() != 0.0 && this.m00 < 0.0;
        if (vector.getY() != 0.0 && this.m11 < 0.0) {
            flip = !flip;
        }
        if (vector.getZ() != 0.0 && this.m22 < 0.0) {
            flip = !flip;
        }
        if (flip) {
            return true;
        }
        if (vector.getX() != 0.0 && vector.getY() != 0.0 && ((this.m01 < 0.0 && this.m10 < 0.0) || (this.m01 > 0.0 && this.m10 > 0.0))) {
            flip = true;
        }
        if (vector.getX() != 0.0 && vector.getZ() != 0.0 && ((this.m02 < 0.0 && this.m20 < 0.0) || (this.m02 > 0.0 && this.m20 > 0.0))) {
            flip = !flip;
        }
        if (vector.getY() != 0.0 && vector.getZ() != 0.0 && ((this.m12 < 0.0 && this.m21 < 0.0) || (this.m12 > 0.0 && this.m21 > 0.0))) {
            flip = !flip;
        }
        return flip;
    }
    
    @Override
    public Vector3 apply(Vector3 vector) {
        final double x = vector.getX() * this.m00 + vector.getY() * this.m01 + vector.getZ() * this.m02 + this.m03;
        final double y = vector.getX() * this.m10 + vector.getY() * this.m11 + vector.getZ() * this.m12 + this.m13;
        final double z = vector.getX() * this.m20 + vector.getY() * this.m21 + vector.getZ() * this.m22 + this.m23;
        vector = vector.mutX(x);
        vector = vector.mutY(y);
        vector = vector.mutZ(z);
        return vector;
    }
    
    public AffineTransform combine(final AffineTransform other) {
        return this.concatenate(other);
    }
    
    @Override
    public Transform combine(final Transform other) {
        if (other instanceof Identity || other.isIdentity()) {
            return this;
        }
        if (other instanceof final AffineTransform affineTransform) {
            return this.concatenate(affineTransform);
        }
        return new CombinedTransform(new Transform[] { this, other });
    }
    
    public boolean isHorizontalFlip() {
        return this.m00 * this.m22 - this.m02 * this.m20 < 0.0;
    }
    
    public boolean isVerticalFlip() {
        return this.m11 < 0.0;
    }
    
    @Override
    public String toString() {
        return String.format("Affine[%g %g %g %g, %g %g %g %g, %g %g %g %g]}", this.m00, this.m01, this.m02, this.m03, this.m10, this.m11, this.m12, this.m13, this.m20, this.m21, this.m22, this.m23);
    }
}
