// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.special;

import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ia.sh.org.apache.commons.math3.exception.MaxCountExceededException;
import ia.sh.org.apache.commons.math3.util.FastMath;

public class Gamma
{
    public static final double GAMMA = 0.5772156649015329;
    public static final double LANCZOS_G = 4.7421875;
    private static final double DEFAULT_EPSILON = 1.0E-14;
    private static final double[] LANCZOS;
    private static final double HALF_LOG_2_PI;
    private static final double SQRT_TWO_PI = 2.5066282746310007;
    private static final double C_LIMIT = 49.0;
    private static final double S_LIMIT = 1.0E-5;
    private static final double INV_GAMMA1P_M1_A0 = 6.116095104481416E-9;
    private static final double INV_GAMMA1P_M1_A1 = 6.247308301164655E-9;
    private static final double INV_GAMMA1P_M1_B1 = 0.203610414066807;
    private static final double INV_GAMMA1P_M1_B2 = 0.026620534842894922;
    private static final double INV_GAMMA1P_M1_B3 = 4.939449793824468E-4;
    private static final double INV_GAMMA1P_M1_B4 = -8.514194324403149E-6;
    private static final double INV_GAMMA1P_M1_B5 = -6.4304548177935305E-6;
    private static final double INV_GAMMA1P_M1_B6 = 9.926418406727737E-7;
    private static final double INV_GAMMA1P_M1_B7 = -6.077618957228252E-8;
    private static final double INV_GAMMA1P_M1_B8 = 1.9575583661463974E-10;
    private static final double INV_GAMMA1P_M1_P0 = 6.116095104481416E-9;
    private static final double INV_GAMMA1P_M1_P1 = 6.8716741130671986E-9;
    private static final double INV_GAMMA1P_M1_P2 = 6.820161668496171E-10;
    private static final double INV_GAMMA1P_M1_P3 = 4.686843322948848E-11;
    private static final double INV_GAMMA1P_M1_P4 = 1.5728330277104463E-12;
    private static final double INV_GAMMA1P_M1_P5 = -1.2494415722763663E-13;
    private static final double INV_GAMMA1P_M1_P6 = 4.343529937408594E-15;
    private static final double INV_GAMMA1P_M1_Q1 = 0.3056961078365221;
    private static final double INV_GAMMA1P_M1_Q2 = 0.054642130860422966;
    private static final double INV_GAMMA1P_M1_Q3 = 0.004956830093825887;
    private static final double INV_GAMMA1P_M1_Q4 = 2.6923694661863613E-4;
    private static final double INV_GAMMA1P_M1_C = -0.42278433509846713;
    private static final double INV_GAMMA1P_M1_C0 = 0.5772156649015329;
    private static final double INV_GAMMA1P_M1_C1 = -0.6558780715202539;
    private static final double INV_GAMMA1P_M1_C2 = -0.04200263503409524;
    private static final double INV_GAMMA1P_M1_C3 = 0.16653861138229148;
    private static final double INV_GAMMA1P_M1_C4 = -0.04219773455554433;
    private static final double INV_GAMMA1P_M1_C5 = -0.009621971527876973;
    private static final double INV_GAMMA1P_M1_C6 = 0.0072189432466631;
    private static final double INV_GAMMA1P_M1_C7 = -0.0011651675918590652;
    private static final double INV_GAMMA1P_M1_C8 = -2.1524167411495098E-4;
    private static final double INV_GAMMA1P_M1_C9 = 1.280502823881162E-4;
    private static final double INV_GAMMA1P_M1_C10 = -2.013485478078824E-5;
    private static final double INV_GAMMA1P_M1_C11 = -1.2504934821426706E-6;
    private static final double INV_GAMMA1P_M1_C12 = 1.133027231981696E-6;
    private static final double INV_GAMMA1P_M1_C13 = -2.056338416977607E-7;
    
    private Gamma() {
    }
    
    public static double logGamma(final double v) {
        double n;
        if (Double.isNaN(v) || v <= 0.0) {
            n = Double.NaN;
        }
        else {
            if (v < 0.5) {
                return logGamma1p(v) - FastMath.log(v);
            }
            if (v <= 2.5) {
                return logGamma1p(v - 0.5 - 0.5);
            }
            if (v <= 8.0) {
                final int n2 = (int)FastMath.floor(v - 1.5);
                double n3 = 1.0;
                for (int i = 1; i <= n2; ++i) {
                    n3 *= v - i;
                }
                return logGamma1p(v - (n2 + 1)) + FastMath.log(n3);
            }
            final double lanczos = lanczos(v);
            final double n4 = v + 4.7421875 + 0.5;
            n = (v + 0.5) * FastMath.log(n4) - n4 + Gamma.HALF_LOG_2_PI + FastMath.log(lanczos / v);
        }
        return n;
    }
    
