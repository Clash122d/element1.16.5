// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.CardanEulerSingularityException;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.util.MathArrays;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.Euclidean3D;
import ia.sh.org.apache.commons.math3.geometry.Vector;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.NotARotationMatrixException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import ia.sh.org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import ia.sh.org.apache.commons.math3.util.FastMath;
import java.io.Serializable;

public class aP implements Serializable
{
    public static final aP jW;
    public static final double jX = 1.0E-6;
    private static final long jY = -2153622329907944313L;
    private double jZ;
    private double ka;
    private double kb;
    private double kc;
    
    public aP(double jz, double ka, double kb, double kc, final boolean b) {
        if (b) {
            final double n = 1.0 / FastMath.sqrt(jz * jz + ka * ka + kb * kb + kc * kc);
            jz *= n;
            ka *= n;
            kb *= n;
            kc *= n;
        }
        this.jZ = jz;
        this.ka = ka;
        this.kb = kb;
        this.kc = kc;
    }
    
    @Deprecated
    public aP(final Vector3D vector3D, final double n) {
        this(vector3D, n, RotationConvention.VECTOR_OPERATOR);
    }
    
    public aP(final Vector3D vector3D, final double n, final RotationConvention rotationConvention) {
        final double norm = vector3D.getNorm();
        if (norm == 0.0) {
            throw new MathIllegalArgumentException(LocalizedFormats.ZERO_NORM_FOR_ROTATION_AXIS, new Object[0]);
        }
        final double n2 = (rotationConvention == RotationConvention.VECTOR_OPERATOR) ? (-0.5 * n) : (0.5 * n);
        final double n3 = FastMath.sin(n2) / norm;
        this.jZ = FastMath.cos(n2);
        this.ka = n3 * vector3D.getX();
        this.kb = n3 * vector3D.getY();
        this.kc = n3 * vector3D.getZ();
    }
    
    public aP(final double[][] array, final double n) {
        if (array.length != 3 || array[0].length != 3 || array[1].length != 3 || array[2].length != 3) {
            throw new NotARotationMatrixException(LocalizedFormats.ROTATION_MATRIX_DIMENSIONS, new Object[] { array.length, array[0].length });
        }
        final double[][] a = this.a(array, n);
        final double d = a[0][0] * (a[1][1] * a[2][2] - a[2][1] * a[1][2]) - a[1][0] * (a[0][1] * a[2][2] - a[2][1] * a[0][2]) + a[2][0] * (a[0][1] * a[1][2] - a[1][1] * a[0][2]);
        if (d < 0.0) {
            throw new NotARotationMatrixException(LocalizedFormats.CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT, new Object[] { d });
        }
        final double[] a2 = a(a);
        this.jZ = a2[0];
        this.ka = a2[1];
        this.kb = a2[2];
        this.kc = a2[3];
    }
    
    public aP(Vector3D normalize, Vector3D normalize2, Vector3D normalize3, Vector3D normalize4) {
        final Vector3D normalize5 = normalize.crossProduct(normalize2).normalize();
        normalize2 = normalize5.crossProduct(normalize).normalize();
        normalize = normalize.normalize();
        final Vector3D normalize6 = normalize3.crossProduct(normalize4).normalize();
        normalize4 = normalize6.crossProduct(normalize3).normalize();
        normalize3 = normalize3.normalize();
        final double[] a = a(new double[][] { { MathArrays.linearCombination(normalize.getX(), normalize3.getX(), normalize2.getX(), normalize4.getX(), normalize5.getX(), normalize6.getX()), MathArrays.linearCombination(normalize.getY(), normalize3.getX(), normalize2.getY(), normalize4.getX(), normalize5.getY(), normalize6.getX()), MathArrays.linearCombination(normalize.getZ(), normalize3.getX(), normalize2.getZ(), normalize4.getX(), normalize5.getZ(), normalize6.getX()) }, { MathArrays.linearCombination(normalize.getX(), normalize3.getY(), normalize2.getX(), normalize4.getY(), normalize5.getX(), normalize6.getY()), MathArrays.linearCombination(normalize.getY(), normalize3.getY(), normalize2.getY(), normalize4.getY(), normalize5.getY(), normalize6.getY()), MathArrays.linearCombination(normalize.getZ(), normalize3.getY(), normalize2.getZ(), normalize4.getY(), normalize5.getZ(), normalize6.getY()) }, { MathArrays.linearCombination(normalize.getX(), normalize3.getZ(), normalize2.getX(), normalize4.getZ(), normalize5.getX(), normalize6.getZ()), MathArrays.linearCombination(normalize.getY(), normalize3.getZ(), normalize2.getY(), normalize4.getZ(), normalize5.getY(), normalize6.getZ()), MathArrays.linearCombination(normalize.getZ(), normalize3.getZ(), normalize2.getZ(), normalize4.getZ(), normalize5.getZ(), normalize6.getZ()) } });
        this.jZ = a[0];
        this.ka = a[1];
        this.kb = a[2];
        this.kc = a[3];
    }
    
