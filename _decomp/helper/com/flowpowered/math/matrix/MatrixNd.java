// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.matrix;

import com.flowpowered.math.vector.Vectord;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.vector.Vector3d;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.imaginary.Quaterniond;
import com.flowpowered.math.imaginary.Complexd;
import java.util.Arrays;
import com.flowpowered.math.vector.VectorNd;
import java.io.Serializable;

public class MatrixNd implements Matrixd, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final MatrixNd IDENTITY_2;
    public static final MatrixNd IDENTITY_3;
    public static final MatrixNd IDENTITY_4;
    private final double[][] mat;
    
    public MatrixNd(final int size) {
        if (size < 2) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        this.mat = new double[size][size];
        this.setIdentity();
    }
    
    public MatrixNd(final Matrix2d m) {
        this.mat = new double[][] { { m.get(0, 0), m.get(0, 1) }, { m.get(1, 0), m.get(1, 1) } };
    }
    
    public MatrixNd(final Matrix3d m) {
        this.mat = new double[][] { { m.get(0, 0), m.get(0, 1), m.get(0, 2) }, { m.get(1, 0), m.get(1, 1), m.get(1, 2) }, { m.get(2, 0), m.get(2, 1), m.get(2, 2) } };
    }
    
    public MatrixNd(final Matrix4d m) {
        this.mat = new double[][] { { m.get(0, 0), m.get(0, 1), m.get(0, 2), m.get(0, 3) }, { m.get(1, 0), m.get(1, 1), m.get(1, 2), m.get(1, 3) }, { m.get(2, 0), m.get(2, 1), m.get(2, 2), m.get(2, 3) }, { m.get(3, 0), m.get(3, 1), m.get(3, 2), m.get(3, 3) } };
    }
    
    public MatrixNd(final double... m) {
        if (m.length < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        final int size = (int)Math.ceil(Math.sqrt(m.length));
        this.mat = new double[size][size];
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                final int index = col + row * size;
                if (index < m.length) {
                    this.mat[row][col] = m[index];
                }
                else {
                    this.mat[row][col] = 0.0;
                }
            }
        }
    }
    
    public MatrixNd(final MatrixNd m) {
        this.mat = deepClone(m.mat);
    }
    
    public int size() {
        return this.mat.length;
    }
    
    @Override
    public double get(final int row, final int col) {
        return this.mat[row][col];
    }
    
    @Override
    public VectorNd getRow(final int row) {
        final int size = this.size();
        final VectorNd d = new VectorNd(size);
        for (int col = 0; col < size; ++col) {
            d.set(col, this.get(row, col));
        }
        return d;
    }
    
    @Override
    public VectorNd getColumn(final int col) {
        final int size = this.size();
        final VectorNd d = new VectorNd(size);
        for (int row = 0; row < size; ++row) {
            d.set(row, this.get(row, col));
        }
        return d;
    }
    
    public void set(final int row, final int col, final float val) {
        this.set(row, col, (double)val);
    }
    
    public void set(final int row, final int col, final double val) {
        this.mat[row][col] = val;
    }
    
    public final void setIdentity() {
        for (int size = this.size(), row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                if (row == col) {
                    this.mat[row][col] = 1.0;
                }
                else {
                    this.mat[row][col] = 0.0;
                }
            }
        }
    }
    
    public void setZero() {
        for (int size = this.size(), row = 0; row < size; ++row) {
            Arrays.fill(this.mat[row], 0.0);
        }
    }
    
    public MatrixNd resize(int size) {
        final MatrixNd d = new MatrixNd(size);
        for (int rowCol = this.size(); rowCol < size; ++rowCol) {
            d.set(rowCol, rowCol, 0.0f);
        }
        size = Math.min(size, this.size());
        for (int row = 0; row < size; ++row) {
            System.arraycopy(this.mat[row], 0, d.mat[row], 0, size);
        }
        return d;
    }
    
    public MatrixNd add(final MatrixNd m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] + m.mat[row][col];
            }
        }
        return d;
    }
    
    public MatrixNd sub(final MatrixNd m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] - m.mat[row][col];
            }
        }
        return d;
    }
    
    public MatrixNd mul(final float a) {
        return this.mul((double)a);
    }
    
    @Override
    public MatrixNd mul(final double a) {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] * a;
            }
        }
        return d;
    }
    
    public MatrixNd mul(final MatrixNd m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                double dot = 0.0;
                for (int i = 0; i < size; ++i) {
                    dot += this.mat[row][i] * m.mat[i][col];
                }
                d.mat[row][col] = dot;
            }
        }
        return d;
    }
    
    public MatrixNd div(final float a) {
        return this.div((double)a);
    }
    
    @Override
    public MatrixNd div(final double a) {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] / a;
            }
        }
        return d;
    }
    
    public MatrixNd div(final MatrixNd m) {
        return this.mul(m.invert());
    }
    
    public MatrixNd pow(final float pow) {
        return this.pow((double)pow);
    }
    
    @Override
    public MatrixNd pow(final double pow) {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = Math.pow(this.mat[row][col], pow);
            }
        }
        return d;
    }
    
    public MatrixNd translate(final VectorNd v) {
        return this.translate(v.toArray());
    }
    
    public MatrixNd translate(final double... v) {
        return createTranslation(v).mul(this);
    }
    
    public MatrixNd scale(final VectorNd v) {
        return this.scale(v.toArray());
    }
    
    public MatrixNd scale(final double... v) {
        return createScaling(v).mul(this);
    }
    
    public MatrixNd rotate(final Complexd rot) {
        return createRotation(this.size(), rot).mul(this);
    }
    
    public MatrixNd rotate(final Quaterniond rot) {
        return createRotation(this.size(), rot).mul(this);
    }
    
    public VectorNd transform(final VectorNd v) {
        return this.transform(v.toArray());
    }
    
    public VectorNd transform(final double... vec) {
        final int size = this.size();
        if (size != vec.length) {
            throw new IllegalArgumentException("Matrix and vector sizes must be the same");
        }
        final VectorNd d = new VectorNd(size);
        for (int row = 0; row < size; ++row) {
            double dot = 0.0;
            for (int col = 0; col < size; ++col) {
                dot += this.mat[row][col] * vec[col];
            }
            d.set(row, dot);
        }
        return d;
    }
    
    @Override
    public MatrixNd floor() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = GenericMath.floor(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNd ceil() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = Math.ceil(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNd round() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = (double)Math.round(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNd abs() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = Math.abs(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNd negate() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = -this.mat[row][col];
            }
        }
        return d;
    }
    
    @Override
    public MatrixNd transpose() {
        final int size = this.size();
        final MatrixNd d = new MatrixNd(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[col][row];
            }
        }
        return d;
    }
    
    @Override
    public double trace() {
        final int size = this.size();
        double trace = 0.0;
        for (int rowCol = 0; rowCol < size; ++rowCol) {
            trace += this.mat[rowCol][rowCol];
        }
        return trace;
    }
    
    @Override
    public double determinant() {
        final int size = this.size();
        final double[][] m = deepClone(this.mat);
        for (int i = 0; i < size - 1; ++i) {
            for (int col = i + 1; col < size; ++col) {
                final double det = (m[i][i] < GenericMath.DBL_EPSILON) ? 0.0 : (m[i][col] / m[i][i]);
                for (int row = i; row < size; ++row) {
                    final double[] array = m[row];
                    final int n = col;
                    array[n] -= det * m[row][i];
                }
            }
        }
        double det = 1.0;
        for (int i = 0; i < size; ++i) {
            det *= m[i][i];
        }
        return det;
    }
    
    @Override
    public MatrixNd invert() {
        if (Math.abs(this.determinant()) < GenericMath.DBL_EPSILON) {
            throw new ArithmeticException("Cannot inverse a matrix with a zero determinant");
        }
        final int size = this.size();
        final AugmentedMatrixN augMat = new AugmentedMatrixN(this);
        final int augmentedSize = augMat.getAugmentedSize();
        for (int i = 0; i < size; ++i) {
            for (int row = 0; row < size; ++row) {
                if (i != row) {
                    final double ratio = augMat.get(row, i) / augMat.get(i, i);
                    for (int col = 0; col < augmentedSize; ++col) {
                        augMat.set(row, col, augMat.get(row, col) - ratio * augMat.get(i, col));
                    }
                }
            }
        }
        for (int row2 = 0; row2 < size; ++row2) {
            final double div = augMat.get(row2, row2);
            for (int col2 = 0; col2 < augmentedSize; ++col2) {
                augMat.set(row2, col2, augMat.get(row2, col2) / div);
            }
        }
        return augMat.getAugmentation();
    }
    
    public Matrix2d toMatrix2() {
        return new Matrix2d(this);
    }
    
    public Matrix3d toMatrix3() {
        return new Matrix3d(this);
    }
    
    public Matrix4d toMatrix4() {
        return new Matrix4d(this);
    }
    
    public double[] toArray() {
        return this.toArray(false);
    }
    
    @Override
    public MatrixNf toFloat() {
        final int size = this.size();
        final float[] m = new float[size * size];
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                m[col + row * size] = (float)this.get(row, col);
            }
        }
        return new MatrixNf(m);
    }
    
    @Override
    public MatrixNd toDouble() {
        final int size = this.size();
        final double[] m = new double[size * size];
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                m[col + row * size] = this.get(row, col);
            }
        }
        return new MatrixNd(m);
    }
    
    @Override
    public double[] toArray(final boolean columnMajor) {
        final int size = this.size();
        final double[] array = new double[size * size];
        if (columnMajor) {
            for (int col = 0; col < size; ++col) {
                for (int row = 0; row < size; ++row) {
                    array[row + col * size] = this.mat[row][col];
                }
            }
        }
        else {
            for (int row2 = 0; row2 < size; ++row2) {
                System.arraycopy(this.mat[row2], 0, array, row2 * size, size);
            }
        }
        return array;
    }
    
    @Override
    public String toString() {
        final int size = this.size();
        final StringBuilder builder = new StringBuilder();
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                builder.append(this.mat[row][col]);
                if (col < size - 1) {
                    builder.append(' ');
                }
            }
            if (row < size - 1) {
                builder.append('\n');
            }
        }
        return builder.toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == this || (obj instanceof MatrixNd && Arrays.deepEquals(this.mat, ((MatrixNd)obj).mat));
    }
    
    @Override
    public int hashCode() {
        return 395 + Arrays.deepHashCode(this.mat);
    }
    
    public MatrixNd clone() {
        return new MatrixNd(this);
    }
    
    public static MatrixNd createScaling(final VectorNd v) {
        return createScaling(v.toArray());
    }
    
    public static MatrixNd createScaling(final double... vec) {
        final int size = vec.length;
        final MatrixNd m = new MatrixNd(size);
        for (int rowCol = 0; rowCol < size; ++rowCol) {
            m.set(rowCol, rowCol, vec[rowCol]);
        }
        return m;
    }
    
    public static MatrixNd createTranslation(final VectorNd v) {
        return createTranslation(v.toArray());
    }
    
    public static MatrixNd createTranslation(final double... vec) {
        final int size = vec.length;
        final MatrixNd m = new MatrixNd(size + 1);
        for (int row = 0; row < size; ++row) {
            m.set(row, size, vec[row]);
        }
        return m;
    }
    
    public static MatrixNd createRotation(final int size, Complexd rot) {
        if (size < 2) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        final MatrixNd m = new MatrixNd(size);
        rot = rot.normalize();
        m.set(0, 0, rot.getX());
        m.set(0, 1, -rot.getY());
        m.set(1, 0, rot.getY());
        m.set(1, 1, rot.getX());
        return m;
    }
    
    public static MatrixNd createRotation(final int size, Quaterniond rot) {
        if (size < 3) {
            throw new IllegalArgumentException("Minimum matrix size is 3");
        }
        final MatrixNd m = new MatrixNd(size);
        rot = rot.normalize();
        m.set(0, 0, 1.0 - 2.0 * rot.getY() * rot.getY() - 2.0 * rot.getZ() * rot.getZ());
        m.set(0, 1, 2.0 * rot.getX() * rot.getY() - 2.0 * rot.getW() * rot.getZ());
        m.set(0, 2, 2.0 * rot.getX() * rot.getZ() + 2.0 * rot.getW() * rot.getY());
        m.set(1, 0, 2.0 * rot.getX() * rot.getY() + 2.0 * rot.getW() * rot.getZ());
        m.set(1, 1, 1.0 - 2.0 * rot.getX() * rot.getX() - 2.0 * rot.getZ() * rot.getZ());
        m.set(1, 2, 2.0 * rot.getY() * rot.getZ() - 2.0 * rot.getW() * rot.getX());
        m.set(2, 0, 2.0 * rot.getX() * rot.getZ() - 2.0 * rot.getW() * rot.getY());
        m.set(2, 1, 2.0 * rot.getY() * rot.getZ() + 2.0 * rot.getX() * rot.getW());
        m.set(2, 2, 1.0 - 2.0 * rot.getX() * rot.getX() - 2.0 * rot.getY() * rot.getY());
        return m;
    }
    
    public static MatrixNd createLookAt(final int size, final Vector3d eye, final Vector3d at, Vector3d up) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final Vector3d f = at.sub(eye).normalize();
        up = up.normalize();
        final Vector3d s = f.cross(up).normalize();
        final Vector3d u = s.cross(f).normalize();
        final MatrixNd mat = new MatrixNd(size);
        mat.set(0, 0, s.getX());
        mat.set(0, 1, s.getY());
        mat.set(0, 2, s.getZ());
        mat.set(1, 0, u.getX());
        mat.set(1, 1, u.getY());
        mat.set(1, 2, u.getZ());
        mat.set(2, 0, -f.getX());
        mat.set(2, 1, -f.getY());
        mat.set(2, 2, -f.getZ());
        return mat.translate(eye.mul(-1.0f).toVectorN());
    }
    
    public static MatrixNd createPerspective(final int size, final float fov, final float aspect, final float near, final float far) {
        return createPerspective(size, fov, aspect, near, (double)far);
    }
    
    public static MatrixNd createPerspective(final int size, final double fov, final double aspect, final double near, final double far) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final MatrixNd perspective = new MatrixNd(size);
        final double scale = 1.0f / TrigMath.tan(fov * 0.008726646259971648);
        perspective.set(0, 0, scale / aspect);
        perspective.set(1, 1, scale);
        perspective.set(2, 2, (far + near) / (near - far));
        perspective.set(2, 3, 2.0 * far * near / (near - far));
        perspective.set(3, 2, -1.0f);
        perspective.set(3, 3, 0.0f);
        return perspective;
    }
    
    public static MatrixNd createOrthographic(final int size, final float right, final float left, final float top, final float bottom, final float near, final float far) {
        return createOrthographic(size, right, left, top, bottom, near, (double)far);
    }
    
    public static MatrixNd createOrthographic(final int size, final double right, final double left, final double top, final double bottom, final double near, final double far) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final MatrixNd orthographic = new MatrixNd(size);
        orthographic.set(0, 0, 2.0 / (right - left));
        orthographic.set(1, 1, 2.0 / (top - bottom));
        orthographic.set(2, 2, -2.0 / (far - near));
        orthographic.set(0, 3, -(right + left) / (right - left));
        orthographic.set(1, 3, -(top + bottom) / (top - bottom));
        orthographic.set(2, 3, -(far + near) / (far - near));
        return orthographic;
    }
    
    private static double[][] deepClone(final double[][] array) {
        final int size = array.length;
        final double[][] clone = array.clone();
        for (int i = 0; i < size; ++i) {
            clone[i] = array[i].clone();
        }
        return clone;
    }
    
    static {
        IDENTITY_2 = new ImmutableIdentityMatrixN(2);
        IDENTITY_3 = new ImmutableIdentityMatrixN(3);
        IDENTITY_4 = new ImmutableIdentityMatrixN(4);
    }
    
    private static class ImmutableIdentityMatrixN extends MatrixNd
    {
        public ImmutableIdentityMatrixN(final int size) {
            super(size);
        }
        
        @Override
        public void set(final int row, final int col, final double val) {
            throw new UnsupportedOperationException("You may not alter this matrix");
        }
        
        @Override
        public void setZero() {
            throw new UnsupportedOperationException("You may not alter this matrix");
        }
    }
    
    private static class AugmentedMatrixN
    {
        private final MatrixNd mat;
        private final MatrixNd aug;
        private final int size;
        
        private AugmentedMatrixN(final MatrixNd mat) {
            this.mat = mat.clone();
            this.size = mat.size();
            this.aug = new MatrixNd(this.size);
        }
        
        private MatrixNd getAugmentation() {
            return this.aug;
        }
        
        private int getAugmentedSize() {
            return this.size * 2;
        }
        
        private double get(final int row, final int col) {
            if (col < this.size) {
                return this.mat.get(row, col);
            }
            return this.aug.get(row, col - this.size);
        }
        
        private void set(final int row, final int col, final double val) {
            if (col < this.size) {
                this.mat.set(row, col, val);
            }
            else {
                this.aug.set(row, col - this.size, val);
            }
        }
    }
}
