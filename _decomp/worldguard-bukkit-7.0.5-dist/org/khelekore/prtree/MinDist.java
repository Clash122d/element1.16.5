// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public class MinDist
{
    private MinDist() {
    }
    
    public static double get(final MBR mbr, final PointND p) {
        double res = 0.0;
        for (int i = 0; i < p.getDimensions(); ++i) {
            final double o = p.getOrd(i);
            final double rv = r(o, mbr.getMin(i), mbr.getMax(i));
            final double dr = o - rv;
            res += dr * dr;
        }
        return res;
    }
    
    private static double r(final double x, final double min, final double max) {
        double r = x;
        if (x < min) {
            r = min;
        }
        if (x > max) {
            r = max;
        }
        return r;
    }
}
