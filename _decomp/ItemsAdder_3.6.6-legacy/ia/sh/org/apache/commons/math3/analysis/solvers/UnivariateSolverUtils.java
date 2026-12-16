// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.analysis.solvers;

import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.NoBracketingException;
import ia.sh.org.apache.commons.math3.util.FastMath;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NullArgumentException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.analysis.UnivariateFunction;

public class UnivariateSolverUtils
{
    private UnivariateSolverUtils() {
    }
    
    public static double solve(final UnivariateFunction univariateFunction, final double n, final double n2) {
        if (univariateFunction == null) {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        }
        return new BrentSolver().solve(Integer.MAX_VALUE, univariateFunction, n, n2);
    }
    
    public static double solve(final UnivariateFunction univariateFunction, final double n, final double n2, final double n3) {
        if (univariateFunction == null) {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        }
        return new BrentSolver(n3).solve(Integer.MAX_VALUE, univariateFunction, n, n2);
    }
    
    public static double forceSide(final int i, final UnivariateFunction univariateFunction, final BracketedUnivariateSolver<UnivariateFunction> bracketedUnivariateSolver, final double d, final double d2, final double d3, final AllowedSolution allowedSolution) {
        if (allowedSolution == AllowedSolution.ANY_SIDE) {
            return d;
        }
        final double max = FastMath.max(bracketedUnivariateSolver.getAbsoluteAccuracy(), FastMath.abs(d * bracketedUnivariateSolver.getRelativeAccuracy()));
        double n = FastMath.max(d2, d - max);
        double n2 = univariateFunction.value(n);
        double n3 = FastMath.min(d3, d + max);
        double n4 = univariateFunction.value(n3);
        int j = i - 2;
        while (j > 0) {
            if ((n2 >= 0.0 && n4 <= 0.0) || (n2 <= 0.0 && n4 >= 0.0)) {
                return bracketedUnivariateSolver.solve(j, univariateFunction, n, n3, d, allowedSolution);
            }
            boolean b = false;
            boolean b2 = false;
            if (n2 < n4) {
                if (n2 >= 0.0) {
                    b = true;
                }
                else {
                    b2 = true;
                }
            }
            else if (n2 > n4) {
                if (n2 <= 0.0) {
                    b = true;
                }
                else {
                    b2 = true;
                }
            }
            else {
                b = true;
                b2 = true;
            }
            if (b) {
                n = FastMath.max(d2, n - max);
                n2 = univariateFunction.value(n);
                --j;
            }
            if (!b2) {
                continue;
            }
            n3 = FastMath.min(d3, n3 + max);
            n4 = univariateFunction.value(n3);
            --j;
        }
        throw new NoBracketingException(LocalizedFormats.FAILED_BRACKETING, n, n3, n2, n4, new Object[] { i - j, i, d, d2, d3 });
    }
    
    public static double[] bracket(final UnivariateFunction univariateFunction, final double n, final double n2, final double n3) {
        return bracket(univariateFunction, n, n2, n3, 1.0, 1.0, Integer.MAX_VALUE);
    }
    
    public static double[] bracket(final UnivariateFunction univariateFunction, final double n, final double n2, final double n3, final int n4) {
        return bracket(univariateFunction, n, n2, n3, 1.0, 1.0, n4);
    }
    
    public static double[] bracket(final UnivariateFunction univariateFunction, final double n, final double n2, final double n3, final double d, final double n4, final int i) {
        if (univariateFunction == null) {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        }
        if (d <= 0.0) {
            throw new NotStrictlyPositiveException(d);
        }
        if (i <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.INVALID_MAX_ITERATIONS, i);
        }
        verifySequence(n2, n, n3);
        double max = n;
        double min = n;
        double value = Double.NaN;
        double value2 = Double.NaN;
        double n5 = 0.0;
        for (int n6 = 0; n6 < i && (max > n2 || min < n3); ++n6) {
            final double n7 = max;
            final double n8 = value;
            final double n9 = min;
            final double n10 = value2;
            n5 = n4 * n5 + d;
            max = FastMath.max(n - n5, n2);
            min = FastMath.min(n + n5, n3);
            value = univariateFunction.value(max);
            value2 = univariateFunction.value(min);
            if (n6 == 0) {
                if (value * value2 <= 0.0) {
                    return new double[] { max, min };
                }
            }
            else {
                if (value * n8 <= 0.0) {
                    return new double[] { max, n7 };
                }
                if (value2 * n10 <= 0.0) {
                    return new double[] { n9, min };
                }
            }
        }
        throw new NoBracketingException(max, min, value, value2);
    }
    
    public static double midpoint(final double n, final double n2) {
        return (n + n2) * 0.5;
    }
    
    public static boolean isBracketing(final UnivariateFunction univariateFunction, final double n, final double n2) {
        if (univariateFunction == null) {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        }
        final double value = univariateFunction.value(n);
        final double value2 = univariateFunction.value(n2);
        return (value >= 0.0 && value2 <= 0.0) || (value <= 0.0 && value2 >= 0.0);
    }
    
    public static boolean isSequence(final double n, final double n2, final double n3) {
        return n < n2 && n2 < n3;
    }
    
    public static void verifyInterval(final double d, final double d2) {
        if (d >= d2) {
            throw new NumberIsTooLargeException(LocalizedFormats.ENDPOINTS_NOT_AN_INTERVAL, d, d2, false);
        }
    }
    
    public static void verifySequence(final double n, final double n2, final double n3) {
        verifyInterval(n, n2);
        verifyInterval(n2, n3);
    }
    
    public static void verifyBracketing(final UnivariateFunction univariateFunction, final double n, final double n2) {
        if (univariateFunction == null) {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        }
        verifyInterval(n, n2);
        if (!isBracketing(univariateFunction, n, n2)) {
            throw new NoBracketingException(n, n2, univariateFunction.value(n), univariateFunction.value(n2));
        }
    }
}