    public aP(final Vector3D vector3D, final Vector3D vector3D2) {
        final double n = vector3D.getNorm() * vector3D2.getNorm();
        if (n == 0.0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR, new Object[0]);
        }
        final double dotProduct = vector3D.dotProduct(vector3D2);
        if (dotProduct < -0.999999999999998 * n) {
            final Vector3D orthogonal = vector3D.orthogonal();
            this.jZ = 0.0;
            this.ka = -orthogonal.getX();
            this.kb = -orthogonal.getY();
            this.kc = -orthogonal.getZ();
        }
        else {
            this.jZ = FastMath.sqrt(0.5 * (1.0 + dotProduct / n));
            final double n2 = 1.0 / (2.0 * this.jZ * n);
            final Vector3D crossProduct = vector3D2.crossProduct(vector3D);
            this.ka = n2 * crossProduct.getX();
            this.kb = n2 * crossProduct.getY();
            this.kc = n2 * crossProduct.getZ();
        }
    }
    
    @Deprecated
    public aP(final RotationOrder rotationOrder, final double n, final double n2, final double n3) {
        this(rotationOrder, RotationConvention.VECTOR_OPERATOR, n, n2, n3);
    }
    
    public aP(final RotationOrder rotationOrder, final RotationConvention rotationConvention, final double n, final double n2, final double n3) {
        final aP ap = new aP(rotationOrder.getA1(), n, rotationConvention);
        final aP ap2 = new aP(rotationOrder.getA2(), n2, rotationConvention);
        final aP ap3 = new aP(rotationOrder.getA3(), n3, rotationConvention);
        ap2.b(ap3, rotationConvention);
        ap.b(ap3, rotationConvention);
        this.jZ = ap3.jZ;
        this.ka = ap3.ka;
        this.kb = ap3.kb;
        this.kc = ap3.kc;
    }
    
    private static double[] a(final double[][] array) {
        final double[] array2 = new double[4];
        final double n = array[0][0] + array[1][1] + array[2][2];
        if (n > -0.19) {
            array2[0] = 0.5 * FastMath.sqrt(n + 1.0);
            final double n2 = 0.25 / array2[0];
            array2[1] = n2 * (array[1][2] - array[2][1]);
            array2[2] = n2 * (array[2][0] - array[0][2]);
            array2[3] = n2 * (array[0][1] - array[1][0]);
        }
        else {
            final double n3 = array[0][0] - array[1][1] - array[2][2];
            if (n3 > -0.19) {
                array2[1] = 0.5 * FastMath.sqrt(n3 + 1.0);
                final double n4 = 0.25 / array2[1];
                array2[0] = n4 * (array[1][2] - array[2][1]);
                array2[2] = n4 * (array[0][1] + array[1][0]);
                array2[3] = n4 * (array[0][2] + array[2][0]);
            }
            else {
                final double n5 = array[1][1] - array[0][0] - array[2][2];
                if (n5 > -0.19) {
                    array2[2] = 0.5 * FastMath.sqrt(n5 + 1.0);
                    final double n6 = 0.25 / array2[2];
                    array2[0] = n6 * (array[2][0] - array[0][2]);
                    array2[1] = n6 * (array[0][1] + array[1][0]);
                    array2[3] = n6 * (array[2][1] + array[1][2]);
                }
                else {
                    array2[3] = 0.5 * FastMath.sqrt(array[2][2] - array[0][0] - array[1][1] + 1.0);
                    final double n7 = 0.25 / array2[3];
                    array2[0] = n7 * (array[0][1] - array[1][0]);
                    array2[1] = n7 * (array[0][2] + array[2][0]);
                    array2[2] = n7 * (array[2][1] + array[1][2]);
                }
            }
        }
        return array2;
    }
    
    public aP cL() {
        return new aP(-this.jZ, this.ka, this.kb, this.kc, false);
    }
    
    public double cM() {
        return this.jZ;
    }
    
    public double cN() {
        return this.ka;
    }
    
    public double cO() {
        return this.kb;
    }
    
    public double cP() {
        return this.kc;
    }
    
    @Deprecated
    public Vector3D cQ() {
        return this.a(RotationConvention.VECTOR_OPERATOR);
    }
    
    public Vector3D a(final RotationConvention rotationConvention) {
        final double n = this.ka * this.ka + this.kb * this.kb + this.kc * this.kc;
        if (n == 0.0) {
            return (rotationConvention == RotationConvention.VECTOR_OPERATOR) ? Vector3D.PLUS_I : Vector3D.MINUS_I;
        }
        final double n2 = (rotationConvention == RotationConvention.VECTOR_OPERATOR) ? 1.0 : -1.0;
        if (this.jZ < 0.0) {
            final double n3 = n2 / FastMath.sqrt(n);
            return new Vector3D(this.ka * n3, this.kb * n3, this.kc * n3);
        }
        final double n4 = -n2 / FastMath.sqrt(n);
        return new Vector3D(this.ka * n4, this.kb * n4, this.kc * n4);
    }
    
    public double cR() {
        if (this.jZ >= -0.1 && this.jZ <= 0.1) {
            return (this.jZ < 0.0) ? (2.0 * FastMath.acos(-this.jZ)) : (2.0 * FastMath.acos(this.jZ));
        }
        return 2.0 * ri.asin(FastMath.sqrt(this.ka * this.ka + this.kb * this.kb + this.kc * this.kc));
    }
    
    @Deprecated
    public double[] a(final RotationOrder rotationOrder) {
        return this.b(rotationOrder, RotationConvention.VECTOR_OPERATOR);
    }
    
    public double[] a(final RotationOrder rotationOrder, final RotationConvention rotationConvention) {
        final double[] b = this.b(rotationOrder, rotationConvention);
        b[0] = Math.toDegrees(b[0]);
        b[1] = Math.toDegrees(b[1]);
        b[2] = Math.toDegrees(b[2]);
        return b;
    }
    
    public double[] b(final RotationOrder rotationOrder, final RotationConvention rotationConvention) {
        if (rotationConvention == RotationConvention.VECTOR_OPERATOR) {
            if (rotationOrder == RotationOrder.XYZ) {
                final Vector3D a = this.a(Vector3D.PLUS_K);
                final Vector3D b = this.b(Vector3D.PLUS_I);
                if (b.getZ() >= -0.9999999999 && b.getZ() <= 0.9999999999) {
                    return new double[] { ri.atan2(-a.getY(), a.getZ()), ri.asin(b.getZ()), ri.atan2(-b.getY(), b.getX()) };
                }
                throw new CardanEulerSingularityException(true);
            }
            else if (rotationOrder == RotationOrder.XZY) {
                final Vector3D a2 = this.a(Vector3D.PLUS_J);
                final Vector3D b2 = this.b(Vector3D.PLUS_I);
                if (b2.getY() >= -0.9999999999 && b2.getY() <= 0.9999999999) {
                    return new double[] { ri.atan2(a2.getZ(), a2.getY()), -ri.asin(b2.getY()), ri.atan2(b2.getZ(), b2.getX()) };
                }
                throw new CardanEulerSingularityException(true);
            }
            else {
                if (rotationOrder == RotationOrder.YXZ) {
                    final Vector3D a3 = this.a(Vector3D.PLUS_K);
                    final Vector3D b3 = this.b(Vector3D.PLUS_J);
                    return new double[] { ri.atan2(a3.getX(), a3.getZ()), -ri.asin(b3.getZ()), ri.atan2(b3.getX(), b3.getY()) };
                }
                if (rotationOrder == RotationOrder.YZX) {
                    final Vector3D a4 = this.a(Vector3D.PLUS_I);
                    final Vector3D b4 = this.b(Vector3D.PLUS_J);
                    if (b4.getX() >= -0.9999999999 && b4.getX() <= 0.9999999999) {
                        return new double[] { ri.atan2(-a4.getZ(), a4.getX()), ri.asin(b4.getX()), ri.atan2(-b4.getZ(), b4.getY()) };
                    }
                    throw new CardanEulerSingularityException(true);
                }
                else if (rotationOrder == RotationOrder.ZXY) {
                    final Vector3D a5 = this.a(Vector3D.PLUS_J);
                    final Vector3D b5 = this.b(Vector3D.PLUS_K);
                    if (b5.getY() >= -0.9999999999 && b5.getY() <= 0.9999999999) {
                        return new double[] { ri.atan2(-a5.getX(), a5.getY()), ri.asin(b5.getY()), ri.atan2(-b5.getX(), b5.getZ()) };
                    }
                    throw new CardanEulerSingularityException(true);
                }
                else if (rotationOrder == RotationOrder.ZYX) {
                    final Vector3D a6 = this.a(Vector3D.PLUS_I);
                    final Vector3D b6 = this.b(Vector3D.PLUS_K);
                    if (b6.getX() >= -0.9999999999 && b6.getX() <= 0.9999999999) {
                        return new double[] { ri.atan2(a6.getY(), a6.getX()), -ri.asin(b6.getX()), ri.atan2(b6.getY(), b6.getZ()) };
                    }
                    throw new CardanEulerSingularityException(true);
                }
                else if (rotationOrder == RotationOrder.XYX) {
                    final Vector3D a7 = this.a(Vector3D.PLUS_I);
                    final Vector3D b7 = this.b(Vector3D.PLUS_I);
                    if (b7.getX() >= -0.9999999999 && b7.getX() <= 0.9999999999) {
                        return new double[] { ri.atan2(a7.getY(), -a7.getZ()), FastMath.acos(b7.getX()), ri.atan2(b7.getY(), b7.getZ()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
                else if (rotationOrder == RotationOrder.XZX) {
                    final Vector3D a8 = this.a(Vector3D.PLUS_I);
                    final Vector3D b8 = this.b(Vector3D.PLUS_I);
                    if (b8.getX() >= -0.9999999999 && b8.getX() <= 0.9999999999) {
                        return new double[] { ri.atan2(a8.getZ(), a8.getY()), FastMath.acos(b8.getX()), ri.atan2(b8.getZ(), -b8.getY()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
                else if (rotationOrder == RotationOrder.YXY) {
                    final Vector3D a9 = this.a(Vector3D.PLUS_J);
                    final Vector3D b9 = this.b(Vector3D.PLUS_J);
                    if (b9.getY() >= -0.9999999999 && b9.getY() <= 0.9999999999) {
                        return new double[] { ri.atan2(a9.getX(), a9.getZ()), FastMath.acos(b9.getY()), ri.atan2(b9.getX(), -b9.getZ()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
                else if (rotationOrder == RotationOrder.YZY) {
                    final Vector3D a10 = this.a(Vector3D.PLUS_J);
                    final Vector3D b10 = this.b(Vector3D.PLUS_J);
                    if (b10.getY() >= -0.9999999999 && b10.getY() <= 0.9999999999) {
                        return new double[] { ri.atan2(a10.getZ(), -a10.getX()), FastMath.acos(b10.getY()), ri.atan2(b10.getZ(), b10.getX()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
                else if (rotationOrder == RotationOrder.ZXZ) {
                    final Vector3D a11 = this.a(Vector3D.PLUS_K);
                    final Vector3D b11 = this.b(Vector3D.PLUS_K);
                    if (b11.getZ() >= -0.9999999999 && b11.getZ() <= 0.9999999999) {
                        return new double[] { ri.atan2(a11.getX(), -a11.getY()), FastMath.acos(b11.getZ()), ri.atan2(b11.getX(), b11.getY()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
                else {
                    final Vector3D a12 = this.a(Vector3D.PLUS_K);
                    final Vector3D b12 = this.b(Vector3D.PLUS_K);
                    if (b12.getZ() >= -0.9999999999 && b12.getZ() <= 0.9999999999) {
                        return new double[] { ri.atan2(a12.getY(), a12.getX()), FastMath.acos(b12.getZ()), ri.atan2(b12.getY(), -b12.getX()) };
                    }
                    throw new CardanEulerSingularityException(false);
                }
            }
        }
        else if (rotationOrder == RotationOrder.XYZ) {
            final Vector3D a13 = this.a(Vector3D.PLUS_I);
            final Vector3D b13 = this.b(Vector3D.PLUS_K);
            if (b13.getX() >= -0.9999999999 && b13.getX() <= 0.9999999999) {
                return new double[] { ri.atan2(-b13.getY(), b13.getZ()), ri.asin(b13.getX()), ri.atan2(-a13.getY(), a13.getX()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.XZY) {
            final Vector3D a14 = this.a(Vector3D.PLUS_I);
            final Vector3D b14 = this.b(Vector3D.PLUS_J);
            if (b14.getX() >= -0.9999999999 && b14.getX() <= 0.9999999999) {
                return new double[] { ri.atan2(b14.getZ(), b14.getY()), -ri.asin(b14.getX()), ri.atan2(a14.getZ(), a14.getX()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.YXZ) {
            final Vector3D a15 = this.a(Vector3D.PLUS_J);
            final Vector3D b15 = this.b(Vector3D.PLUS_K);
            if (b15.getY() >= -0.9999999999 && b15.getY() <= 0.9999999999) {
                return new double[] { ri.atan2(b15.getX(), b15.getZ()), -ri.asin(b15.getY()), ri.atan2(a15.getX(), a15.getY()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.YZX) {
            final Vector3D a16 = this.a(Vector3D.PLUS_J);
            final Vector3D b16 = this.b(Vector3D.PLUS_I);
            if (b16.getY() >= -0.9999999999 && b16.getY() <= 0.9999999999) {
                return new double[] { ri.atan2(-b16.getZ(), b16.getX()), ri.asin(b16.getY()), ri.atan2(-a16.getZ(), a16.getY()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.ZXY) {
            final Vector3D a17 = this.a(Vector3D.PLUS_K);
            final Vector3D b17 = this.b(Vector3D.PLUS_J);
            if (b17.getZ() >= -0.9999999999 && b17.getZ() <= 0.9999999999) {
                return new double[] { ri.atan2(-b17.getX(), b17.getY()), ri.asin(b17.getZ()), ri.atan2(-a17.getX(), a17.getZ()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.ZYX) {
            final Vector3D a18 = this.a(Vector3D.PLUS_K);
            final Vector3D b18 = this.b(Vector3D.PLUS_I);
            if (b18.getZ() >= -0.9999999999 && b18.getZ() <= 0.9999999999) {
                return new double[] { ri.atan2(b18.getY(), b18.getX()), -ri.asin(b18.getZ()), ri.atan2(a18.getY(), a18.getZ()) };
            }
            throw new CardanEulerSingularityException(true);
        }
        else if (rotationOrder == RotationOrder.XYX) {
            final Vector3D a19 = this.a(Vector3D.PLUS_I);
            final Vector3D b19 = this.b(Vector3D.PLUS_I);
            if (b19.getX() >= -0.9999999999 && b19.getX() <= 0.9999999999) {
                return new double[] { ri.atan2(b19.getY(), -b19.getZ()), FastMath.acos(b19.getX()), ri.atan2(a19.getY(), a19.getZ()) };
            }
            throw new CardanEulerSingularityException(false);
        }
        else if (rotationOrder == RotationOrder.XZX) {
            final Vector3D a20 = this.a(Vector3D.PLUS_I);
            final Vector3D b20 = this.b(Vector3D.PLUS_I);
            if (b20.getX() >= -0.9999999999 && b20.getX() <= 0.9999999999) {
                return new double[] { ri.atan2(b20.getZ(), b20.getY()), FastMath.acos(b20.getX()), ri.atan2(a20.getZ(), -a20.getY()) };
            }
            throw new CardanEulerSingularityException(false);
        }
        else if (rotationOrder == RotationOrder.YXY) {
            final Vector3D a21 = this.a(Vector3D.PLUS_J);
            final Vector3D b21 = this.b(Vector3D.PLUS_J);
            if (b21.getY() >= -0.9999999999 && b21.getY() <= 0.9999999999) {
                return new double[] { ri.atan2(b21.getX(), b21.getZ()), FastMath.acos(b21.getY()), ri.atan2(a21.getX(), -a21.getZ()) };
            }
            throw new CardanEulerSingularityException(false);
        }
        else if (rotationOrder == RotationOrder.YZY) {
            final Vector3D a22 = this.a(Vector3D.PLUS_J);
            final Vector3D b22 = this.b(Vector3D.PLUS_J);
            if (b22.getY() >= -0.9999999999 && b22.getY() <= 0.9999999999) {
                return new double[] { ri.atan2(b22.getZ(), -b22.getX()), FastMath.acos(b22.getY()), ri.atan2(a22.getZ(), a22.getX()) };
            }
            throw new CardanEulerSingularityException(false);
        }
        else if (rotationOrder == RotationOrder.ZXZ) {
            final Vector3D a23 = this.a(Vector3D.PLUS_K);
            final Vector3D b23 = this.b(Vector3D.PLUS_K);
            if (b23.getZ() >= -0.9999999999 && b23.getZ() <= 0.9999999999) {
                return new double[] { ri.atan2(b23.getX(), -b23.getY()), FastMath.acos(b23.getZ()), ri.atan2(a23.getX(), a23.getY()) };
            }
            throw new CardanEulerSingularityException(false);
        }
        else {
            final Vector3D a24 = this.a(Vector3D.PLUS_K);
            final Vector3D b24 = this.b(Vector3D.PLUS_K);
            if (b24.getZ() >= -0.9999999999 && b24.getZ() <= 0.9999999999) {
                return new double[] { ri.atan2(b24.getY(), b24.getX()), FastMath.acos(b24.getZ()), ri.atan2(a24.getY(), -a24.getX()) };
            }
            throw new CardanEulerSingularityException(false);
        }
    }
    
    public double[][] cS() {
        final double n = this.jZ * this.jZ;
        final double n2 = this.jZ * this.ka;
        final double n3 = this.jZ * this.kb;
        final double n4 = this.jZ * this.kc;
        final double n5 = this.ka * this.ka;
        final double n6 = this.ka * this.kb;
        final double n7 = this.ka * this.kc;
        final double n8 = this.kb * this.kb;
        final double n9 = this.kb * this.kc;
        final double n10 = this.kc * this.kc;
        final double[][] array = { new double[3], new double[3], new double[3] };
        array[0][0] = 2.0 * (n + n5) - 1.0;
        array[1][0] = 2.0 * (n6 - n4);
        array[2][0] = 2.0 * (n7 + n3);
        array[0][1] = 2.0 * (n6 + n4);
        array[1][1] = 2.0 * (n + n8) - 1.0;
        array[2][1] = 2.0 * (n9 - n2);
        array[0][2] = 2.0 * (n7 - n3);
        array[1][2] = 2.0 * (n9 + n2);
        array[2][2] = 2.0 * (n + n10) - 1.0;
        return array;
    }
    
    public Vector3D a(final Vector3D vector3D) {
        final double x = vector3D.getX();
        final double y = vector3D.getY();
        final double z = vector3D.getZ();
        final double n = this.ka * x + this.kb * y + this.kc * z;
        return new Vector3D(2.0 * (this.jZ * (x * this.jZ - (this.kb * z - this.kc * y)) + n * this.ka) - x, 2.0 * (this.jZ * (y * this.jZ - (this.kc * x - this.ka * z)) + n * this.kb) - y, 2.0 * (this.jZ * (z * this.jZ - (this.ka * y - this.kb * x)) + n * this.kc) - z);
    }
    
    public void a(final double[] array, final double[] array2) {
        final double n = array[0];
        final double n2 = array[1];
        final double n3 = array[2];
        final double n4 = this.ka * n + this.kb * n2 + this.kc * n3;
        array2[0] = 2.0 * (this.jZ * (n * this.jZ - (this.kb * n3 - this.kc * n2)) + n4 * this.ka) - n;
        array2[1] = 2.0 * (this.jZ * (n2 * this.jZ - (this.kc * n - this.ka * n3)) + n4 * this.kb) - n2;
        array2[2] = 2.0 * (this.jZ * (n3 * this.jZ - (this.ka * n2 - this.kb * n)) + n4 * this.kc) - n3;
    }
    
    public Vector3D b(final Vector3D vector3D) {
        final double x = vector3D.getX();
        final double y = vector3D.getY();
        final double z = vector3D.getZ();
        final double n = this.ka * x + this.kb * y + this.kc * z;
        final double n2 = -this.jZ;
        return new Vector3D(2.0 * (n2 * (x * n2 - (this.kb * z - this.kc * y)) + n * this.ka) - x, 2.0 * (n2 * (y * n2 - (this.kc * x - this.ka * z)) + n * this.kb) - y, 2.0 * (n2 * (z * n2 - (this.ka * y - this.kb * x)) + n * this.kc) - z);
    }
    
    public void b(final double[] array, final double[] array2) {
        final double n = array[0];
        final double n2 = array[1];
        final double n3 = array[2];
        final double n4 = this.ka * n + this.kb * n2 + this.kc * n3;
        final double n5 = -this.jZ;
        array2[0] = 2.0 * (n5 * (n * n5 - (this.kb * n3 - this.kc * n2)) + n4 * this.ka) - n;
        array2[1] = 2.0 * (n5 * (n2 * n5 - (this.kc * n - this.ka * n3)) + n4 * this.kb) - n2;
        array2[2] = 2.0 * (n5 * (n3 * n5 - (this.ka * n2 - this.kb * n)) + n4 * this.kc) - n3;
    }
    
    public aP a(final aP ap) {
        return this.a(ap, RotationConvention.VECTOR_OPERATOR);
    }
    
    public aP a(final aP ap, final RotationConvention rotationConvention) {
        return (rotationConvention == RotationConvention.VECTOR_OPERATOR) ? this.b(ap) : ap.b(this);
    }
    
    private aP b(final aP ap) {
        return new aP(ap.jZ * this.jZ - (ap.ka * this.ka + ap.kb * this.kb + ap.kc * this.kc), ap.ka * this.jZ + ap.jZ * this.ka + (ap.kb * this.kc - ap.kc * this.kb), ap.kb * this.jZ + ap.jZ * this.kb + (ap.kc * this.ka - ap.ka * this.kc), ap.kc * this.jZ + ap.jZ * this.kc + (ap.ka * this.kb - ap.kb * this.ka), false);
    }
    
    public void c(final aP ap) {
        this.b(ap, RotationConvention.VECTOR_OPERATOR);
    }
    
    public void b(final aP ap, final RotationConvention rotationConvention) {
        if (rotationConvention == RotationConvention.VECTOR_OPERATOR) {
            this.d(ap);
        }
        else {
            ap.d(this);
        }
    }
    
    private void d(final aP ap) {
        final double jz = ap.jZ * this.jZ - (ap.ka * this.ka + ap.kb * this.kb + ap.kc * this.kc);
        final double ka = ap.ka * this.jZ + ap.jZ * this.ka + (ap.kb * this.kc - ap.kc * this.kb);
        final double kb = ap.kb * this.jZ + ap.jZ * this.kb + (ap.kc * this.ka - ap.ka * this.kc);
        final double kc = ap.kc * this.jZ + ap.jZ * this.kc + (ap.ka * this.kb - ap.kb * this.ka);
        ap.jZ = jz;
        ap.ka = ka;
        ap.kb = kb;
        ap.kc = kc;
    }
    
    public aP e(final aP ap) {
        return this.c(ap, RotationConvention.VECTOR_OPERATOR);
    }
    
    public aP c(final aP ap, final RotationConvention rotationConvention) {
        return (rotationConvention == RotationConvention.VECTOR_OPERATOR) ? this.f(ap) : ap.b(this.cL());
    }
    
    private aP f(final aP ap) {
        return new aP(-ap.jZ * this.jZ - (ap.ka * this.ka + ap.kb * this.kb + ap.kc * this.kc), -ap.ka * this.jZ + ap.jZ * this.ka + (ap.kb * this.kc - ap.kc * this.kb), -ap.kb * this.jZ + ap.jZ * this.kb + (ap.kc * this.ka - ap.ka * this.kc), -ap.kc * this.jZ + ap.jZ * this.kc + (ap.ka * this.kb - ap.kb * this.ka), false);
    }
    
    private double[][] a(final double[][] array, final double n) {
        final double[] array2 = array[0];
        final double[] array3 = array[1];
        final double[] array4 = array[2];
        double n2 = array2[0];
        double n3 = array2[1];
        double n4 = array2[2];
        double n5 = array3[0];
        double n6 = array3[1];
        double n7 = array3[2];
        double n8 = array4[0];
        double n9 = array4[1];
        double n10 = array4[2];
        double n11 = 0.0;
        final double[][] array5 = new double[3][3];
        final double[] array6 = array5[0];
        final double[] array7 = array5[1];
        final double[] array8 = array5[2];
        int n12 = 0;
        while (++n12 < 11) {
            final double n13 = array2[0] * n2 + array3[0] * n5 + array4[0] * n8;
            final double n14 = array2[1] * n2 + array3[1] * n5 + array4[1] * n8;
            final double n15 = array2[2] * n2 + array3[2] * n5 + array4[2] * n8;
            final double n16 = array2[0] * n3 + array3[0] * n6 + array4[0] * n9;
            final double n17 = array2[1] * n3 + array3[1] * n6 + array4[1] * n9;
            final double n18 = array2[2] * n3 + array3[2] * n6 + array4[2] * n9;
            final double n19 = array2[0] * n4 + array3[0] * n7 + array4[0] * n10;
            final double n20 = array2[1] * n4 + array3[1] * n7 + array4[1] * n10;
            final double n21 = array2[2] * n4 + array3[2] * n7 + array4[2] * n10;
            array6[0] = n2 - 0.5 * (n2 * n13 + n3 * n14 + n4 * n15 - array2[0]);
            array6[1] = n3 - 0.5 * (n2 * n16 + n3 * n17 + n4 * n18 - array2[1]);
            array6[2] = n4 - 0.5 * (n2 * n19 + n3 * n20 + n4 * n21 - array2[2]);
            array7[0] = n5 - 0.5 * (n5 * n13 + n6 * n14 + n7 * n15 - array3[0]);
            array7[1] = n6 - 0.5 * (n5 * n16 + n6 * n17 + n7 * n18 - array3[1]);
            array7[2] = n7 - 0.5 * (n5 * n19 + n6 * n20 + n7 * n21 - array3[2]);
            array8[0] = n8 - 0.5 * (n8 * n13 + n9 * n14 + n10 * n15 - array4[0]);
            array8[1] = n9 - 0.5 * (n8 * n16 + n9 * n17 + n10 * n18 - array4[1]);
            array8[2] = n10 - 0.5 * (n8 * n19 + n9 * n20 + n10 * n21 - array4[2]);
            final double n22 = array6[0] - array2[0];
            final double n23 = array6[1] - array2[1];
            final double n24 = array6[2] - array2[2];
            final double n25 = array7[0] - array3[0];
            final double n26 = array7[1] - array3[1];
            final double n27 = array7[2] - array3[2];
            final double n28 = array8[0] - array4[0];
            final double n29 = array8[1] - array4[1];
            final double n30 = array8[2] - array4[2];
            final double n31 = n22 * n22 + n23 * n23 + n24 * n24 + n25 * n25 + n26 * n26 + n27 * n27 + n28 * n28 + n29 * n29 + n30 * n30;
            if (FastMath.abs(n31 - n11) <= n) {
                return array5;
            }
            n2 = array6[0];
            n3 = array6[1];
            n4 = array6[2];
            n5 = array7[0];
            n6 = array7[1];
            n7 = array7[2];
            n8 = array8[0];
            n9 = array8[1];
            n10 = array8[2];
            n11 = n31;
        }
        throw new NotARotationMatrixException(LocalizedFormats.UNABLE_TO_ORTHOGONOLIZE_MATRIX, new Object[] { n12 - 1 });
    }
    
    public static double a(final aP ap, final aP ap2) {
        return ap.f(ap2).cR();
    }
    
    public aP cT() {
        return new aP(this.jZ, this.ka, this.kb, this.kc, false);
    }
    
    static {
        jW = new aP(1.0, 0.0, 0.0, 0.0, false);
    }
}
