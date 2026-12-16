// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.special;

import ia.sh.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import ia.sh.org.apache.commons.math3.util.FastMath;

public class Beta
{
    private static final double DEFAULT_EPSILON = 1.0E-14;
    private static final double HALF_LOG_TWO_PI = 0.9189385332046727;
    private static final double[] DELTA;
    
    private Beta() {
    }
    
    public static double regularizedBeta(final double n, final double n2, final double n3) {
        return regularizedBeta(n, n2, n3, 1.0E-14, Integer.MAX_VALUE);
    }
    
    public static double regularizedBeta(final double n, final double n2, final double n3, final double n4) {
        return regularizedBeta(n, n2, n3, n4, Integer.MAX_VALUE);
    }
    
    public static double regularizedBeta(final double n, final double n2, final double n3, final int n4) {
        return regularizedBeta(n, n2, n3, 1.0E-14, n4);
    }
    
    public static double regularizedBeta(final double v, final double v2, final double v3, final double n, final int n2) {
        double n3;
        if (Double.isNaN(v) || Double.isNaN(v2) || Double.isNaN(v3) || v < 0.0 || v > 1.0 || v2 <= 0.0 || v3 <= 0.0) {
            n3 = Double.NaN;
        }
        else if (v > (v2 + 1.0) / (2.0 + v3 + v2) && 1.0 - v <= (v3 + 1.0) / (2.0 + v3 + v2)) {
            n3 = 1.0 - regularizedBeta(1.0 - v, v3, v2, n, n2);
        }
        else {
            n3 = FastMath.exp(v2 * FastMath.log(v) + v3 * FastMath.log1p(-v) - FastMath.log(v2) - logBeta(v2, v3)) * 1.0 / new Beta$1(v3, v2).evaluate(v, n, n2);
        }
        return n3;
    }
    
    @Deprecated
    public static double logBeta(final double n, final double n2, final double n3, final int n4) {
        return logBeta(n, n2);
    }
    
    private static double logGammaSum(final double d, final double d2) {
        if (d < 1.0 || d > 2.0) {
            throw new OutOfRangeException(d, 1.0, 2.0);
        }
        if (d2 < 1.0 || d2 > 2.0) {
            throw new OutOfRangeException(d2, 1.0, 2.0);
        }
        final double n = d - 1.0 + (d2 - 1.0);
        if (n <= 0.5) {
            return Gamma.logGamma1p(1.0 + n);
        }
        if (n <= 1.5) {
            return Gamma.logGamma1p(n) + FastMath.log1p(n);
        }
        return Gamma.logGamma1p(n - 1.0) + FastMath.log(n * (1.0 + n));
    }
    
    private static double logGammaMinusLogGammaSum(final double d, final double d2) {
        if (d < 0.0) {
            throw new NumberIsTooSmallException(d, 0.0, true);
        }
        if (d2 < 10.0) {
            throw new NumberIsTooSmallException(d2, 10.0, true);
        }
        double n;
        double n2;
        if (d <= d2) {
            n = d2 + (d - 0.5);
            n2 = deltaMinusDeltaSum(d, d2);
        }
        else {
            n = d + (d2 - 0.5);
            n2 = deltaMinusDeltaSum(d2, d);
        }
        final double n3 = n * FastMath.log1p(d / d2);
        final double n4 = d * (FastMath.log(d2) - 1.0);
        return (n3 <= n4) ? (n2 - n3 - n4) : (n2 - n4 - n3);
    }
    
    private static double deltaMinusDeltaSum(final double d, final double n) {
        if (d < 0.0 || d > n) {
            throw new OutOfRangeException(d, 0, n);
        }
        if (n < 10.0) {
            throw new NumberIsTooSmallException(n, 10, true);
        }
        final double n2 = d / n;
        final double n3 = n2 / (1.0 + n2);
        final double n4 = 1.0 / (1.0 + n2);
        final double n5 = n4 * n4;
        final double[] array = new double[Beta.DELTA.length];
        array[0] = 1.0;
        for (int i = 1; i < array.length; ++i) {
            array[i] = 1.0 + (n4 + n5 * array[i - 1]);
        }
        final double n6 = 10.0 / n;
        final double n7 = n6 * n6;
        double n8 = Beta.DELTA[Beta.DELTA.length - 1] * array[array.length - 1];
        for (int j = Beta.DELTA.length - 2; j >= 0; --j) {
            n8 = n7 * n8 + Beta.DELTA[j] * array[j];
        }
        return n8 * n3 / n;
    }
    
