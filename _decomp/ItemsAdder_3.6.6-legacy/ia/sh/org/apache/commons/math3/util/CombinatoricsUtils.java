// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Iterator;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooLargeException;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import java.util.concurrent.atomic.AtomicReference;

public final class CombinatoricsUtils
{
    static final long[] FACTORIALS;
    static final AtomicReference<long[][]> STIRLING_S2;
    
    private CombinatoricsUtils() {
    }
    
    public static long binomialCoefficient(final int n, final int n2) {
        checkBinomial(n, n2);
        if (n == n2 || n2 == 0) {
            return 1L;
        }
        if (n2 == 1 || n2 == n - 1) {
            return n;
        }
        if (n2 > n / 2) {
            return binomialCoefficient(n, n - n2);
        }
        long mulAndCheck = 1L;
        if (n <= 61) {
            int n3 = n - n2 + 1;
            for (int i = 1; i <= n2; ++i) {
                mulAndCheck = mulAndCheck * n3 / i;
                ++n3;
            }
        }
        else if (n <= 66) {
            int n4 = n - n2 + 1;
            for (int j = 1; j <= n2; ++j) {
                final long n5 = ArithmeticUtils.gcd(n4, j);
                mulAndCheck = mulAndCheck / (j / n5) * (n4 / n5);
                ++n4;
            }
        }
        else {
            int n6 = n - n2 + 1;
            for (int k = 1; k <= n2; ++k) {
                final long n7 = ArithmeticUtils.gcd(n6, k);
                mulAndCheck = ArithmeticUtils.mulAndCheck(mulAndCheck / (k / n7), n6 / n7);
                ++n6;
            }
        }
        return mulAndCheck;
    }
    
    public static double binomialCoefficientDouble(final int n, final int n2) {
        checkBinomial(n, n2);
        if (n == n2 || n2 == 0) {
            return 1.0;
        }
        if (n2 == 1 || n2 == n - 1) {
            return n;
        }
        if (n2 > n / 2) {
            return binomialCoefficientDouble(n, n - n2);
        }
        if (n < 67) {
            return (double)binomialCoefficient(n, n2);
        }
        double n3 = 1.0;
        for (int i = 1; i <= n2; ++i) {
            n3 *= (n - n2 + i) / (double)i;
        }
        return FastMath.floor(n3 + 0.5);
    }
    
    public static double binomialCoefficientLog(final int n, final int n2) {
        checkBinomial(n, n2);
        if (n == n2 || n2 == 0) {
            return 0.0;
        }
        if (n2 == 1 || n2 == n - 1) {
            return FastMath.log(n);
        }
        if (n < 67) {
            return FastMath.log((double)binomialCoefficient(n, n2));
        }
        if (n < 1030) {
            return FastMath.log(binomialCoefficientDouble(n, n2));
        }
        if (n2 > n / 2) {
            return binomialCoefficientLog(n, n - n2);
        }
        double n3 = 0.0;
        for (int i = n - n2 + 1; i <= n; ++i) {
            n3 += FastMath.log(i);
        }
        for (int j = 2; j <= n2; ++j) {
            n3 -= FastMath.log(j);
        }
        return n3;
    }
    
    public static long factorial(final int i) {
        if (i < 0) {
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, i);
        }
        if (i > 20) {
            throw new MathArithmeticException();
        }
        return CombinatoricsUtils.FACTORIALS[i];
    }
    
    public static double factorialDouble(final int i) {
        if (i < 0) {
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, i);
        }
        if (i < 21) {
            return (double)CombinatoricsUtils.FACTORIALS[i];
        }
        return FastMath.floor(FastMath.exp(factorialLog(i)) + 0.5);
    }
    
    public static double factorialLog(final int i) {
        if (i < 0) {
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, i);
        }
        if (i < 21) {
            return FastMath.log((double)CombinatoricsUtils.FACTORIALS[i]);
        }
        double n = 0.0;
        for (int j = 2; j <= i; ++j) {
            n += FastMath.log(j);
        }
        return n;
    }
    
    public static long stirlingS2(final int n, final int n2) {
        if (n2 < 0) {
            throw new NotPositiveException(n2);
        }
        if (n2 > n) {
            throw new NumberIsTooLargeException(n2, n, true);
        }
        long[][] newValue = CombinatoricsUtils.STIRLING_S2.get();
        if (newValue == null) {
            newValue = new long[26][];
            newValue[0] = new long[] { 1L };
            for (int i = 1; i < newValue.length; ++i) {
                (newValue[i] = new long[i + 1])[0] = 0L;
                newValue[i][1] = 1L;
                newValue[i][i] = 1L;
                for (int j = 2; j < i; ++j) {
                    newValue[i][j] = j * newValue[i - 1][j] + newValue[i - 1][j - 1];
                }
            }
            CombinatoricsUtils.STIRLING_S2.compareAndSet(null, newValue);
        }
        if (n < newValue.length) {
            return newValue[n][n2];
        }
        if (n2 == 0) {
            return 0L;
        }
        if (n2 == 1 || n2 == n) {
            return 1L;
        }
        if (n2 == 2) {
            return (1L << n - 1) - 1L;
        }
        if (n2 == n - 1) {
            return binomialCoefficient(n, 2);
        }
        long n3 = 0L;
        long n4 = ((n2 & 0x1) == 0x0) ? 1L : -1L;
        for (int k = 1; k <= n2; ++k) {
            n4 = -n4;
            n3 += n4 * binomialCoefficient(n2, k) * ArithmeticUtils.pow(k, n);
            if (n3 < 0L) {
                throw new MathArithmeticException(LocalizedFormats.ARGUMENT_OUTSIDE_DOMAIN, new Object[] { n, 0, newValue.length - 1 });
            }
        }
        return n3 / factorial(n2);
    }
    
    public static Iterator<int[]> combinationsIterator(final int n, final int n2) {
        return new Combinations(n, n2).iterator();
    }
    
    public static void checkBinomial(final int n, final int i) {
        if (n < i) {
            throw new NumberIsTooLargeException(LocalizedFormats.BINOMIAL_INVALID_PARAMETERS_ORDER, i, n, true);
        }
        if (n < 0) {
            throw new NotPositiveException(LocalizedFormats.BINOMIAL_NEGATIVE_PARAMETER, n);
        }
    }
    
    static {
        FACTORIALS = new long[] { 1L, 1L, 2L, 6L, 24L, 120L, 720L, 5040L, 40320L, 362880L, 3628800L, 39916800L, 479001600L, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L };
        STIRLING_S2 = new AtomicReference<long[][]>(null);
    }
}
