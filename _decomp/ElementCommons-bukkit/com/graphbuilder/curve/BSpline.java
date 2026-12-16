// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class BSpline extends ParametricCurve
{
    public static final int UNIFORM_CLAMPED = 0;
    public static final int UNIFORM_UNCLAMPED = 1;
    public static final int NON_UNIFORM = 2;
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    private ValueVector knotVector;
    private double t_min;
    private double t_max;
    private int sampleLimit;
    private int degree;
    private int knotVectorType;
    private boolean useDefaultInterval;
    
    public BSpline(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.sharedData = BSpline.SHARED_DATA.get();
        this.knotVector = new ValueVector(new double[] { 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 1.0 }, 8);
        this.t_min = 0.0;
        this.t_max = 1.0;
        this.sampleLimit = 1;
        this.degree = 4;
        this.knotVectorType = 0;
        this.useDefaultInterval = true;
    }
    
    @Override
    protected void eval(final double[] p) {
        final int dim = p.length - 1;
        final double t = p[dim];
        final int numPts = this.gi.getGroupSize();
        this.gi.set(0, 0);
        for (int i = 0; i < numPts; ++i) {
            final double w = this.N(t, i);
            final double[] loc = this.cp.getPoint(this.gi.next()).getLocation();
            for (int j = 0; j < dim; ++j) {
                final int n = j;
                p[n] += loc[j] * w;
            }
        }
    }
    
    public void setInterval(final double t_min, final double t_max) {
        if (t_min > t_max) {
            throw new IllegalArgumentException("t_min <= t_max required.");
        }
        this.t_min = t_min;
        this.t_max = t_max;
    }
    
    public double t_min() {
        return this.t_min;
    }
    
    public double t_max() {
        return this.t_max;
    }
    
    @Override
    public int getSampleLimit() {
        return this.sampleLimit;
    }
    
    public void setSampleLimit(final int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Sample-limit >= 0 required.");
        }
        this.sampleLimit = limit;
    }
    
    public int getDegree() {
        return this.degree - 1;
    }
    
    public void setDegree(final int d) {
        if (d <= 0) {
            throw new IllegalArgumentException("Degree > 0 required.");
        }
        this.degree = d + 1;
    }
    
    public ValueVector getKnotVector() {
        return this.knotVector;
    }
    
    public void setKnotVector(final ValueVector v) {
        if (v == null) {
            throw new IllegalArgumentException("Knot-vector cannot be null.");
        }
        this.knotVector = v;
    }
    
    public boolean getUseDefaultInterval() {
        return this.useDefaultInterval;
    }
    
    public void setUseDefaultInterval(final boolean b) {
        this.useDefaultInterval = b;
    }
    
    public int getKnotVectorType() {
        return this.knotVectorType;
    }
    
    public void setKnotVectorType(final int type) {
        if (type < 0 || type > 2) {
            throw new IllegalArgumentException("Unknown knot-vector type.");
        }
        this.knotVectorType = type;
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("Group iterator not in range");
        }
        final int numPts = this.gi.getGroupSize();
        final int f = numPts - this.degree;
        if (f < 0) {
            throw new IllegalArgumentException("group iterator size - degree < 0");
        }
        final int x = numPts + this.degree;
        if (this.sharedData.knot.length < x) {
            this.sharedData.knot = new double[2 * x];
        }
        double t1 = this.t_min;
        double t2 = this.t_max;
        if (this.knotVectorType == 2) {
            if (this.knotVector.size() != x) {
                throw new IllegalArgumentException("knotVector.size(" + this.knotVector.size() + ") != " + x);
            }
            this.sharedData.knot[0] = this.knotVector.get(0);
            for (int i = 1; i < x; ++i) {
                this.sharedData.knot[i] = this.knotVector.get(i);
                if (this.sharedData.knot[i] < this.sharedData.knot[i - 1]) {
                    throw new IllegalArgumentException("Knot not in sorted order! (knot[" + i + "] < knot[" + i + "-1])");
                }
            }
        }
        else if (this.knotVectorType == 1) {
            final double grad = 1.0 / (x - 1);
            for (int j = 0; j < x; ++j) {
                this.sharedData.knot[j] = j * grad;
            }
            if (this.useDefaultInterval) {
                t1 = (this.degree - 1) * grad;
                t2 = 1.0 - (this.degree - 1) * grad;
            }
        }
        else if (this.knotVectorType == 0) {
            final double grad = 1.0 / (f + 1);
            for (int j = 0; j < this.degree; ++j) {
                this.sharedData.knot[j] = 0.0;
            }
            int k = this.degree;
            for (int l = 1; l <= f; ++l) {
                this.sharedData.knot[k++] = l * grad;
            }
            for (int l = k; l < x; ++l) {
                this.sharedData.knot[l] = 1.0;
            }
            if (this.useDefaultInterval) {
                t1 = 0.0;
                t2 = 1.0;
            }
        }
        if (this.sharedData.a.length < this.degree) {
            this.sharedData.a = new int[2 * this.degree];
            this.sharedData.c = new int[2 * this.degree];
        }
        final double[] p = new double[mp.getDimension() + 1];
        p[mp.getDimension()] = t1;
        this.eval(p);
        if (this.connect) {
            mp.lineTo(p);
        }
        else {
            mp.moveTo(p);
        }
        BinaryCurveApproximationAlgorithm.genPts(this, t1, t2, mp);
    }
    
    protected double N(final double t, final int i) {
        double d = 0.0;
        for (int j = 0; j < this.degree; ++j) {
            final double t2 = this.sharedData.knot[i + j];
            final double t3 = this.sharedData.knot[i + j + 1];
            if (t >= t2 && t <= t3 && t2 != t3) {
                final int dm2 = this.degree - 2;
                for (int k = this.degree - j - 1; k >= 0; --k) {
                    this.sharedData.a[k] = 0;
                }
                if (j > 0) {
                    for (int k = 0; k < j; ++k) {
                        this.sharedData.c[k] = k;
                    }
                    this.sharedData.c[j] = Integer.MAX_VALUE;
                }
                else {
                    this.sharedData.c[0] = dm2;
                    this.sharedData.c[1] = this.degree;
                }
                int z = 0;
                while (true) {
                    if (this.sharedData.c[z] < this.sharedData.c[z + 1] - 1) {
                        double e = 1.0;
                        int bc = 0;
                        int y = dm2 - j;
                        int p = j - 1;
                        for (int m = dm2, n = this.degree; m >= 0; --m, --n) {
                            if (p >= 0 && this.sharedData.c[p] == m) {
                                final int w = i + bc;
                                final double kd = this.sharedData.knot[w + n];
                                e *= (kd - t) / (kd - this.sharedData.knot[w + 1]);
                                ++bc;
                                --p;
                            }
                            else {
                                final int w = i + this.sharedData.a[y];
                                final double kw = this.sharedData.knot[w];
                                e *= (t - kw) / (this.sharedData.knot[w + n - 1] - kw);
                                --y;
                            }
                        }
                        if (j > 0) {
                            int g = 0;
                            boolean reset = false;
                            while (true) {
                                final int[] access$200 = this.sharedData.a;
                                final int n2 = g;
                                ++access$200[n2];
                                if (this.sharedData.a[g] <= j) {
                                    break;
                                }
                                ++g;
                                reset = true;
                            }
                            if (reset) {
                                for (int h = g - 1; h >= 0; --h) {
                                    this.sharedData.a[h] = this.sharedData.a[g];
                                }
                            }
                        }
                        d += e;
                        final int[] access$201 = this.sharedData.c;
                        final int n3 = z;
                        ++access$201[n3];
                        if (this.sharedData.c[z] > dm2) {
                            break;
                        }
                        for (int l = 0; l < z; ++l) {
                            this.sharedData.c[l] = l;
                        }
                        z = 0;
                    }
                    else {
                        ++z;
                    }
                }
                break;
            }
        }
        return d;
    }
    
    @Override
    public void resetMemory() {
        if (this.sharedData.a.length > 0) {
            this.sharedData.a = new int[0];
            this.sharedData.c = new int[0];
        }
        if (this.sharedData.knot.length > 0) {
            this.sharedData.knot = new double[0];
        }
    }
    
    static {
        SHARED_DATA = new ThreadLocal<SharedData>() {
            @Override
            protected SharedData initialValue() {
                return new SharedData();
            }
        };
    }
    
    private static class SharedData
    {
        private int[] a;
        private int[] c;
        private double[] knot;
        
        private SharedData() {
            this.a = new int[0];
            this.c = new int[0];
            this.knot = new double[0];
        }
    }
}
