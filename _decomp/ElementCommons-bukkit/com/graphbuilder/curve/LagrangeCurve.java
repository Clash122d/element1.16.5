// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class LagrangeCurve extends ParametricCurve
{
    private ValueVector knotVector;
    private int baseIndex;
    private int baseLength;
    private boolean interpolateFirst;
    private boolean interpolateLast;
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    
    public LagrangeCurve(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.knotVector = new ValueVector(new double[] { 0.0, 0.3333333333333333, 0.6666666666666666, 1.0 }, 4);
        this.baseIndex = 1;
        this.baseLength = 1;
        this.interpolateFirst = false;
        this.interpolateLast = false;
        this.sharedData = LagrangeCurve.SHARED_DATA.get();
    }
    
    public int getBaseIndex() {
        return this.baseIndex;
    }
    
    public void setBaseIndex(final int b) {
        if (b < 0) {
            throw new IllegalArgumentException("base index >= 0 required.");
        }
        this.baseIndex = b;
    }
    
    public int getBaseLength() {
        return this.baseLength;
    }
    
    public void setBaseLength(final int b) {
        if (b <= 0) {
            throw new IllegalArgumentException("base length > 0 required.");
        }
        this.baseLength = b;
    }
    
    public boolean getInterpolateFirst() {
        return this.interpolateFirst;
    }
    
    public boolean getInterpolateLast() {
        return this.interpolateLast;
    }
    
    public void setInterpolateFirst(final boolean b) {
        this.interpolateFirst = b;
    }
    
    public void setInterpolateLast(final boolean b) {
        this.interpolateLast = b;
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
    
    @Override
    public int getSampleLimit() {
        return 1;
    }
    
    @Override
    protected void eval(final double[] p) {
        final double t = p[p.length - 1];
        for (int n = this.knotVector.size(), i = 0; i < n; ++i) {
            final double[] q = this.sharedData.pt[i];
            final double L = this.L(t, i);
            for (int j = 0; j < p.length - 1; ++j) {
                final int n2 = j;
                p[n2] += q[j] * L;
            }
        }
    }
    
    private double L(final double t, final int i) {
        double d = 1.0;
        for (int n = this.knotVector.size(), j = 0; j < n; ++j) {
            final double e = this.knotVector.get(i) - this.knotVector.get(j);
            if (e != 0.0) {
                d *= (t - this.knotVector.get(j)) / e;
            }
        }
        return d;
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("Group iterator not in range");
        }
        if (this.baseIndex + this.baseLength >= this.knotVector.size()) {
            throw new IllegalArgumentException("baseIndex + baseLength >= knotVector.size");
        }
        if (this.sharedData.pt.length < this.knotVector.size()) {
            this.sharedData.pt = new double[2 * this.knotVector.size()][];
        }
        this.gi.set(0, 0);
        boolean b = false;
        if (this.baseIndex != 0 && this.interpolateFirst) {
            for (int i = 0; i < this.knotVector.size(); ++i) {
                if (!this.gi.hasNext()) {
                    throw new IllegalArgumentException("Group iterator ended early");
                }
                this.sharedData.pt[i] = this.cp.getPoint(this.gi.next()).getLocation();
            }
            b = this.doBCAA(mp, this.knotVector.get(0), this.knotVector.get(this.baseIndex), b);
        }
        this.gi.set(0, 0);
        int last_i = 0;
        int last_j = 0;
        while (true) {
            final int temp_i = this.gi.index_i();
            final int temp_j = this.gi.count_j();
            int index_i = 0;
            int count_j = 0;
            int j = 0;
            int k;
            for (k = 0; k < this.knotVector.size(); ++k) {
                if (j == this.baseLength) {
                    index_i = this.gi.index_i();
                    count_j = this.gi.count_j();
                }
                if (!this.gi.hasNext()) {
                    break;
                }
                this.sharedData.pt[k] = this.cp.getPoint(this.gi.next()).getLocation();
                ++j;
            }
            if (k < this.knotVector.size()) {
                break;
            }
            this.gi.set(index_i, count_j);
            last_i = temp_i;
            last_j = temp_j;
            b = this.doBCAA(mp, this.knotVector.get(this.baseIndex), this.knotVector.get(this.baseIndex + this.baseLength), b);
        }
        if (this.baseIndex + this.baseLength < this.knotVector.size() - 1 && this.interpolateLast) {
            this.gi.set(last_i, last_j);
            for (int l = 0; l < this.knotVector.size(); ++l) {
                if (!this.gi.hasNext()) {
                    System.out.println("not enough points to interpolate last");
                    return;
                }
                this.sharedData.pt[l] = this.cp.getPoint(this.gi.next()).getLocation();
            }
            this.doBCAA(mp, this.knotVector.get(this.baseIndex + this.baseLength), this.knotVector.get(this.knotVector.size() - 1), b);
        }
    }
    
    private boolean doBCAA(final MultiPath mp, double t1, double t2, boolean b) {
        if (t2 < t1) {
            final double temp = t1;
            t1 = t2;
            t2 = temp;
        }
        if (!b) {
            b = true;
            final double[] d = new double[mp.getDimension() + 1];
            d[mp.getDimension()] = t1;
            this.eval(d);
            if (this.connect) {
                mp.lineTo(d);
            }
            else {
                mp.moveTo(d);
            }
        }
        BinaryCurveApproximationAlgorithm.genPts(this, t1, t2, mp);
        return b;
    }
    
    @Override
    public void resetMemory() {
        if (this.sharedData.pt.length > 0) {
            this.sharedData.pt = new double[0][];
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
        private double[][] pt;
        
        private SharedData() {
            this.pt = new double[0][];
        }
    }
}
