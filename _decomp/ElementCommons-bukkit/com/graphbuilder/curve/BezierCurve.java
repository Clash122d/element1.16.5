// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.math.PascalsTriangle;

public class BezierCurve extends ParametricCurve
{
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    private final PascalsTriangle pascalsTriangle;
    private double t_min;
    private double t_max;
    private int sampleLimit;
    
    public BezierCurve(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.sharedData = BezierCurve.SHARED_DATA.get();
        this.pascalsTriangle = new PascalsTriangle();
        this.t_min = 0.0;
        this.t_max = 1.0;
        this.sampleLimit = 1;
    }
    
    public void eval(final double[] p) {
        final double t = p[p.length - 1];
        final int numPts = this.gi.getGroupSize();
        if (numPts > this.sharedData.a.length) {
            this.sharedData.a = new double[2 * numPts];
        }
        this.sharedData.a[numPts - 1] = 1.0;
        double b = 1.0;
        final double one_minus_t = 1.0 - t;
        for (int i = numPts - 2; i >= 0; --i) {
            this.sharedData.a[i] = this.sharedData.a[i + 1] * one_minus_t;
        }
        this.gi.set(0, 0);
        for (int i = 0; i < numPts; ++i) {
            final double pt = this.pascalsTriangle.nCr(numPts - 1, i);
            if (!Double.isInfinite(pt)) {
                if (!Double.isNaN(pt)) {
                    final double gravity = this.sharedData.a[i] * b * pt;
                    final double[] d = this.cp.getPoint(this.gi.next()).getLocation();
                    for (int j = 0; j < p.length - 1; ++j) {
                        p[j] += d[j] * gravity;
                    }
                }
            }
            b *= t;
        }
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
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("group iterator not in range");
        }
        final int n = mp.getDimension();
        final double[] d = new double[n + 1];
        d[n] = this.t_min;
        this.eval(d);
        if (this.connect) {
            mp.lineTo(d);
        }
        else {
            mp.moveTo(d);
        }
        BinaryCurveApproximationAlgorithm.genPts(this, this.t_min, this.t_max, mp);
    }
    
    @Override
    public void resetMemory() {
        if (this.sharedData.a.length > 0) {
            this.sharedData.a = new double[0];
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
        private double[] a;
        
        private SharedData() {
            this.a = new double[0];
        }
    }
}
