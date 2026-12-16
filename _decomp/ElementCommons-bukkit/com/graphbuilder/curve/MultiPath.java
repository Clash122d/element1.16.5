// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.geom.Geom;

public class MultiPath
{
    public static final Object MOVE_TO;
    public static final Object LINE_TO;
    private double[][] point;
    private Object[] type;
    private int size;
    private double flatness;
    private final int dimension;
    
    public MultiPath(final int dimension) {
        this.point = new double[2][0];
        this.type = new Object[this.point.length];
        this.size = 0;
        this.flatness = 1.0;
        if (dimension <= 0) {
            throw new IllegalArgumentException("dimension > 0 required");
        }
        this.dimension = dimension;
    }
    
    public int getDimension() {
        return this.dimension;
    }
    
    public double getFlatness() {
        return this.flatness;
    }
    
    public void setFlatness(final double f) {
        if (f <= 0.0) {
            throw new IllegalArgumentException("flatness > 0 required");
        }
        this.flatness = f;
    }
    
    public double[] get(final int index) {
        return this.point[index];
    }
    
    public void set(final int index, final double[] p) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        if (p.length < this.dimension) {
            throw new IllegalArgumentException("p.length >= dimension required");
        }
        if (this.point[index] == null) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        this.point[index] = p;
    }
    
    public Object getType(final int index) {
        if (this.type[index] == null) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return this.type[index];
    }
    
    public void setType(final int index, final Object type) {
        if (type != MultiPath.MOVE_TO && type != MultiPath.LINE_TO) {
            throw new IllegalArgumentException("unknown type");
        }
        if (this.type[index] == null) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        if (index == 0 && type != MultiPath.MOVE_TO) {
            throw new IllegalArgumentException("type[0] must always be MOVE_TO");
        }
        this.type[index] = type;
    }
    
    public int getNumPoints() {
        return this.size;
    }
    
    public void setNumPoints(final int n) {
        if (n != 0 && this.point[n - 1] == null) {
            throw new ArrayIndexOutOfBoundsException(n);
        }
        this.size = n;
    }
    
    public int getCapacity() {
        return this.point.length;
    }
    
    public void ensureCapacity(final int capacity) {
        if (this.point.length < capacity) {
            int x = 2 * this.point.length;
            if (x < capacity) {
                x = capacity;
            }
            final double[][] p2 = new double[x][];
            for (int i = 0; i < this.size; ++i) {
                p2[i] = this.point[i];
            }
            final Object[] t2 = new Object[x];
            for (int j = 0; j < this.size; ++j) {
                t2[j] = this.type[j];
            }
            this.point = p2;
            this.type = t2;
        }
    }
    
    public void trimArray() {
        if (this.size < this.point.length) {
            final double[][] p2 = new double[this.size][];
            for (int i = 0; i < this.size; ++i) {
                p2[i] = this.point[i];
            }
            final Object[] t2 = new Object[this.size];
            for (int j = 0; j < this.size; ++j) {
                t2[j] = this.type[j];
            }
            this.point = p2;
            this.type = t2;
        }
    }
    
    public void lineTo(final double[] p) {
        this.append(p, MultiPath.LINE_TO);
    }
    
    public void moveTo(final double[] p) {
        this.append(p, MultiPath.MOVE_TO);
    }
    
    private void append(final double[] p, Object t) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        if (p.length < this.dimension) {
            throw new IllegalArgumentException("p.length >= dimension required");
        }
        if (this.size == 0) {
            t = MultiPath.MOVE_TO;
        }
        this.ensureCapacity(this.size + 1);
        this.point[this.size] = p;
        this.type[this.size] = t;
        ++this.size;
    }
    
    public double getDistSq(final double[] p) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        if (p.length < this.dimension) {
            throw new IllegalArgumentException("p.length >= dimension required");
        }
        final int n = this.getNumPoints();
        if (n == 0) {
            return Double.MAX_VALUE;
        }
        double dist = Double.MAX_VALUE;
        final double[] b = this.get(0);
        final double[] c = new double[this.dimension + 1];
        for (int i = 1; i < n; ++i) {
            final double[] a = this.get(i);
            if (this.getType(i) == MultiPath.LINE_TO) {
                final double d = Geom.ptSegDistSq(a, b, p, c, this.dimension);
                if (d < dist) {
                    dist = d;
                }
            }
        }
        return dist;
    }
    
    static {
        MOVE_TO = new Object();
        LINE_TO = new Object();
    }
}