    private static double sumDeltaMinusDeltaSum(final double d, final double d2) {
        if (d < 10.0) {
            throw new NumberIsTooSmallException(d, 10.0, true);
        }
        if (d2 < 10.0) {
            throw new NumberIsTooSmallException(d2, 10.0, true);
        }
        final double min = FastMath.min(d, d2);
        final double max = FastMath.max(d, d2);
        final double n = 10.0 / min;
        final double n2 = n * n;
        double n3 = Beta.DELTA[Beta.DELTA.length - 1];
        for (int i = Beta.DELTA.length - 2; i >= 0; --i) {
            n3 = n2 * n3 + Beta.DELTA[i];
        }
        return n3 / min + deltaMinusDeltaSum(min, max);
    }
    
    public static double logBeta(final double v, final double v2) {
        if (Double.isNaN(v) || Double.isNaN(v2) || v <= 0.0 || v2 <= 0.0) {
            return Double.NaN;
        }
        final double min = FastMath.min(v, v2);
        final double max = FastMath.max(v, v2);
        if (min >= 10.0) {
            final double sumDeltaMinusDeltaSum = sumDeltaMinusDeltaSum(min, max);
            final double n = min / max;
            final double n2 = -(min - 0.5) * FastMath.log(n / (1.0 + n));
            final double n3 = max * FastMath.log1p(n);
            if (n2 <= n3) {
                return -0.5 * FastMath.log(max) + 0.9189385332046727 + sumDeltaMinusDeltaSum - n2 - n3;
            }
            return -0.5 * FastMath.log(max) + 0.9189385332046727 + sumDeltaMinusDeltaSum - n3 - n2;
        }
        else if (min > 2.0) {
            if (max > 1000.0) {
                final int n4 = (int)FastMath.floor(min - 1.0);
                double n5 = 1.0;
                double n6 = min;
                for (int i = 0; i < n4; ++i) {
                    --n6;
                    n5 *= n6 / (1.0 + n6 / max);
                }
                return FastMath.log(n5) - n4 * FastMath.log(max) + (Gamma.logGamma(n6) + logGammaMinusLogGammaSum(n6, max));
            }
            double n7;
            double n8;
            double n9;
            for (n7 = 1.0, n8 = min; n8 > 2.0; --n8, n9 = n8 / max, n7 *= n9 / (1.0 + n9)) {}
            if (max < 10.0) {
                double n10;
                double n11;
                for (n10 = 1.0, n11 = max; n11 > 2.0; --n11, n10 *= n11 / (n8 + n11)) {}
                return FastMath.log(n7) + FastMath.log(n10) + (Gamma.logGamma(n8) + (Gamma.logGamma(n11) - logGammaSum(n8, n11)));
            }
            return FastMath.log(n7) + Gamma.logGamma(n8) + logGammaMinusLogGammaSum(n8, max);
        }
        else if (min >= 1.0) {
            if (max <= 2.0) {
                return Gamma.logGamma(min) + Gamma.logGamma(max) - logGammaSum(min, max);
            }
            if (max < 10.0) {
                double n12;
                double n13;
                for (n12 = 1.0, n13 = max; n13 > 2.0; --n13, n12 *= n13 / (min + n13)) {}
                return FastMath.log(n12) + (Gamma.logGamma(min) + (Gamma.logGamma(n13) - logGammaSum(min, n13)));
            }
            return Gamma.logGamma(min) + logGammaMinusLogGammaSum(min, max);
        }
        else {
            if (max >= 10.0) {
                return Gamma.logGamma(min) + logGammaMinusLogGammaSum(min, max);
            }
            return FastMath.log(Gamma.gamma(min) * Gamma.gamma(max) / Gamma.gamma(min + max));
        }
    }
    
    static {
        DELTA = new double[] { 0.08333333333333333, -2.777777777777778E-5, 7.936507936507937E-8, -5.952380952380953E-10, 8.417508417508329E-12, -1.917526917518546E-13, 6.410256405103255E-15, -2.955065141253382E-16, 1.7964371635940225E-17, -1.3922896466162779E-18, 1.338028550140209E-19, -1.542460098679661E-20, 1.9770199298095743E-21, -2.3406566479399704E-22, 1.713480149663986E-23 };
    }
}
