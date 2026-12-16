// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

import java.text.NumberFormat;
import ia.sh.org.apache.commons.math3.geometry.Point;
import ia.sh.org.apache.commons.math3.util.MathUtils;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.geometry.Space;
import ia.sh.org.apache.commons.math3.util.MathArrays;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.DimensionMismatchException;
import java.io.Serializable;
import ia.sh.org.apache.commons.math3.geometry.Vector;

public class Vector3D implements Vector<Euclidean3D>, Serializable
{
    public static final Vector3D ZERO;
    public static final Vector3D PLUS_I;
    public static final Vector3D MINUS_I;
    public static final Vector3D PLUS_J;
    public static final Vector3D MINUS_J;
    public static final Vector3D PLUS_K;
    public static final Vector3D MINUS_K;
    public static final Vector3D NaN;
    public static final Vector3D POSITIVE_INFINITY;
    public static final Vector3D NEGATIVE_INFINITY;
    private static final long serialVersionUID = 1313493323784566947L;
    private final double x;
    private final double y;
    private final double z;
    
    public Vector3D(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public Vector3D(final double[] array) {
        if (array.length != 3) {
            throw new DimensionMismatchException(array.length, 3);
        }
        this.x = array[0];
        this.y = array[1];
        this.z = array[2];
    }
    
    public Vector3D(final double n, final double n2) {
        final double cos = FastMath.cos(n2);
        this.x = FastMath.cos(n) * cos;
        this.y = FastMath.sin(n) * cos;
        this.z = FastMath.sin(n2);
    }
    
    public Vector3D(final double n, final Vector3D vector3D) {
        this.x = n * vector3D.x;
        this.y = n * vector3D.y;
        this.z = n * vector3D.z;
    }
    
    public Vector3D(final double n, final Vector3D vector3D, final double n2, final Vector3D vector3D2) {
        this.x = MathArrays.linearCombination(n, vector3D.x, n2, vector3D2.x);
        this.y = MathArrays.linearCombination(n, vector3D.y, n2, vector3D2.y);
        this.z = MathArrays.linearCombination(n, vector3D.z, n2, vector3D2.z);
    }
    
    public Vector3D(final double n, final Vector3D vector3D, final double n2, final Vector3D vector3D2, final double n3, final Vector3D vector3D3) {
        this.x = MathArrays.linearCombination(n, vector3D.x, n2, vector3D2.x, n3, vector3D3.x);
        this.y = MathArrays.linearCombination(n, vector3D.y, n2, vector3D2.y, n3, vector3D3.y);
        this.z = MathArrays.linearCombination(n, vector3D.z, n2, vector3D2.z, n3, vector3D3.z);
    }
    
    public Vector3D(final double n, final Vector3D vector3D, final double n2, final Vector3D vector3D2, final double n3, final Vector3D vector3D3, final double n4, final Vector3D vector3D4) {
        this.x = MathArrays.linearCombination(n, vector3D.x, n2, vector3D2.x, n3, vector3D3.x, n4, vector3D4.x);
        this.y = MathArrays.linearCombination(n, vector3D.y, n2, vector3D2.y, n3, vector3D3.y, n4, vector3D4.y);
        this.z = MathArrays.linearCombination(n, vector3D.z, n2, vector3D2.z, n3, vector3D3.z, n4, vector3D4.z);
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
    
    public double[] toArray() {
        return new double[] { this.x, this.y, this.z };
    }
    
    public Space getSpace() {
        return Euclidean3D.getInstance();
    }
    
    public Vector3D getZero() {
        return Vector3D.ZERO;
    }
    
    public double getNorm1() {
        return FastMath.abs(this.x) + FastMath.abs(this.y) + FastMath.abs(this.z);
    }
    
    public double getNorm() {
        return FastMath.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    
    public double getNormSq() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }
    
    public double getNormInf() {
        return FastMath.max(FastMath.max(FastMath.abs(this.x), FastMath.abs(this.y)), FastMath.abs(this.z));
    }
    
    public double getAlpha() {
        return FastMath.atan2(this.y, this.x);
    }
    
    public double getDelta() {
        return FastMath.asin(this.z / this.getNorm());
    }
    
    public Vector3D add(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return new Vector3D(this.x + vector3D.x, this.y + vector3D.y, this.z + vector3D.z);
    }
    
    public Vector3D add(final double n, final Vector<Euclidean3D> vector) {
        return new Vector3D(1.0, this, n, (Vector3D)vector);
    }
    
    public Vector3D subtract(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return new Vector3D(this.x - vector3D.x, this.y - vector3D.y, this.z - vector3D.z);
    }
    
    public Vector3D subtract(final double n, final Vector<Euclidean3D> vector) {
        return new Vector3D(1.0, this, -n, (Vector3D)vector);
    }
    
    public Vector3D normalize() {
        final double norm = this.getNorm();
        if (norm == 0.0) {
            throw new MathArithmeticException(LocalizedFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, new Object[0]);
        }
        return this.scalarMultiply(1.0 / norm);
    }
    
    public Vector3D orthogonal() {
        final double n = 0.6 * this.getNorm();
        if (n == 0.0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        }
        if (FastMath.abs(this.x) <= n) {
            final double n2 = 1.0 / FastMath.sqrt(this.y * this.y + this.z * this.z);
            return new Vector3D(0.0, n2 * this.z, -n2 * this.y);
        }
        if (FastMath.abs(this.y) <= n) {
            final double n3 = 1.0 / FastMath.sqrt(this.x * this.x + this.z * this.z);
            return new Vector3D(-n3 * this.z, 0.0, n3 * this.x);
        }
        final double n4 = 1.0 / FastMath.sqrt(this.x * this.x + this.y * this.y);
        return new Vector3D(n4 * this.y, -n4 * this.x, 0.0);
    }
    
    public static double angle(final Vector3D vector3D, final Vector3D vector3D2) {
        final double n = vector3D.getNorm() * vector3D2.getNorm();
        if (n == 0.0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        }
        final double dotProduct = vector3D.dotProduct(vector3D2);
        final double n2 = n * 0.9999;
        if (dotProduct >= -n2 && dotProduct <= n2) {
            return FastMath.acos(dotProduct / n);
        }
        final Vector3D crossProduct = crossProduct(vector3D, vector3D2);
        if (dotProduct >= 0.0) {
            return FastMath.asin(crossProduct.getNorm() / n);
        }
        return 3.141592653589793 - FastMath.asin(crossProduct.getNorm() / n);
    }
    
    public Vector3D negate() {
        return new Vector3D(-this.x, -this.y, -this.z);
    }
    
    public Vector3D scalarMultiply(final double n) {
        return new Vector3D(n * this.x, n * this.y, n * this.z);
    }
    
    public boolean isNaN() {
        return Double.isNaN(this.x) || Double.isNaN(this.y) || Double.isNaN(this.z);
    }
    
    public boolean isInfinite() {
        return !this.isNaN() && (Double.isInfinite(this.x) || Double.isInfinite(this.y) || Double.isInfinite(this.z));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vector3D)) {
            return false;
        }
        final Vector3D vector3D = (Vector3D)o;
        if (vector3D.isNaN()) {
            return this.isNaN();
        }
        return this.x == vector3D.x && this.y == vector3D.y && this.z == vector3D.z;
    }
    
