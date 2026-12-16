// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.math;

public final class PascalsTriangle
{
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    
    public PascalsTriangle() {
        this.sharedData = PascalsTriangle.SHARED_DATA.get();
    }
    
    public double nCr(final int n, int r) {
        if (n < 0 || r < 0 || r > n) {
            return 0.0;
        }
        if (n >= this.sharedData.pt.length) {
            final int d = 2 * this.sharedData.pt.length;
            double[][] pt2 = null;
            if (n > d) {
                pt2 = new double[n + 1][];
            }
            else {
                pt2 = new double[d + 1][];
            }
            for (int i = 0; i < this.sharedData.pt.length; ++i) {
                pt2[i] = this.sharedData.pt[i];
            }
            for (int i = this.sharedData.pt.length; i < pt2.length; ++i) {
                (pt2[i] = new double[i / 2 + 1])[0] = 1.0;
                for (int j = 1; j < pt2[i].length; ++j) {
                    double x = pt2[i - 1][j - 1];
                    if (j < pt2[i - 1].length) {
                        x += pt2[i - 1][j];
                    }
                    else {
                        x *= 2.0;
                    }
                    pt2[i][j] = x;
                }
            }
            this.sharedData.pt = pt2;
        }
        if (2 * r > n) {
            r = n - r;
        }
        return this.sharedData.pt[n][r];
    }
    
    public void reset() {
        this.sharedData.pt = new double[][] { { 1.0 } };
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
            this.pt = new double[][] { { 1.0 } };
        }
    }
}
