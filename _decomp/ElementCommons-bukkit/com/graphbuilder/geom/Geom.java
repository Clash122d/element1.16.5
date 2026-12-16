// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.geom;

public final class Geom
{
    public static final Object PARALLEL;
    public static final Object INTERSECT;
    
    private Geom() {
    }
    
    public static double getAngle(final double originX, final double originY, final double x, final double y) {
        final double adj = x - originX;
        final double opp = y - originY;
        double rad = 0.0;
        if (adj == 0.0) {
            if (opp == 0.0) {
                return 0.0;
            }
            rad = 1.5707963267948966;
        }
        else {
            rad = Math.atan(opp / adj);
            if (rad < 0.0) {
                rad = -rad;
            }
        }
        if (x >= originX) {
            if (y < originY) {
                rad = 6.283185307179586 - rad;
            }
        }
        else if (y < originY) {
            rad += 3.141592653589793;
        }
        else {
            rad = 3.141592653589793 - rad;
        }
        return rad;
    }
    
    public static double getAngle(final Point2d origin, final Point2d p) {
        return getAngle(origin.getX(), origin.getY(), p.getX(), p.getY());
    }
    
    public static double ptLineDistSq(final double x1, final double y1, final double x2, final double y2, final double x, final double y, final double[] result) {
        final double run = x2 - x1;
        final double rise = y2 - y1;
        double t = 0.0;
        final double f = run * run + rise * rise;
        if (f != 0.0) {
            t = (run * (x - x1) + rise * (y - y1)) / f;
        }
        final double nx = x1 + t * run;
        final double ny = y1 + t * rise;
        if (result != null) {
            result[0] = nx;
            result[1] = ny;
            result[2] = t;
        }
        final double dx = x - nx;
        final double dy = y - ny;
        return dx * dx + dy * dy;
    }
    
    public static double ptSegDistSq(final double x1, final double y1, final double x2, final double y2, final double x, final double y, final double[] result) {
        final double run = x2 - x1;
        final double rise = y2 - y1;
        double t = 0.0;
        final double f = run * run + rise * rise;
        if (f != 0.0) {
            t = (run * (x - x1) + rise * (y - y1)) / f;
        }
        if (t < 0.0) {
            t = 0.0;
        }
        else if (t > 1.0) {
            t = 1.0;
        }
        final double nx = x1 + t * run;
        final double ny = y1 + t * rise;
        if (result != null) {
            result[0] = nx;
            result[1] = ny;
            result[2] = t;
        }
        final double dx = x - nx;
        final double dy = y - ny;
        return dx * dx + dy * dy;
    }
    
    public static double ptLineDistSq(final double[] a, final double[] b, final double[] c, final double[] d, final int n) {
        for (int i = 0; i < n; ++i) {
            d[i] = b[i] - a[i];
        }
        double f = 0.0;
        for (int j = 0; j < n; ++j) {
            f += d[j] * d[j];
        }
        double t = 0.0;
        if (f != 0.0) {
            double g = 0.0;
            for (int k = 0; k < n; ++k) {
                g += d[k] * (c[k] - a[k]);
            }
            t = g / f;
        }
        for (int l = 0; l < n; ++l) {
            d[l] = a[l] + t * d[l];
        }
        d[n] = t;
        double distSq = 0.0;
        for (int k = 0; k < n; ++k) {
            final double h = c[k] - d[k];
            distSq += h * h;
        }
        return distSq;
    }
    
    public static double ptSegDistSq(final double[] a, final double[] b, final double[] c, final double[] d, final int n) {
        for (int i = 0; i < n; ++i) {
            d[i] = b[i] - a[i];
        }
        double f = 0.0;
        for (int j = 0; j < n; ++j) {
            f += d[j] * d[j];
        }
        double t = 0.0;
        if (f != 0.0) {
            double g = 0.0;
            for (int k = 0; k < n; ++k) {
                g += d[k] * (c[k] - a[k]);
            }
            t = g / f;
        }
        if (t < 0.0) {
            t = 0.0;
        }
        else if (t > 1.0) {
            t = 1.0;
        }
        for (int l = 0; l < n; ++l) {
            d[l] = a[l] + t * d[l];
        }
        d[n] = t;
        double distSq = 0.0;
        for (int k = 0; k < n; ++k) {
            final double h = c[k] - d[k];
            distSq += h * h;
        }
        return distSq;
    }
    
    public static Object getLineLineIntersection(final double x1, final double y1, final double x2, final double y2, final double x3, final double y3, final double x4, final double y4, final double[] result) {
        final double bx = x2 - x1;
        final double by = y2 - y1;
        final double dx = x4 - x3;
        final double dy = y4 - y3;
        final double b_dot_d_perp = bx * dy - by * dx;
        if (b_dot_d_perp == 0.0) {
            return Geom.PARALLEL;
        }
        final double cx = x3 - x1;
        final double cy = y3 - y1;
        final double t = (cx * dy - cy * dx) / b_dot_d_perp;
        if (result != null) {
            result[0] = x1 + t * bx;
            result[1] = y1 + t * by;
            result[2] = t;
        }
        return Geom.INTERSECT;
    }
    
