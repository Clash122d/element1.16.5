// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.geom.Geom;

public final class BinaryCurveApproximationAlgorithm
{
    private BinaryCurveApproximationAlgorithm() {
    }
    
    public static void genPts(final ParametricCurve pc, final double t_min, final double t_max, final MultiPath mp) {
        if (t_min > t_max) {
            throw new IllegalArgumentException("t_min <= t_max required.");
        }
        final int n = mp.getDimension();
        double t1 = t_min;
        double t2 = t_max;
        double[][] stack = new double[10][];
        int count = 0;
        double[] rdy = new double[n + 1];
        rdy[n] = t1;
        pc.eval(rdy);
        final double[] p = new double[n + 1];
        p[n] = t2;
        pc.eval(p);
        stack[count++] = p;
        final double[][] limit = new double[pc.getSampleLimit()][];
        final double flatSq = mp.getFlatness() * mp.getFlatness();
        final double[] d = new double[n + 1];
        while (true) {
            double m = (t1 + t2) / 2.0;
            double[] pt = new double[n + 1];
            pt[n] = m;
            pc.eval(pt);
            final double dist = Geom.ptSegDistSq(rdy, stack[count - 1], pt, d, n);
            if (Double.isNaN(dist) || Double.isInfinite(dist)) {
                final String msg = "NaN or infinity resulted from calling the eval method of the " + pc.getClass().getName() + " class.";
                throw new RuntimeException(msg);
            }
            boolean flag = false;
            if (dist < flatSq) {
                int i = 0;
                double mm = 0.0;
                while (i < limit.length) {
                    mm = (t1 + m) / 2.0;
                    final double[] q = new double[n + 1];
                    (limit[i] = q)[n] = mm;
                    pc.eval(q);
                    if (Geom.ptSegDistSq(rdy, pt, q, d, n) >= flatSq) {
                        break;
                    }
                    m = mm;
                    ++i;
                }
                if (i == limit.length) {
                    flag = true;
                }
                else {
                    stack = checkSpace(stack, count);
                    stack[count++] = pt;
                    for (int j = 0; j <= i; ++j) {
                        stack = checkSpace(stack, count);
                        stack[count++] = limit[j];
                    }
                    t2 = mm;
                }
            }
            if (flag) {
                mp.lineTo(rdy);
                mp.lineTo(pt);
                rdy = stack[--count];
                if (count == 0) {
                    mp.lineTo(rdy);
                    return;
                }
                pt = stack[count - 1];
                t1 = t2;
                t2 = pt[n];
            }
            else {
                if (t2 <= m) {
                    continue;
                }
                stack = checkSpace(stack, count);
                stack[count++] = pt;
                t2 = m;
            }
        }
    }
    
    private static double[][] checkSpace(final double[][] stack, final int size) {
        if (size == stack.length) {
            final double[][] arr = new double[2 * size][];
            for (int i = 0; i < size; ++i) {
                arr[i] = stack[i];
            }
            return arr;
        }
        return stack;
    }
}
