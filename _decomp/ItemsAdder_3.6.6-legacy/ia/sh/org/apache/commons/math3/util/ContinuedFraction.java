// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.MaxCountExceededException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.ConvergenceException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public abstract class ContinuedFraction
{
    private static final double DEFAULT_EPSILON = 1.0E-8;
    
    protected ContinuedFraction() {
    }
    
    protected abstract double getA(final int p0, final double p1);
    
    protected abstract double getB(final int p0, final double p1);
    
    public double evaluate(final double n) {
        return this.evaluate(n, 1.0E-8, Integer.MAX_VALUE);
    }
    
    public double evaluate(final double n, final double n2) {
        return this.evaluate(n, n2, Integer.MAX_VALUE);
    }
    
    public double evaluate(final double n, final int n2) {
        return this.evaluate(n, 1.0E-8, n2);
    }
    
    public double evaluate(final double d, final double n, final int i) {
        double a = this.getA(0, d);
        if (Precision.equals(a, 0.0, 1.0E-50)) {
            a = 1.0E-50;
        }
        int j = 1;
        double n2 = 0.0;
        double n3 = a;
        double n4 = a;
        while (j < i) {
            final double a2 = this.getA(j, d);
            final double b = this.getB(j, d);
            double n5 = a2 + b * n2;
            if (Precision.equals(n5, 0.0, 1.0E-50)) {
                n5 = 1.0E-50;
            }
            double n6 = a2 + b / n3;
            if (Precision.equals(n6, 0.0, 1.0E-50)) {
                n6 = 1.0E-50;
            }
            final double n7 = 1.0 / n5;
            final double n8 = n6 * n7;
            n4 = a * n8;
            if (Double.isInfinite(n4)) {
                throw new ConvergenceException(LocalizedFormats.CONTINUED_FRACTION_INFINITY_DIVERGENCE, new Object[] { d });
            }
            if (Double.isNaN(n4)) {
                throw new ConvergenceException(LocalizedFormats.CONTINUED_FRACTION_NAN_DIVERGENCE, new Object[] { d });
            }
            if (FastMath.abs(n8 - 1.0) < n) {
                break;
            }
            n2 = n7;
            n3 = n6;
            a = n4;
            ++j;
        }
        if (j >= i) {
            throw new MaxCountExceededException(LocalizedFormats.NON_CONVERGENT_CONTINUED_FRACTION, i, new Object[] { d });
        }
        return n4;
    }
}