    public static double regularizedGammaP(final double n, final double n2) {
        return regularizedGammaP(n, n2, 1.0E-14, Integer.MAX_VALUE);
    }
    
    public static double regularizedGammaP(final double v, final double v2, final double n, final int i) {
        double n2;
        if (Double.isNaN(v) || Double.isNaN(v2) || v <= 0.0 || v2 < 0.0) {
            n2 = Double.NaN;
        }
        else if (v2 == 0.0) {
            n2 = 0.0;
        }
        else if (v2 >= v + 1.0) {
            n2 = 1.0 - regularizedGammaQ(v, v2, n, i);
        }
        else {
            double n3 = 0.0;
            double v3;
            for (double n4 = v3 = 1.0 / v; FastMath.abs(n4 / v3) > n && n3 < i && v3 < Double.POSITIVE_INFINITY; ++n3, n4 *= v2 / (v + n3), v3 += n4) {}
            if (n3 >= i) {
                throw new MaxCountExceededException(i);
            }
            if (Double.isInfinite(v3)) {
                n2 = 1.0;
            }
            else {
                n2 = FastMath.exp(-v2 + v * FastMath.log(v2) - logGamma(v)) * v3;
            }
        }
        return n2;
    }
    
    public static double regularizedGammaQ(final double n, final double n2) {
        return regularizedGammaQ(n, n2, 1.0E-14, Integer.MAX_VALUE);
    }
    
    public static double regularizedGammaQ(final double v, final double v2, final double n, final int n2) {
        double n3;
        if (Double.isNaN(v) || Double.isNaN(v2) || v <= 0.0 || v2 < 0.0) {
            n3 = Double.NaN;
        }
        else if (v2 == 0.0) {
            n3 = 1.0;
        }
        else if (v2 < v + 1.0) {
            n3 = 1.0 - regularizedGammaP(v, v2, n, n2);
        }
        else {
            n3 = FastMath.exp(-v2 + v * FastMath.log(v2) - logGamma(v)) * (1.0 / new Gamma$1(v).evaluate(v2, n, n2));
        }
        return n3;
    }
    
    public static double digamma(final double n) {
        if (Double.isNaN(n) || Double.isInfinite(n)) {
            return n;
        }
        if (n > 0.0 && n <= 1.0E-5) {
            return -0.5772156649015329 - 1.0 / n;
        }
        if (n >= 49.0) {
            final double n2 = 1.0 / (n * n);
            return FastMath.log(n) - 0.5 / n - n2 * (0.08333333333333333 + n2 * (0.008333333333333333 - n2 / 252.0));
        }
        return digamma(n + 1.0) - 1.0 / n;
    }
    
    public static double trigamma(final double n) {
        if (Double.isNaN(n) || Double.isInfinite(n)) {
            return n;
        }
        if (n > 0.0 && n <= 1.0E-5) {
            return 1.0 / (n * n);
        }
        if (n >= 49.0) {
            final double n2 = 1.0 / (n * n);
            return 1.0 / n + n2 / 2.0 + n2 / n * (0.16666666666666666 - n2 * (0.03333333333333333 + n2 / 42.0));
        }
        return trigamma(n + 1.0) + 1.0 / (n * n);
    }
    
    public static double lanczos(final double n) {
        double n2 = 0.0;
        for (int i = Gamma.LANCZOS.length - 1; i > 0; --i) {
            n2 += Gamma.LANCZOS[i] / (n + i);
        }
        return n2 + Gamma.LANCZOS[0];
    }
    
