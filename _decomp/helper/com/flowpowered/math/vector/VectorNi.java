// 
// Decompiled by Procyon v0.6.0
// 

package com.flowpowered.math.vector;

import com.flowpowered.math.GenericMath;
import java.util.Arrays;
import java.io.Serializable;

public class VectorNi implements Vectori, Comparable<VectorNi>, Serializable, Cloneable
{
    public static VectorNi ZERO_2;
    public static VectorNi ZERO_3;
    public static VectorNi ZERO_4;
    private static final long serialVersionUID = 1L;
    private final int[] vec;
    
    public VectorNi(final int size) {
        if (size < 2) {
            throw new IllegalArgumentException("Minimum vector size is 2");
        }
        this.vec = new int[size];
    }
    
    public VectorNi(final Vector2i v) {
        this(new int[] { v.getX(), v.getY() });
    }
    
    public VectorNi(final Vector3i v) {
        this(new int[] { v.getX(), v.getY(), v.getZ() });
    }
    
    public VectorNi(final Vector4i v) {
        this(new int[] { v.getX(), v.getY(), v.getZ(), v.getW() });
    }
    
    public VectorNi(final VectorNi v) {
        this(v.vec);
    }
    
    public VectorNi(final int... v) {
        this.vec = v.clone();
    }
    
    public int size() {
        return this.vec.length;
    }
    
    public int get(final int comp) {
        return this.vec[comp];
    }
    
    public void set(final int comp, final int val) {
        this.vec[comp] = val;
    }
    
    public void setZero() {
        Arrays.fill(this.vec, 0);
    }
    
    public VectorNi resize(final int size) {
        final VectorNi d = new VectorNi(size);
        System.arraycopy(this.vec, 0, d.vec, 0, Math.min(size, this.size()));
        return d;
    }
    
    public VectorNi add(final VectorNi v) {
        return this.add(v.vec);
    }
    
