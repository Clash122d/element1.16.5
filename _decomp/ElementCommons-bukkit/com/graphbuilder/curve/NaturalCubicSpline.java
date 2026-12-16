// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class NaturalCubicSpline extends ParametricCurve
{
    private static final ThreadLocal<SharedData> SHARED_DATA;
    private final SharedData sharedData;
    private boolean closed;
    
    public NaturalCubicSpline(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
        this.sharedData = NaturalCubicSpline.SHARED_DATA.get();
        this.closed = false;
    }
    
    @Override
    protected void eval(final double[] p) {
        final int n = p.length - 1;
        final double t = p[n];
        final double t2 = t * t;
        final double t3 = t2 * t;
        int j = 0;
        for (int i = 0; i < n; ++i) {
            p[i] = this.sharedData.data[j++][this.sharedData.ci] + this.sharedData.data[j++][this.sharedData.ci] * t + this.sharedData.data[j++][this.sharedData.ci] * t2 + this.sharedData.data[j++][this.sharedData.ci] * t3;
        }
    }
    
    private void precalc(int n, final int dim, final boolean closed) {
        --n;
        final double[] a = this.sharedData.data[4 * dim];
        final double[] b = this.sharedData.data[4 * dim + 1];
        final double[] c = this.sharedData.data[4 * dim + 2];
        int k = 0;
        if (closed) {
            final double[] d = this.sharedData.data[4 * dim + 3];
            for (int j = 0; j < dim; ++j) {
                double e;
                d[1] = (a[1] = (e = 0.25));
                b[0] = e * 3.0 * (this.sharedData.pt[1][j] - this.sharedData.pt[n][j]);
                double h = 4.0;
                double f = 3.0 * (this.sharedData.pt[0][j] - this.sharedData.pt[n - 1][j]);
                double g = 1.0;
                for (int i = 1; i < n; ++i) {
                    e = (a[i + 1] = 1.0 / (4.0 - a[i]));
                    d[i + 1] = -e * d[i];
                    b[i] = e * (3.0 * (this.sharedData.pt[i + 1][j] - this.sharedData.pt[i - 1][j]) - b[i - 1]);
                    h -= g * d[i];
                    f -= g * b[i - 1];
                    g *= -a[i];
                }
                h -= (g + 1.0) * (a[n] + d[n]);
                b[n] = f - (g + 1.0) * b[n - 1];
                c[n] = b[n] / h;
                c[n - 1] = b[n - 1] - (a[n] + d[n]) * c[n];
                for (int i = n - 2; i >= 0; --i) {
                    c[i] = b[i] - a[i + 1] * c[i + 1] - d[i + 1] * c[n];
                }
                final double[] w = this.sharedData.data[k++];
                final double[] x = this.sharedData.data[k++];
                final double[] y = this.sharedData.data[k++];
                final double[] z = this.sharedData.data[k++];
                for (int l = 0; l < n; ++l) {
                    w[l] = this.sharedData.pt[l][j];
                    x[l] = c[l];
                    y[l] = 3.0 * (this.sharedData.pt[l + 1][j] - this.sharedData.pt[l][j]) - 2.0 * c[l] - c[l + 1];
                    z[l] = 2.0 * (this.sharedData.pt[l][j] - this.sharedData.pt[l + 1][j]) + c[l] + c[l + 1];
                }
                w[n] = this.sharedData.pt[n][j];
                x[n] = c[n];
                y[n] = 3.0 * (this.sharedData.pt[0][j] - this.sharedData.pt[n][j]) - 2.0 * c[n] - c[0];
                z[n] = 2.0 * (this.sharedData.pt[n][j] - this.sharedData.pt[0][j]) + c[n] + c[0];
            }
        }
        else {
            for (int m = 0; m < dim; ++m) {
                a[0] = 0.5;
                for (int i2 = 1; i2 < n; ++i2) {
                    a[i2] = 1.0 / (4.0 - a[i2 - 1]);
                }
                a[n] = 1.0 / (2.0 - a[n - 1]);
                b[0] = a[0] * (3.0 * (this.sharedData.pt[1][m] - this.sharedData.pt[0][m]));
                for (int i2 = 1; i2 < n; ++i2) {
                    b[i2] = a[i2] * (3.0 * (this.sharedData.pt[i2 + 1][m] - this.sharedData.pt[i2 - 1][m]) - b[i2 - 1]);
                }
                c[n] = (b[n] = a[n] * (3.0 * (this.sharedData.pt[n][m] - this.sharedData.pt[n - 1][m]) - b[n - 1]));
                for (int i2 = n - 1; i2 >= 0; --i2) {
                    c[i2] = b[i2] - a[i2] * c[i2 + 1];
                }
                final double[] w2 = this.sharedData.data[k++];
                final double[] x2 = this.sharedData.data[k++];
                final double[] y2 = this.sharedData.data[k++];
                final double[] z2 = this.sharedData.data[k++];
                for (int i3 = 0; i3 < n; ++i3) {
                    w2[i3] = this.sharedData.pt[i3][m];
                    x2[i3] = c[i3];
                    y2[i3] = 3.0 * (this.sharedData.pt[i3 + 1][m] - this.sharedData.pt[i3][m]) - 2.0 * c[i3] - c[i3 + 1];
                    z2[i3] = 2.0 * (this.sharedData.pt[i3][m] - this.sharedData.pt[i3 + 1][m]) + c[i3] + c[i3 + 1];
                }
                w2[n] = this.sharedData.pt[n][m];
                x2[n] = 0.0;
                z2[n] = (y2[n] = 0.0);
            }
        }
    }
    
    public void setClosed(final boolean b) {
        this.closed = b;
    }
    
    public boolean getClosed() {
        return this.closed;
    }
    
    @Override
    public int getSampleLimit() {
        return 1;
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("Group iterator not in range");
        }
        final int n = this.gi.getGroupSize();
        if (n < 2) {
            throw new IllegalArgumentException("Group iterator size < 2");
        }
        final int dim = mp.getDimension();
        final int x = 3 + 4 * dim + 1;
        if (this.sharedData.data.length < x) {
            final double[][] temp = new double[x][];
            for (int i = 0; i < this.sharedData.data.length; ++i) {
                temp[i] = this.sharedData.data[i];
            }
            this.sharedData.data = temp;
        }
        if (this.sharedData.pt.length < n) {
            final int m = 2 * n;
            this.sharedData.pt = new double[m][];
            for (int i = 0; i < this.sharedData.data.length; ++i) {
                this.sharedData.data[i] = new double[m];
            }
        }
        this.gi.set(0, 0);
        for (int j = 0; j < n; ++j) {
            this.sharedData.pt[j] = this.cp.getPoint(this.gi.next()).getLocation();
        }
        this.precalc(n, dim, this.closed);
        this.sharedData.ci = 0;
        final double[] p = new double[dim + 1];
        this.eval(p);
        if (this.connect) {
            mp.lineTo(p);
        }
        else {
            mp.moveTo(p);
        }
        for (int i = 0; i < n; ++i) {
            this.sharedData.ci = i;
            BinaryCurveApproximationAlgorithm.genPts(this, 0.0, 1.0, mp);
        }
    }
    
    @Override
    public void resetMemory() {
        if (this.sharedData.pt.length > 0) {
            this.sharedData.pt = new double[0][];
        }
        if (this.sharedData.data.length > 0) {
            this.sharedData.data = new double[0][];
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
        private double[][] data;
        private int ci;
        
        private SharedData() {
            this.pt = new double[0][];
            this.data = new double[0][];
            this.ci = 0;
        }
    }
}
