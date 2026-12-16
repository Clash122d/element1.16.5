// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class CardinalSpline extends ParametricCurve
{
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    private double alpha;
    
    public CardinalSpline(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.sharedData = CardinalSpline.SHARED_DATA.get();
        this.alpha = 0.5;
    }
    
    @Override
    protected void eval(final double[] p) {
        final double t = p[p.length - 1];
        final double t2 = t * t;
        final double t3 = t2 * t;
        final double a = 2.0 * t3 - 3.0 * t2 + 1.0;
        final double b = -2.0 * t3 + 3.0 * t2;
        final double c = this.alpha * (t3 - 2.0 * t2 + t);
        final double d = this.alpha * (t3 - t2);
        for (int i = 0; i < p.length - 1; ++i) {
            p[i] = a * this.sharedData.pt[1][i] + b * this.sharedData.pt[2][i] + c * (this.sharedData.pt[2][i] - this.sharedData.pt[0][i]) + d * (this.sharedData.pt[3][i] - this.sharedData.pt[1][i]);
        }
    }
    
    public double getAlpha() {
        return this.alpha;
    }
    
    public void setAlpha(final double a) {
        this.alpha = a;
    }
    
    @Override
    public int getSampleLimit() {
        return 1;
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("group iterator not in range");
        }
        if (this.gi.getGroupSize() < 4) {
            throw new IllegalArgumentException("more than 4 groups required");
        }
        this.gi.set(0, 0);
        for (int i = 0; i < 4; ++i) {
            this.sharedData.pt[i] = this.cp.getPoint(this.gi.next()).getLocation();
        }
        final double[] d = new double[mp.getDimension() + 1];
        this.eval(d);
        if (this.connect) {
            mp.lineTo(d);
        }
        else {
            mp.moveTo(d);
        }
        this.gi.set(0, 0);
    Block_6:
        while (true) {
            final int index_i = this.gi.index_i();
            final int count_j = this.gi.count_j();
            for (int j = 0; j < 4; ++j) {
                if (!this.gi.hasNext()) {
                    break Block_6;
                }
                this.sharedData.pt[j] = this.cp.getPoint(this.gi.next()).getLocation();
            }
            this.gi.set(index_i, count_j);
            this.gi.next();
            BinaryCurveApproximationAlgorithm.genPts(this, 0.0, 1.0, mp);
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
            this.pt = new double[4][];
        }
    }
}
