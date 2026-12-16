// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.matrix;

import com.flowpowered.math.vector.Vectorf;
import com.flowpowered.math.TrigMath;
import com.flowpowered.math.vector.Vector3f;
import com.flowpowered.math.GenericMath;
import com.flowpowered.math.imaginary.Quaternionf;
import com.flowpowered.math.imaginary.Complexf;
import java.util.Arrays;
import com.flowpowered.math.vector.VectorNf;
import java.io.Serializable;

public class MatrixNf implements Matrixf, Serializable, Cloneable
{
    private static final long serialVersionUID = 1L;
    public static final MatrixNf IDENTITY_2;
    public static final MatrixNf IDENTITY_3;
    public static final MatrixNf IDENTITY_4;
    private final float[][] mat;
    
    public MatrixNf(final int size) {
        if (size < 2) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        this.mat = new float[size][size];
        this.setIdentity();
    }
    
    public MatrixNf(final Matrix2f m) {
        this.mat = new float[][] { { m.get(0, 0), m.get(0, 1) }, { m.get(1, 0), m.get(1, 1) } };
    }
    
    public MatrixNf(final Matrix3f m) {
        this.mat = new float[][] { { m.get(0, 0), m.get(0, 1), m.get(0, 2) }, { m.get(1, 0), m.get(1, 1), m.get(1, 2) }, { m.get(2, 0), m.get(2, 1), m.get(2, 2) } };
    }
    
    public MatrixNf(final Matrix4f m) {
        this.mat = new float[][] { { m.get(0, 0), m.get(0, 1), m.get(0, 2), m.get(0, 3) }, { m.get(1, 0), m.get(1, 1), m.get(1, 2), m.get(1, 3) }, { m.get(2, 0), m.get(2, 1), m.get(2, 2), m.get(2, 3) }, { m.get(3, 0), m.get(3, 1), m.get(3, 2), m.get(3, 3) } };
    }
    