    public VectorNi add(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] + v[comp];
        }
        return d;
    }
    
    public VectorNi sub(final VectorNi v) {
        return this.sub(v.vec);
    }
    
    public VectorNi sub(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] - v[comp];
        }
        return d;
    }
    
    public VectorNi mul(final double a) {
        return this.mul(GenericMath.floor(a));
    }
    
    @Override
    public VectorNi mul(final int a) {
        final int size = this.size();
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] * a;
        }
        return d;
    }
    
    public VectorNi mul(final VectorNi v) {
        return this.mul(v.vec);
    }
    
    public VectorNi mul(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] * v[comp];
        }
        return d;
    }
    
    public VectorNi div(final double a) {
        return this.div(GenericMath.floor(a));
    }
    
    @Override
    public VectorNi div(final int a) {
        final int size = this.size();
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] / a;
        }
        return d;
    }
    
    public VectorNi div(final VectorNi v) {
        return this.div(v.vec);
    }
    
    public VectorNi div(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = this.vec[comp] / v[comp];
        }
        return d;
    }
    
    public int dot(final VectorNi v) {
        return this.dot(v.vec);
    }
    
    public int dot(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        int d = 0;
        for (int comp = 0; comp < size; ++comp) {
            d += this.vec[comp] * v[comp];
        }
        return d;
    }
    
    public VectorNi project(final VectorNi v) {
        return this.project(v.vec);
    }
    
    public VectorNi project(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        int lengthSquared = 0;
        for (int comp = 0; comp < size; ++comp) {
            lengthSquared += v[comp] * v[comp];
        }
        if (lengthSquared == 0) {
            throw new ArithmeticException("Cannot project onto the zero vector");
        }
        final float a = this.dot(v) / (float)lengthSquared;
        final VectorNi d = new VectorNi(size);
        for (int comp2 = 0; comp2 < size; ++comp2) {
            d.vec[comp2] = GenericMath.floor(a * v[comp2]);
        }
        return d;
    }
    
    public VectorNi pow(final double pow) {
        return this.pow(GenericMath.floor(pow));
    }
    
    @Override
    public VectorNi pow(final int power) {
        final int size = this.size();
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = GenericMath.floor(Math.pow(this.vec[comp], power));
        }
        return d;
    }
    
    @Override
    public VectorNi abs() {
        final int size = this.size();
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = Math.abs(this.vec[comp]);
        }
        return d;
    }
    
    @Override
    public VectorNi negate() {
        final int size = this.size();
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = -this.vec[comp];
        }
        return d;
    }
    
    public VectorNi min(final VectorNi v) {
        return this.min(v.vec);
    }
    
    public VectorNi min(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = Math.min(this.vec[comp], v[comp]);
        }
        return d;
    }
    
    public VectorNi max(final VectorNi v) {
        return this.max(v.vec);
    }
    
    public VectorNi max(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        final VectorNi d = new VectorNi(size);
        for (int comp = 0; comp < size; ++comp) {
            d.vec[comp] = Math.max(this.vec[comp], v[comp]);
        }
        return d;
    }
    
    public int distanceSquared(final VectorNi v) {
        return this.distanceSquared(v.vec);
    }
    
    public int distanceSquared(final int... v) {
        final int size = this.size();
        if (size != v.length) {
            throw new IllegalArgumentException("Vector sizes must be the same");
        }
        int d = 0;
        for (int comp = 0; comp < size; ++comp) {
            final int delta = this.vec[comp] - v[comp];
            d += delta * delta;
        }
        return d;
    }
    
    public float distance(final VectorNi v) {
        return this.distance(v.vec);
    }
    
    public float distance(final int... v) {
        return (float)Math.sqrt(this.distanceSquared(v));
    }
    
    @Override
    public int lengthSquared() {
        final int size = this.size();
        int l = 0;
        for (int comp = 0; comp < size; ++comp) {
            l += this.vec[comp] * this.vec[comp];
        }
        return l;
    }
    
    @Override
    public float length() {
        return (float)Math.sqrt(this.lengthSquared());
    }
    
    @Override
    public int getMinAxis() {
        int axis = 0;
        int value = this.vec[axis];
        for (int size = this.size(), comp = 1; comp < size; ++comp) {
            if (this.vec[comp] < value) {
                value = this.vec[comp];
                axis = comp;
            }
        }
        return axis;
    }
    
    @Override
    public int getMaxAxis() {
        int axis = 0;
        int value = this.vec[axis];
        for (int size = this.size(), comp = 1; comp < size; ++comp) {
            if (this.vec[comp] > value) {
                value = this.vec[comp];
                axis = comp;
            }
        }
        return axis;
    }
    
    public Vector2i toVector2() {
        return new Vector2i(this);
    }
    
    public Vector3i toVector3() {
        return new Vector3i(this);
    }
    
    public Vector4i toVector4() {
        return new Vector4i(this);
    }
    
    @Override
    public int[] toArray() {
        return this.vec.clone();
    }
    
    @Override
    public VectorNi toInt() {
        final int size = this.size();
        final int[] intVec = new int[size];
        for (int comp = 0; comp < size; ++comp) {
            intVec[comp] = this.vec[comp];
        }
        return new VectorNi(intVec);
    }
    
    @Override
    public VectorNl toLong() {
        final int size = this.size();
        final long[] longVec = new long[size];
        for (int comp = 0; comp < size; ++comp) {
            longVec[comp] = this.vec[comp];
        }
        return new VectorNl(longVec);
    }
    
    @Override
    public VectorNf toFloat() {
        final int size = this.size();
        final float[] floatVec = new float[size];
        for (int comp = 0; comp < size; ++comp) {
            floatVec[comp] = (float)this.vec[comp];
        }
        return new VectorNf(floatVec);
    }
    
    @Override
    public VectorNd toDouble() {
        final int size = this.size();
        final double[] doubleVec = new double[size];
        for (int comp = 0; comp < size; ++comp) {
            doubleVec[comp] = this.vec[comp];
        }
        return new VectorNd(doubleVec);
    }
    
    @Override
    public int compareTo(final VectorNi v) {
        return this.lengthSquared() - v.lengthSquared();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == this || (obj instanceof VectorNi && Arrays.equals(this.vec, ((VectorNi)obj).vec));
    }
    
    @Override
    public int hashCode() {
        return 335 + Arrays.hashCode(this.vec);
    }
    
    public VectorNi clone() {
        return new VectorNi(this);
    }
    
    @Override
    public String toString() {
        return Arrays.toString(this.vec).replace('[', '(').replace(']', ')');
    }
    
    static {
        VectorNi.ZERO_2 = new ImmutableZeroVectorN(new int[] { 0, 0 });
        VectorNi.ZERO_3 = new ImmutableZeroVectorN(new int[] { 0, 0, 0 });
        VectorNi.ZERO_4 = new ImmutableZeroVectorN(new int[] { 0, 0, 0, 0 });
    }
    
    private static class ImmutableZeroVectorN extends VectorNi
    {
        public ImmutableZeroVectorN(final int... v) {
            super(v);
        }
        
        @Override
        public void set(final int comp, final int val) {
            throw new UnsupportedOperationException("You may not alter this vector");
        }
    }
}
