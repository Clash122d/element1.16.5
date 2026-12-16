// 
// Decompiled by Procyon v0.6.0
// 

package org.khelekore.prtree;

public class MinDist2D
{
    private MinDist2D() {
    }
    
    public static double get(final double minx, final double miny, final double maxx, final double maxy, final double x, final double y) {
        final double rx = r(x, minx, maxx);
        final double ry = r(y, miny, maxy);
        final double xd = x - rx;
        final double yd = y - ry;
        return xd * xd + yd * yd;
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
