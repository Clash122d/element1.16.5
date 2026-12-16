// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.distribution;

import ia.sh.org.apache.commons.math3.special.Gamma;
import ia.sh.org.apache.commons.math3.util.FastMath;

final class SaddlePointExpansion
{
    private static final double HALF_LOG_2_PI;
    private static final double[] EXACT_STIRLING_ERRORS;
    
    private SaddlePointExpansion() {
    }
    
    static double getStirlingError(final double n) {
        double n3;
        if (n < 15.0) {
            final double n2 = 2.0 * n;
            if (FastMath.floor(n2) == n2) {
                n3 = SaddlePointExpansion.EXACT_STIRLING_ERRORS[(int)n2];
            }
            else {
                n3 = Gamma.logGamma(n + 1.0) - (n + 0.5) * FastMath.log(n) + n - SaddlePointExpansion.HALF_LOG_2_PI;
            }
        }
        else {
            final double n4 = n * n;
            n3 = (0.08333333333333333 - (0.002777777777777778 - (7.936507936507937E-4 - (5.952380952380953E-4 - 8.417508417508417E-4 / n4) / n4) / n4) / n4) / n;
        }
        return n3;
    }
    
    static double getDeviancePart(final double n, final double n2) {
        double n10;
        if (FastMath.abs(n - n2) < 0.1 * (n + n2)) {
            final double n3 = n - n2;
            final double n4 = n3 / (n + n2);
            double n5 = n4 * n3;
            double n6 = Double.NaN;
            double n7 = 2.0 * n * n4;
            final double n8 = n4 * n4;
            for (int n9 = 1; n5 != n6; n6 = n5, n7 *= n8, n5 = n6 + n7 / (n9 * 2 + 1), ++n9) {}
            n10 = n5;
        }
        else {
            n10 = n * FastMath.log(n / n2) + n2 - n;
        }
        return n10;
    }
    
    static double logBinomialProbability(final int n, final int n2, final double n3, final double n4) {
        double n5;
        if (n == 0) {
            if (n3 < 0.1) {
                n5 = -getDeviancePart(n2, n2 * n4) - n2 * n3;
            }
            else {
                n5 = n2 * FastMath.log(n4);
            }
        }
        else if (n == n2) {
            if (n4 < 0.1) {
                n5 = -getDeviancePart(n2, n2 * n3) - n2 * n4;
            }
            else {
                n5 = n2 * FastMath.log(n3);
            }
        }
        else {
            n5 = -0.5 * FastMath.log(6.283185307179586 * n * (n2 - n) / n2) + (getStirlingError(n2) - getStirlingError(n) - getStirlingError(n2 - n) - getDeviancePart(n, n2 * n3) - getDeviancePart(n2 - n, n2 * n4));
        }
        return n5;
    }
    
    static {
        HALF_LOG_2_PI = 0.5 * FastMath.log(6.283185307179586);
        EXACT_STIRLING_ERRORS = new double[] { 0.0, 0.15342640972002736, 0.08106146679532726, 0.05481412105191765, 0.0413406959554093, 0.03316287351993629, 0.02767792568499834, 0.023746163656297496, 0.020790672103765093, 0.018488450532673187, 0.016644691189821193, 0.015134973221917378, 0.013876128823070748, 0.012810465242920227, 0.01189670994589177, 0.011104559758206917, 0.010411265261972096, 0.009799416126158804, 0.009255462182712733, 0.008768700134139386, 0.00833056343336287, 0.00793411456431402, 0.007573675487951841, 0.007244554301320383, 0.00694284010720953, 0.006665247032707682, 0.006408994188004207, 0.006171712263039458, 0.0059513701127588475, 0.0057462165130101155, 0.005554733551962801 };
    }
}