    public static Object getLineSegIntersection(final double x1, final double y1, final double x2, final double y2, final double x3, final double y3, final double x4, final double y4, final double[] result) {
        final double bx = x2 - x1;
        final double by = y2 - y1;
        final double dx = x4 - x3;
        final double dy = y4 - y3;
        final double b_dot_d_perp = bx * dy - by * dx;
        if (b_dot_d_perp == 0.0) {
            return Geom.PARALLEL;
        }
        final double cx = x3 - x1;
        final double cy = y3 - y1;
        final double u = (cx * by - cy * bx) / b_dot_d_perp;
        if (u < 0.0 || u > 1.0) {
            return null;
        }
        if (result != null) {
            result[0] = x3 + u * dx;
            result[1] = y3 + u * dy;
            result[2] = u;
        }
        return Geom.INTERSECT;
    }
    
    public static Object getSegSegIntersection(final double x1, final double y1, final double x2, final double y2, final double x3, final double y3, final double x4, final double y4, final double[] result) {
        final double bx = x2 - x1;
        final double by = y2 - y1;
        final double dx = x4 - x3;
        final double dy = y4 - y3;
        final double b_dot_d_perp = bx * dy - by * dx;
        if (b_dot_d_perp == 0.0) {
            return Geom.PARALLEL;
        }
        final double cx = x3 - x1;
        final double cy = y3 - y1;
        final double t = (cx * dy - cy * dx) / b_dot_d_perp;
        if (t < 0.0 || t > 1.0) {
            return null;
        }
        final double u = (cx * by - cy * bx) / b_dot_d_perp;
        if (u < 0.0 || u > 1.0) {
            return null;
        }
        if (result != null) {
            result[0] = x1 + t * bx;
            result[1] = y1 + t * by;
            result[2] = t;
        }
        return Geom.INTERSECT;
    }
    
    public static boolean getCircle(final double x1, final double y1, final double x2, final double y2, final double x3, final double y3, final double[] result) {
        final double ax = x2 - x1;
        final double ay = y2 - y1;
        final double cx = x1 - x3;
        final double cy = y1 - y3;
        final double aPerpDOTc = ax * cy - ay * cx;
        if (aPerpDOTc == 0.0) {
            return false;
        }
        final double bx = x3 - x2;
        final double by = y3 - y2;
        final double bDOTc = bx * cx + by * cy;
        final double qo = bDOTc / aPerpDOTc;
        final double sx = x1 + (ax - qo * ay) / 2.0;
        final double sy = y1 + (ay + qo * ax) / 2.0;
        final double dx = x1 - sx;
        final double dy = y1 - sy;
        final double rSquared = dx * dx + dy * dy;
        if (result != null) {
            result[0] = sx;
            result[1] = sy;
            result[2] = rSquared;
        }
        return true;
    }
    
    public static double getTriangleAreaSq(final double x1, final double y1, final double x2, final double y2, final double x3, final double y3) {
        final double ax = x1 - x2;
        final double ay = y1 - y2;
        final double bx = x2 - x3;
        final double by = y2 - y3;
        final double cx = x3 - x1;
        final double cy = y3 - y1;
        double a = (ax * ax + ay * ay) / 2.0;
        double b = (bx * bx + by * by) / 2.0;
        double c = (cx * cx + cy * cy) / 2.0;
        if (b < a) {
            final double t = a;
            a = b;
            b = t;
        }
        if (c < a) {
            final double t = a;
            a = c;
            c = t;
        }
        final double d = (a + (b - c)) / 2.0;
        return a * b - d * d;
    }
    
    public static double getTriangleAreaSq(double a, double b, double c) {
        if (a < 0.0) {
            throw new IllegalArgumentException("a >= 0 required");
        }
        if (b < 0.0) {
            throw new IllegalArgumentException("b >= 0 required");
        }
        if (c < 0.0) {
            throw new IllegalArgumentException("c >= 0 required");
        }
        if (a > b + c) {
            throw new IllegalArgumentException("a <= b + c required");
        }
        if (b > a + c) {
            throw new IllegalArgumentException("b <= a + c required");
        }
        if (c > a + b) {
            throw new IllegalArgumentException("c <= a + b required");
        }
        if (a < c) {
            final double t = c;
            c = a;
            a = t;
        }
        if (b < c) {
            final double t = c;
            c = b;
            b = t;
        }
        if (a < b) {
            final double t = b;
            b = a;
            a = t;
        }
        return (a + (b + c)) * (c - (a - b)) * (c + (a - b)) * (a + (b - c)) / 16.0;
    }
    
    static {
        PARALLEL = new Object();
        INTERSECT = new Object();
    }
}
