// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class NURBSpline extends BSpline
{
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    private ValueVector weightVector;
    private boolean useWeightVector;
    
    public NURBSpline(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.sharedData = NURBSpline.SHARED_DATA.get();
        this.weightVector = new ValueVector(new double[] { 1.0, 1.0, 1.0, 1.0 }, 4);
        this.useWeightVector = true;
    }
    
    @Override
    protected void eval(final double[] p) {
        final int dim = p.length - 1;
        final double t = p[dim];
        double sum2 = 0.0;
        final int numPts = this.gi.getGroupSize();
        for (int i = 0; i < numPts; ++i) {
            this.sharedData.nw[i] = this.N(t, i) * this.sharedData.weight[i];
            sum2 += this.sharedData.nw[i];
        }
        if (sum2 == 0.0) {
            sum2 = 1.0;
        }
        for (int i = 0; i < dim; ++i) {
            double sum3 = 0.0;
            this.gi.set(0, 0);
            for (int j = 0; j < numPts; ++j) {
                sum3 += this.sharedData.nw[j] * this.cp.getPoint(this.gi.next()).getLocation()[i];
            }
            p[i] = sum3 / sum2;
        }
    }
    
    public ValueVector getWeightVector() {
        return this.weightVector;
    }
    
    public void setWeightVector(final ValueVector v) {
        if (v == null) {
            throw new IllegalArgumentException("Weight-vector cannot be null.");
        }
        this.weightVector = v;
    }
    
    public boolean getUseWeightVector() {
        return this.useWeightVector;
    }
    
    public void setUseWeightVector(final boolean b) {
        this.useWeightVector = b;
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("Group iterator not in range");
        }
        final int numPts = this.gi.getGroupSize();
        if (this.sharedData.nw.length < numPts) {
            this.sharedData.nw = new double[2 * numPts];
            this.sharedData.weight = new double[2 * numPts];
        }
        if (this.useWeightVector) {
            if (this.weightVector.size() != numPts) {
                throw new IllegalArgumentException("weightVector.size(" + this.weightVector.size() + ") != group iterator size(" + numPts + ")");
            }
            for (int i = 0; i < numPts; ++i) {
                this.sharedData.weight[i] = this.weightVector.get(i);
                if (this.sharedData.weight[i] < 0.0) {
                    throw new IllegalArgumentException("Negative weight not allowed");
                }
            }
        }
        else {
            for (int i = 0; i < numPts; ++i) {
                this.sharedData.weight[i] = 1.0;
            }
        }
        super.appendTo(mp);
    }
    
    @Override
    public void resetMemory() {
        super.resetMemory();
        if (this.sharedData.nw.length > 0) {
            this.sharedData.nw = new double[0];
            this.sharedData.weight = new double[0];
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
        private double[] nw;
        private double[] weight;
        
        private SharedData() {
            this.nw = new double[0];
            this.weight = new double[0];
        }
    }
}