    public static double invGamma1pm1(final double n) {
        if (n < -0.5) {
            throw new NumberIsTooSmallException(n, -0.5, true);
        }
        if (n > 1.5) {
            throw new NumberIsTooLargeException(n, 1.5, true);
        }
        final double n2 = (n <= 0.5) ? n : (n - 0.5 - 0.5);
        double n4;
        if (n2 < 0.0) {
            final double n3 = -0.42278433509846713 + n2 * (-0.6558780715202539 + n2 * (-0.04200263503409524 + n2 * (0.16653861138229148 + n2 * (-0.04219773455554433 + n2 * (-0.009621971527876973 + n2 * (0.0072189432466631 + n2 * (-0.0011651675918590652 + n2 * (-2.1524167411495098E-4 + n2 * (1.280502823881162E-4 + n2 * (-2.013485478078824E-5 + n2 * (-1.2504934821426706E-6 + n2 * (1.133027231981696E-6 + n2 * (-2.056338416977607E-7 + n2 * ((6.116095104481416E-9 + n2 * 6.247308301164655E-9) / (1.0 + n2 * (0.203610414066807 + n2 * (0.026620534842894922 + n2 * (4.939449793824468E-4 + n2 * (-8.514194324403149E-6 + n2 * (-6.4304548177935305E-6 + n2 * (9.926418406727737E-7 + n2 * (-6.077618957228252E-8 + n2 * 1.9575583661463974E-10))))))))))))))))))))));
            if (n > 0.5) {
                n4 = n2 * n3 / n;
            }
            else {
                n4 = n * (n3 + 0.5 + 0.5);
            }
        }
        else {
            final double n5 = 0.5772156649015329 + n2 * (-0.6558780715202539 + n2 * (-0.04200263503409524 + n2 * (0.16653861138229148 + n2 * (-0.04219773455554433 + n2 * (-0.009621971527876973 + n2 * (0.0072189432466631 + n2 * (-0.0011651675918590652 + n2 * (-2.1524167411495098E-4 + n2 * (1.280502823881162E-4 + n2 * (-2.013485478078824E-5 + n2 * (-1.2504934821426706E-6 + n2 * (1.133027231981696E-6 + n2 * (-2.056338416977607E-7 + (6.116095104481416E-9 + n2 * (6.8716741130671986E-9 + n2 * (6.820161668496171E-10 + n2 * (4.686843322948848E-11 + n2 * (1.5728330277104463E-12 + n2 * (-1.2494415722763663E-13 + n2 * 4.343529937408594E-15)))))) / (1.0 + n2 * (0.3056961078365221 + n2 * (0.054642130860422966 + n2 * (0.004956830093825887 + n2 * 2.6923694661863613E-4)))) * n2)))))))))))));
            if (n > 0.5) {
                n4 = n2 / n * (n5 - 0.5 - 0.5);
            }
            else {
                n4 = n * n5;
            }
        }
        return n4;
    }
    
    public static double logGamma1p(final double n) {
        if (n < -0.5) {
            throw new NumberIsTooSmallException(n, -0.5, true);
        }
        if (n > 1.5) {
            throw new NumberIsTooLargeException(n, 1.5, true);
        }
        return -FastMath.log1p(invGamma1pm1(n));
    }
    
    public static double gamma(final double n) {
        if (n == FastMath.rint(n) && n <= 0.0) {
            return Double.NaN;
        }
        final double abs = FastMath.abs(n);
        double n4;
        if (abs <= 20.0) {
            if (n >= 1.0) {
                double n2;
                double n3;
                for (n2 = 1.0, n3 = n; n3 > 2.5; --n3, n2 *= n3) {}
                n4 = n2 / (1.0 + invGamma1pm1(n3 - 1.0));
            }
            else {
                double n5;
                double n6;
                for (n5 = n, n6 = n; n6 < -0.5; ++n6, n5 *= n6) {}
                n4 = 1.0 / (n5 * (1.0 + invGamma1pm1(n6)));
            }
        }
        else {
            final double n7 = abs + 4.7421875 + 0.5;
            final double n8 = 2.5066282746310007 / abs * FastMath.pow(n7, abs + 0.5) * FastMath.exp(-n7) * lanczos(abs);
            if (n > 0.0) {
                n4 = n8;
            }
            else {
                n4 = -3.141592653589793 / (n * FastMath.sin(3.141592653589793 * n) * n8);
            }
        }
        return n4;
    }
    
    static {
        LANCZOS = new double[] { 0.9999999999999971, 57.15623566586292, -59.59796035547549, 14.136097974741746, -0.4919138160976202, 3.399464998481189E-5, 4.652362892704858E-5, -9.837447530487956E-5, 1.580887032249125E-4, -2.1026444172410488E-4, 2.1743961811521265E-4, -1.643181065367639E-4, 8.441822398385275E-5, -2.6190838401581408E-5, 3.6899182659531625E-6 };
        HALF_LOG_2_PI = 0.5 * FastMath.log(6.283185307179586);
    }
}
