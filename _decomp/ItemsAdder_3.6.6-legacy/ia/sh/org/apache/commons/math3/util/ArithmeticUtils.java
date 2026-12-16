// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.math.BigInteger;
import ia.sh.org.apache.commons.math3.exception.NotPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public final class ArithmeticUtils
{
    private ArithmeticUtils() {
    }
    
    public static int addAndCheck(final int i, final int j) {
        final long n = i + (long)j;
        if (n < -2147483648L || n > 2147483647L) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { i, j });
        }
        return (int)n;
    }
    
    public static long addAndCheck(final long n, final long n2) {
        return addAndCheck(n, n2, LocalizedFormats.OVERFLOW_IN_ADDITION);
    }
    
    @Deprecated
    public static long binomialCoefficient(final int n, final int n2) {
        return CombinatoricsUtils.binomialCoefficient(n, n2);
    }
    
    @Deprecated
    public static double binomialCoefficientDouble(final int n, final int n2) {
        return CombinatoricsUtils.binomialCoefficientDouble(n, n2);
    }
    
    @Deprecated
    public static double binomialCoefficientLog(final int n, final int n2) {
        return CombinatoricsUtils.binomialCoefficientLog(n, n2);
    }
    
    @Deprecated
    public static long factorial(final int n) {
        return CombinatoricsUtils.factorial(n);
    }
    
    @Deprecated
    public static double factorialDouble(final int n) {
        return CombinatoricsUtils.factorialDouble(n);
    }
    
    @Deprecated
    public static double factorialLog(final int n) {
        return CombinatoricsUtils.factorialLog(n);
    }
    
    public static int gcd(final int i, final int j) {
        int n = i;
        int n2 = j;
        if (n != 0 && n2 != 0) {
            long n3 = n;
            long n4 = n2;
            boolean b = false;
            if (n < 0) {
                if (Integer.MIN_VALUE == n) {
                    b = true;
                }
                else {
                    n = -n;
                }
                n3 = -n3;
            }
            if (n2 < 0) {
                if (Integer.MIN_VALUE == n2) {
                    b = true;
                }
                else {
                    n2 = -n2;
                }
                n4 = -n4;
            }
            if (b) {
                if (n3 == n4) {
                    throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] { i, j });
                }
                final long n5 = n4;
                final long n6 = n3;
                final long n7 = n5 % n3;
                if (n7 == 0L) {
                    if (n6 > 2147483647L) {
                        throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] { i, j });
                    }
                    return (int)n6;
                }
                else {
                    final long n8 = n6;
                    n2 = (int)n7;
                    n = (int)(n8 % n7);
                }
            }
            return gcdPositive(n, n2);
        }
        if (n == Integer.MIN_VALUE || n2 == Integer.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] { i, j });
        }
        return FastMath.abs(n + n2);
    }
    
    private static int gcdPositive(int i, int min) {
        if (i == 0) {
            return min;
        }
        if (min == 0) {
            return i;
        }
        final int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
        i >>= numberOfTrailingZeros;
        final int numberOfTrailingZeros2 = Integer.numberOfTrailingZeros(min);
        min >>= numberOfTrailingZeros2;
        final int min2 = FastMath.min(numberOfTrailingZeros, numberOfTrailingZeros2);
        while (i != min) {
            final int a = i - min;
            min = Math.min(i, min);
            i = Math.abs(a);
            i >>= Integer.numberOfTrailingZeros(i);
        }
        return i << min2;
    }
    
    public static long gcd(final long n, final long n2) {
        long n3 = n;
        long n4 = n2;
        if (n3 == 0L || n4 == 0L) {
            if (n3 == Long.MIN_VALUE || n4 == Long.MIN_VALUE) {
                throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_64_BITS, new Object[] { n, n2 });
            }
            return FastMath.abs(n3) + FastMath.abs(n4);
        }
        else {
            if (n3 > 0L) {
                n3 = -n3;
            }
            if (n4 > 0L) {
                n4 = -n4;
            }
            int n5;
            for (n5 = 0; (n3 & 0x1L) == 0x0L && (n4 & 0x1L) == 0x0L && n5 < 63; n3 /= 2L, n4 /= 2L, ++n5) {}
            if (n5 == 63) {
                throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_64_BITS, new Object[] { n, n2 });
            }
            long n6 = ((n3 & 0x1L) == 0x1L) ? n4 : (-(n3 / 2L));
            while (true) {
                if ((n6 & 0x1L) == 0x0L) {
                    n6 /= 2L;
                }
                else {
                    if (n6 > 0L) {
                        n3 = -n6;
                    }
                    else {
                        n4 = n6;
                    }
                    n6 = (n4 - n3) / 2L;
                    if (n6 == 0L) {
                        break;
                    }
                    continue;
                }
            }
            return -n3 * (1L << n5);
        }
    }
    
    public static int lcm(final int i, final int j) {
        if (i == 0 || j == 0) {
            return 0;
        }
        final int abs = FastMath.abs(mulAndCheck(i / gcd(i, j), j));
        if (abs == Integer.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.LCM_OVERFLOW_32_BITS, new Object[] { i, j });
        }
        return abs;
    }
    
    public static long lcm(final long l, final long i) {
        if (l == 0L || i == 0L) {
            return 0L;
        }
        final long abs = FastMath.abs(mulAndCheck(l / gcd(l, i), i));
        if (abs == Long.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.LCM_OVERFLOW_64_BITS, new Object[] { l, i });
        }
        return abs;
    }
    
    public static int mulAndCheck(final int n, final int n2) {
        final long n3 = n * (long)n2;
        if (n3 < -2147483648L || n3 > 2147483647L) {
            throw new MathArithmeticException();
        }
        return (int)n3;
    }
    
    public static long mulAndCheck(final long n, final long n2) {
        long mulAndCheck;
        if (n > n2) {
            mulAndCheck = mulAndCheck(n2, n);
        }
        else if (n < 0L) {
            if (n2 < 0L) {
                if (n < Long.MAX_VALUE / n2) {
                    throw new MathArithmeticException();
                }
                mulAndCheck = n * n2;
            }
            else if (n2 > 0L) {
                if (Long.MIN_VALUE / n2 > n) {
                    throw new MathArithmeticException();
                }
                mulAndCheck = n * n2;
            }
            else {
                mulAndCheck = 0L;
            }
        }
        else if (n > 0L) {
            if (n > Long.MAX_VALUE / n2) {
                throw new MathArithmeticException();
            }
            mulAndCheck = n * n2;
        }
        else {
            mulAndCheck = 0L;
        }
        return mulAndCheck;
    }
    
    public static int subAndCheck(final int i, final int j) {
        final long n = i - (long)j;
        if (n < -2147483648L || n > 2147483647L) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] { i, j });
        }
        return (int)n;
    }
    
    public static long subAndCheck(final long l, final long n) {
        long addAndCheck;
        if (n == Long.MIN_VALUE) {
            if (l >= 0L) {
                throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] { l, -n });
            }
            addAndCheck = l - n;
        }
        else {
            addAndCheck = addAndCheck(l, -n, LocalizedFormats.OVERFLOW_IN_ADDITION);
        }
        return addAndCheck;
    }
    
    public static int pow(final int i, final int n) {
        if (n < 0) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, n);
        }
        try {
            int n2 = n;
            int mulAndCheck = 1;
            int mulAndCheck2 = i;
            while (true) {
                if ((n2 & 0x1) != 0x0) {
                    mulAndCheck = mulAndCheck(mulAndCheck, mulAndCheck2);
                }
                n2 >>= 1;
                if (n2 == 0) {
                    break;
                }
                mulAndCheck2 = mulAndCheck(mulAndCheck2, mulAndCheck2);
            }
            return mulAndCheck;
        }
        catch (final MathArithmeticException ex) {
            ex.getContext().addMessage(LocalizedFormats.OVERFLOW, new Object[0]);
            ex.getContext().addMessage(LocalizedFormats.BASE, i);
            ex.getContext().addMessage(LocalizedFormats.EXPONENT, n);
            throw ex;
        }
    }
    
    @Deprecated
    public static int pow(final int n, long l) {
        if (l < 0L) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, l);
        }
        int n2 = 1;
        int n3 = n;
        while (l != 0L) {
            if ((l & 0x1L) != 0x0L) {
                n2 *= n3;
            }
            n3 *= n3;
            l >>= 1;
        }
        return n2;
    }
    
    public static long pow(final long l, final int n) {
        if (n < 0) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, n);
        }
        try {
            int n2 = n;
            long mulAndCheck = 1L;
            long mulAndCheck2 = l;
            while (true) {
                if ((n2 & 0x1) != 0x0) {
                    mulAndCheck = mulAndCheck(mulAndCheck, mulAndCheck2);
                }
                n2 >>= 1;
                if (n2 == 0) {
                    break;
                }
                mulAndCheck2 = mulAndCheck(mulAndCheck2, mulAndCheck2);
            }
            return mulAndCheck;
        }
        catch (final MathArithmeticException ex) {
            ex.getContext().addMessage(LocalizedFormats.OVERFLOW, new Object[0]);
            ex.getContext().addMessage(LocalizedFormats.BASE, l);
            ex.getContext().addMessage(LocalizedFormats.EXPONENT, n);
            throw ex;
        }
    }
    
    @Deprecated
    public static long pow(final long n, long l) {
        if (l < 0L) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, l);
        }
        long n2 = 1L;
        long n3 = n;
        while (l != 0L) {
            if ((l & 0x1L) != 0x0L) {
                n2 *= n3;
            }
            n3 *= n3;
            l >>= 1;
        }
        return n2;
    }
    
    public static BigInteger pow(final BigInteger bigInteger, final int n) {
        if (n < 0) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, n);
        }
        return bigInteger.pow(n);
    }
    
    public static BigInteger pow(final BigInteger bigInteger, long l) {
        if (l < 0L) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, l);
        }
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger multiply = bigInteger;
        while (l != 0L) {
            if ((l & 0x1L) != 0x0L) {
                bigInteger2 = bigInteger2.multiply(multiply);
            }
            multiply = multiply.multiply(multiply);
            l >>= 1;
        }
        return bigInteger2;
    }
    
    public static BigInteger pow(final BigInteger bigInteger, BigInteger shiftRight) {
        if (shiftRight.compareTo(BigInteger.ZERO) < 0) {
            throw new NotPositiveException(LocalizedFormats.EXPONENT, shiftRight);
        }
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger multiply = bigInteger;
        while (!BigInteger.ZERO.equals(shiftRight)) {
            if (shiftRight.testBit(0)) {
                bigInteger2 = bigInteger2.multiply(multiply);
            }
            multiply = multiply.multiply(multiply);
            shiftRight = shiftRight.shiftRight(1);
        }
        return bigInteger2;
    }
    
    @Deprecated
    public static long stirlingS2(final int n, final int n2) {
        return CombinatoricsUtils.stirlingS2(n, n2);
    }
    
    private static long addAndCheck(final long l, final long i, final Localizable localizable) {
        final long n = l + i;
        if (!((l ^ i) < 0L | (l ^ n) >= 0L)) {
            throw new MathArithmeticException(localizable, new Object[] { l, i });
        }
        return n;
    }
    
    public static boolean isPowerOfTwo(final long n) {
        return n > 0L && (n & n - 1L) == 0x0L;
    }
}