    public MatrixNf(final float... m) {
        if (m.length < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        final int size = (int)Math.ceil(Math.sqrt(m.length));
        this.mat = new float[size][size];
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                final int index = col + row * size;
                if (index < m.length) {
                    this.mat[row][col] = m[index];
                }
                else {
                    this.mat[row][col] = 0.0f;
                }
            }
        }
    }
    
    public MatrixNf(final MatrixNf m) {
        this.mat = deepClone(m.mat);
    }
    
    public int size() {
        return this.mat.length;
    }
    
    @Override
    public float get(final int row, final int col) {
        return this.mat[row][col];
    }
    
    @Override
    public VectorNf getRow(final int row) {
        final int size = this.size();
        final VectorNf d = new VectorNf(size);
        for (int col = 0; col < size; ++col) {
            d.set(col, this.get(row, col));
        }
        return d;
    }
    
    @Override
    public VectorNf getColumn(final int col) {
        final int size = this.size();
        final VectorNf d = new VectorNf(size);
        for (int row = 0; row < size; ++row) {
            d.set(row, this.get(row, col));
        }
        return d;
    }
    
    public void set(final int row, final int col, final double val) {
        this.set(row, col, (float)val);
    }
    
    public void set(final int row, final int col, final float val) {
        this.mat[row][col] = val;
    }
    
    public final void setIdentity() {
        for (int size = this.size(), row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                if (row == col) {
                    this.mat[row][col] = 1.0f;
                }
                else {
                    this.mat[row][col] = 0.0f;
                }
            }
        }
    }
    
    public void setZero() {
        for (int size = this.size(), row = 0; row < size; ++row) {
            Arrays.fill(this.mat[row], 0.0f);
        }
    }
    
    public MatrixNf resize(int size) {
        final MatrixNf d = new MatrixNf(size);
        for (int rowCol = this.size(); rowCol < size; ++rowCol) {
            d.set(rowCol, rowCol, 0.0f);
        }
        size = Math.min(size, this.size());
        for (int row = 0; row < size; ++row) {
            System.arraycopy(this.mat[row], 0, d.mat[row], 0, size);
        }
        return d;
    }
    
    public MatrixNf add(final MatrixNf m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] + m.mat[row][col];
            }
        }
        return d;
    }
    
    public MatrixNf sub(final MatrixNf m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] - m.mat[row][col];
            }
        }
        return d;
    }
    
    public MatrixNf mul(final double a) {
        return this.mul((float)a);
    }
    
    @Override
    public MatrixNf mul(final float a) {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] * a;
            }
        }
        return d;
    }
    
    public MatrixNf mul(final MatrixNf m) {
        final int size = this.size();
        if (size != m.size()) {
            throw new IllegalArgumentException("Matrix sizes must be the same");
        }
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                float dot = 0.0f;
                for (int i = 0; i < size; ++i) {
                    dot += this.mat[row][i] * m.mat[i][col];
                }
                d.mat[row][col] = dot;
            }
        }
        return d;
    }
    
    public MatrixNf div(final double a) {
        return this.div((float)a);
    }
    
    @Override
    public MatrixNf div(final float a) {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[row][col] / a;
            }
        }
        return d;
    }
    
    public MatrixNf div(final MatrixNf m) {
        return this.mul(m.invert());
    }
    
    public MatrixNf pow(final double pow) {
        return this.pow((float)pow);
    }
    
    @Override
    public MatrixNf pow(final float pow) {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = (float)Math.pow(this.mat[row][col], pow);
            }
        }
        return d;
    }
    
    public MatrixNf translate(final VectorNf v) {
        return this.translate(v.toArray());
    }
    
    public MatrixNf translate(final float... v) {
        return createTranslation(v).mul(this);
    }
    
    public MatrixNf scale(final VectorNf v) {
        return this.scale(v.toArray());
    }
    
    public MatrixNf scale(final float... v) {
        return createScaling(v).mul(this);
    }
    
    public MatrixNf rotate(final Complexf rot) {
        return createRotation(this.size(), rot).mul(this);
    }
    
    public MatrixNf rotate(final Quaternionf rot) {
        return createRotation(this.size(), rot).mul(this);
    }
    
    public VectorNf transform(final VectorNf v) {
        return this.transform(v.toArray());
    }
    
    public VectorNf transform(final float... vec) {
        final int size = this.size();
        if (size != vec.length) {
            throw new IllegalArgumentException("Matrix and vector sizes must be the same");
        }
        final VectorNf d = new VectorNf(size);
        for (int row = 0; row < size; ++row) {
            float dot = 0.0f;
            for (int col = 0; col < size; ++col) {
                dot += this.mat[row][col] * vec[col];
            }
            d.set(row, dot);
        }
        return d;
    }
    
    @Override
    public MatrixNf floor() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = (float)GenericMath.floor(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNf ceil() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = (float)Math.ceil(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNf round() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = (float)Math.round(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNf abs() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = Math.abs(this.mat[row][col]);
            }
        }
        return d;
    }
    
    @Override
    public MatrixNf negate() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = -this.mat[row][col];
            }
        }
        return d;
    }
    
    @Override
    public MatrixNf transpose() {
        final int size = this.size();
        final MatrixNf d = new MatrixNf(size);
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                d.mat[row][col] = this.mat[col][row];
            }
        }
        return d;
    }
    
    @Override
    public float trace() {
        final int size = this.size();
        float trace = 0.0f;
        for (int rowCol = 0; rowCol < size; ++rowCol) {
            trace += this.mat[rowCol][rowCol];
        }
        return trace;
    }
    
    @Override
    public float determinant() {
        final int size = this.size();
        final float[][] m = deepClone(this.mat);
        for (int i = 0; i < size - 1; ++i) {
            for (int col = i + 1; col < size; ++col) {
                final float det = (m[i][i] < GenericMath.FLT_EPSILON) ? 0.0f : (m[i][col] / m[i][i]);
                for (int row = i; row < size; ++row) {
                    final float[] array = m[row];
                    final int n = col;
                    array[n] -= det * m[row][i];
                }
            }
        }
        float det = 1.0f;
        for (int i = 0; i < size; ++i) {
            det *= m[i][i];
        }
        return det;
    }
    
    @Override
    public MatrixNf invert() {
        if (Math.abs(this.determinant()) < GenericMath.FLT_EPSILON) {
            throw new ArithmeticException("Cannot inverse a matrix with a zero determinant");
        }
        final int size = this.size();
        final AugmentedMatrixN augMat = new AugmentedMatrixN(this);
        final int augmentedSize = augMat.getAugmentedSize();
        for (int i = 0; i < size; ++i) {
            for (int row = 0; row < size; ++row) {
                if (i != row) {
                    final float ratio = augMat.get(row, i) / augMat.get(i, i);
                    for (int col = 0; col < augmentedSize; ++col) {
                        augMat.set(row, col, augMat.get(row, col) - ratio * augMat.get(i, col));
                    }
                }
            }
        }
        for (int row2 = 0; row2 < size; ++row2) {
            final float div = augMat.get(row2, row2);
            for (int col2 = 0; col2 < augmentedSize; ++col2) {
                augMat.set(row2, col2, augMat.get(row2, col2) / div);
            }
        }
        return augMat.getAugmentation();
    }
    
    public Matrix2f toMatrix2() {
        return new Matrix2f(this);
    }
    
    public Matrix3f toMatrix3() {
        return new Matrix3f(this);
    }
    
    public Matrix4f toMatrix4() {
        return new Matrix4f(this);
    }
    
    public float[] toArray() {
        return this.toArray(false);
    }
    
    @Override
    public MatrixNf toFloat() {
        final int size = this.size();
        final float[] m = new float[size * size];
        for (int row = 0; row < size; ++row) {
            for (int col = 0; col < size; ++col) {
                m[col + row * size] = this.get(row, col);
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
    public float[] toArray(final boolean columnMajor) {
        final int size = this.size();
        final float[] array = new float[size * size];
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
        return obj == this || (obj instanceof MatrixNf && Arrays.deepEquals(this.mat, ((MatrixNf)obj).mat));
    }
    
    @Override
    public int hashCode() {
        return 395 + Arrays.deepHashCode(this.mat);
    }
    
    public MatrixNf clone() {
        return new MatrixNf(this);
    }
    
    public static MatrixNf createScaling(final VectorNf v) {
        return createScaling(v.toArray());
    }
    
    public static MatrixNf createScaling(final float... vec) {
        final int size = vec.length;
        final MatrixNf m = new MatrixNf(size);
        for (int rowCol = 0; rowCol < size; ++rowCol) {
            m.set(rowCol, rowCol, vec[rowCol]);
        }
        return m;
    }
    
    public static MatrixNf createTranslation(final VectorNf v) {
        return createTranslation(v.toArray());
    }
    
    public static MatrixNf createTranslation(final float... vec) {
        final int size = vec.length;
        final MatrixNf m = new MatrixNf(size + 1);
        for (int row = 0; row < size; ++row) {
            m.set(row, size, vec[row]);
        }
        return m;
    }
    
    public static MatrixNf createRotation(final int size, Complexf rot) {
        if (size < 2) {
            throw new IllegalArgumentException("Minimum matrix size is 2");
        }
        final MatrixNf m = new MatrixNf(size);
        rot = rot.normalize();
        m.set(0, 0, rot.getX());
        m.set(0, 1, -rot.getY());
        m.set(1, 0, rot.getY());
        m.set(1, 1, rot.getX());
        return m;
    }
    
    public static MatrixNf createRotation(final int size, Quaternionf rot) {
        if (size < 3) {
            throw new IllegalArgumentException("Minimum matrix size is 3");
        }
        final MatrixNf m = new MatrixNf(size);
        rot = rot.normalize();
        m.set(0, 0, 1.0f - 2.0f * rot.getY() * rot.getY() - 2.0f * rot.getZ() * rot.getZ());
        m.set(0, 1, 2.0f * rot.getX() * rot.getY() - 2.0f * rot.getW() * rot.getZ());
        m.set(0, 2, 2.0f * rot.getX() * rot.getZ() + 2.0f * rot.getW() * rot.getY());
        m.set(1, 0, 2.0f * rot.getX() * rot.getY() + 2.0f * rot.getW() * rot.getZ());
        m.set(1, 1, 1.0f - 2.0f * rot.getX() * rot.getX() - 2.0f * rot.getZ() * rot.getZ());
        m.set(1, 2, 2.0f * rot.getY() * rot.getZ() - 2.0f * rot.getW() * rot.getX());
        m.set(2, 0, 2.0f * rot.getX() * rot.getZ() - 2.0f * rot.getW() * rot.getY());
        m.set(2, 1, 2.0f * rot.getY() * rot.getZ() + 2.0f * rot.getX() * rot.getW());
        m.set(2, 2, 1.0f - 2.0f * rot.getX() * rot.getX() - 2.0f * rot.getY() * rot.getY());
        return m;
    }
    
    public static MatrixNf createLookAt(final int size, final Vector3f eye, final Vector3f at, Vector3f up) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final Vector3f f = at.sub(eye).normalize();
        up = up.normalize();
        final Vector3f s = f.cross(up).normalize();
        final Vector3f u = s.cross(f).normalize();
        final MatrixNf mat = new MatrixNf(size);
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
    
    public static MatrixNf createPerspective(final int size, final double fov, final double aspect, final double near, final double far) {
        return createPerspective(size, (float)fov, (float)aspect, (float)near, (float)far);
    }
    
    public static MatrixNf createPerspective(final int size, final float fov, final float aspect, final float near, final float far) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final MatrixNf perspective = new MatrixNf(size);
        final float scale = 1.0f / TrigMath.tan(fov * 0.008726646f);
        perspective.set(0, 0, scale / aspect);
        perspective.set(1, 1, scale);
        perspective.set(2, 2, (far + near) / (near - far));
        perspective.set(2, 3, 2.0f * far * near / (near - far));
        perspective.set(3, 2, -1.0f);
        perspective.set(3, 3, 0.0f);
        return perspective;
    }
    
    public static MatrixNf createOrthographic(final int size, final double right, final double left, final double top, final double bottom, final double near, final double far) {
        return createOrthographic(size, (float)right, (float)left, (float)top, (float)bottom, (float)near, (float)far);
    }
    
    public static MatrixNf createOrthographic(final int size, final float right, final float left, final float top, final float bottom, final float near, final float far) {
        if (size < 4) {
            throw new IllegalArgumentException("Minimum matrix size is 4");
        }
        final MatrixNf orthographic = new MatrixNf(size);
        orthographic.set(0, 0, 2.0f / (right - left));
        orthographic.set(1, 1, 2.0f / (top - bottom));
        orthographic.set(2, 2, -2.0f / (far - near));
        orthographic.set(0, 3, -(right + left) / (right - left));
        orthographic.set(1, 3, -(top + bottom) / (top - bottom));
        orthographic.set(2, 3, -(far + near) / (far - near));
        return orthographic;
    }
    
    private static float[][] deepClone(final float[][] array) {
        final int size = array.length;
        final float[][] clone = array.clone();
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
    
    private static class ImmutableIdentityMatrixN extends MatrixNf
    {
        public ImmutableIdentityMatrixN(final int size) {
            super(size);
        }
        
        @Override
        public void set(final int row, final int col, final float val) {
            throw new UnsupportedOperationException("You may not alter this matrix");
        }
        
        @Override
        public void setZero() {
            throw new UnsupportedOperationException("You may not alter this matrix");
        }
    }
    
    private static class AugmentedMatrixN
    {
        private final MatrixNf mat;
        private final MatrixNf aug;
        private final int size;
        
        private AugmentedMatrixN(final MatrixNf mat) {
            this.mat = mat.clone();
            this.size = mat.size();
            this.aug = new MatrixNf(this.size);
        }
        
        private MatrixNf getAugmentation() {
            return this.aug;
        }
        
        private int getAugmentedSize() {
            return this.size * 2;
        }
        
        private float get(final int row, final int col) {
            if (col < this.size) {
                return this.mat.get(row, col);
            }
            return this.aug.get(row, col - this.size);
        }
        
        private void set(final int row, final int col, final float val) {
            if (col < this.size) {
                this.mat.set(row, col, val);
            }
            else {
                this.aug.set(row, col - this.size, val);
            }
        }
    }
}