    @Override
    public int hashCode() {
        if (this.isNaN()) {
            return 642;
        }
        return 643 * (164 * MathUtils.hash(this.x) + 3 * MathUtils.hash(this.y) + MathUtils.hash(this.z));
    }
    
    public double dotProduct(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return MathArrays.linearCombination(this.x, vector3D.x, this.y, vector3D.y, this.z, vector3D.z);
    }
    
    public Vector3D crossProduct(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return new Vector3D(MathArrays.linearCombination(this.y, vector3D.z, -this.z, vector3D.y), MathArrays.linearCombination(this.z, vector3D.x, -this.x, vector3D.z), MathArrays.linearCombination(this.x, vector3D.y, -this.y, vector3D.x));
    }
    
    public double distance1(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return FastMath.abs(vector3D.x - this.x) + FastMath.abs(vector3D.y - this.y) + FastMath.abs(vector3D.z - this.z);
    }
    
    public double distance(final Vector<Euclidean3D> vector) {
        return this.distance((Point<Euclidean3D>)vector);
    }
    
    public double distance(final Point<Euclidean3D> point) {
        final Vector3D vector3D = (Vector3D)point;
        final double n = vector3D.x - this.x;
        final double n2 = vector3D.y - this.y;
        final double n3 = vector3D.z - this.z;
        return FastMath.sqrt(n * n + n2 * n2 + n3 * n3);
    }
    
    public double distanceInf(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        return FastMath.max(FastMath.max(FastMath.abs(vector3D.x - this.x), FastMath.abs(vector3D.y - this.y)), FastMath.abs(vector3D.z - this.z));
    }
    
    public double distanceSq(final Vector<Euclidean3D> vector) {
        final Vector3D vector3D = (Vector3D)vector;
        final double n = vector3D.x - this.x;
        final double n2 = vector3D.y - this.y;
        final double n3 = vector3D.z - this.z;
        return n * n + n2 * n2 + n3 * n3;
    }
    
    public static double dotProduct(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.dotProduct(vector3D2);
    }
    
    public static Vector3D crossProduct(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.crossProduct(vector3D2);
    }
    
    public static double distance1(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.distance1(vector3D2);
    }
    
    public static double distance(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.distance(vector3D2);
    }
    
    public static double distanceInf(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.distanceInf(vector3D2);
    }
    
    public static double distanceSq(final Vector3D vector3D, final Vector3D vector3D2) {
        return vector3D.distanceSq(vector3D2);
    }
    
    @Override
    public String toString() {
        return Vector3DFormat.getInstance().format(this);
    }
    
    public String toString(final NumberFormat numberFormat) {
        return new Vector3DFormat(numberFormat).format(this);
    }
    
    static {
        ZERO = new Vector3D(0.0, 0.0, 0.0);
        PLUS_I = new Vector3D(1.0, 0.0, 0.0);
        MINUS_I = new Vector3D(-1.0, 0.0, 0.0);
        PLUS_J = new Vector3D(0.0, 1.0, 0.0);
        MINUS_J = new Vector3D(0.0, -1.0, 0.0);
        PLUS_K = new Vector3D(0.0, 0.0, 1.0);
        MINUS_K = new Vector3D(0.0, 0.0, -1.0);
        NaN = new Vector3D(Double.NaN, Double.NaN, Double.NaN);
        POSITIVE_INFINITY = new Vector3D(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
        NEGATIVE_INFINITY = new Vector3D(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
    }
}
