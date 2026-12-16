// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import java.math.BigDecimal;

public class Precision
{
    public static final double EPSILON;
    public static final double SAFE_MIN;
    private static final long EXPONENT_OFFSET = 1023L;
    private static final long SGN_MASK = Long.MIN_VALUE;
    private static final int SGN_MASK_FLOAT = Integer.MIN_VALUE;
    private static final double POSITIVE_ZERO = 0.0;
    private static final long POSITIVE_ZERO_DOUBLE_BITS;
    private static final long NEGATIVE_ZERO_DOUBLE_BITS;
    private static final int POSITIVE_ZERO_FLOAT_BITS;
    private static final int NEGATIVE_ZERO_FLOAT_BITS;
    
    private Precision() {
    }
    
    public static int compareTo(final double n, final double n2, final double n3) {
        if (equals(n, n2, n3)) {
            return 0;
        }
        if (n < n2) {
            return -1;
        }
        return 1;
    }
    
    public static int compareTo(final double n, final double n2, final int n3) {
        if (equals(n, n2, n3)) {
            return 0;
        }
        if (n < n2) {
            return -1;
        }
        return 1;
    }
    
    public static boolean equals(final float n, final float n2) {
        return equals(n, n2, 1);
    }
    
    public static boolean equalsIncludingNaN(final float n, final float n2) {
        return (n != n || n2 != n2) ? (!(n != n ^ n2 != n2)) : equals(n, n2, 1);
    }
    
    public static boolean equals(final float n, final float n2, final float n3) {
        return equals(n, n2, 1) || FastMath.abs(n2 - n) <= n3;
    }
    
    public static boolean equalsIncludingNaN(final float n, final float n2, final float n3) {
        return equalsIncludingNaN(n, n2) || FastMath.abs(n2 - n) <= n3;
    }
    
    public static boolean equals(final float v, final float v2, final int n) {
        final int floatToRawIntBits = Float.floatToRawIntBits(v);
        final int floatToRawIntBits2 = Float.floatToRawIntBits(v2);
        boolean b;
        if (((floatToRawIntBits ^ floatToRawIntBits2) & Integer.MIN_VALUE) == 0x0) {
            b = (FastMath.abs(floatToRawIntBits - floatToRawIntBits2) <= n);
        }
        else {
            int n2;
            int n3;
            if (floatToRawIntBits < floatToRawIntBits2) {
                n2 = floatToRawIntBits2 - Precision.POSITIVE_ZERO_FLOAT_BITS;
                n3 = floatToRawIntBits - Precision.NEGATIVE_ZERO_FLOAT_BITS;
            }
            else {
                n2 = floatToRawIntBits - Precision.POSITIVE_ZERO_FLOAT_BITS;
                n3 = floatToRawIntBits2 - Precision.NEGATIVE_ZERO_FLOAT_BITS;
            }
            b = (n2 <= n && n3 <= n - n2);
        }
        return b && !Float.isNaN(v) && !Float.isNaN(v2);
    }
    
    public static boolean equalsIncludingNaN(final float n, final float n2, final int n3) {
        return (n != n || n2 != n2) ? (!(n != n ^ n2 != n2)) : equals(n, n2, n3);
    }
    
    public static boolean equals(final double n, final double n2) {
        return equals(n, n2, 1);
    }
    
    public static boolean equalsIncludingNaN(final double n, final double n2) {
        return (n != n || n2 != n2) ? (!(n != n ^ n2 != n2)) : equals(n, n2, 1);
    }
    
    public static boolean equals(final double n, final double n2, final double n3) {
        return equals(n, n2, 1) || FastMath.abs(n2 - n) <= n3;
    }
    
    public static boolean equalsWithRelativeTolerance(final double n, final double n2, final double n3) {
        return equals(n, n2, 1) || FastMath.abs((n - n2) / FastMath.max(FastMath.abs(n), FastMath.abs(n2))) <= n3;
    }
    
    public static boolean equalsIncludingNaN(final double n, final double n2, final double n3) {
        return equalsIncludingNaN(n, n2) || FastMath.abs(n2 - n) <= n3;
    }
    
    public static boolean equals(final double v, final double v2, final int n) {
        final long doubleToRawLongBits = Double.doubleToRawLongBits(v);
        final long doubleToRawLongBits2 = Double.doubleToRawLongBits(v2);
        boolean b;
        if (((doubleToRawLongBits ^ doubleToRawLongBits2) & Long.MIN_VALUE) == 0x0L) {
            b = (FastMath.abs(doubleToRawLongBits - doubleToRawLongBits2) <= n);
        }
        else {
            long n2;
            long n3;
            if (doubleToRawLongBits < doubleToRawLongBits2) {
                n2 = doubleToRawLongBits2 - Precision.POSITIVE_ZERO_DOUBLE_BITS;
                n3 = doubleToRawLongBits - Precision.NEGATIVE_ZERO_DOUBLE_BITS;
            }
            else {
                n2 = doubleToRawLongBits - Precision.POSITIVE_ZERO_DOUBLE_BITS;
                n3 = doubleToRawLongBits2 - Precision.NEGATIVE_ZERO_DOUBLE_BITS;
            }
            b = (n2 <= n && n3 <= n - n2);
        }
        return b && !Double.isNaN(v) && !Double.isNaN(v2);
    }
    
    public static boolean equalsIncludingNaN(final double n, final double n2, final int n3) {
        return (n != n || n2 != n2) ? (!(n != n ^ n2 != n2)) : equals(n, n2, n3);
    }
    
    public static double round(final double n, final int n2) {
        return round(n, n2, 4);
    }
    
    public static double round(final double n, final int newScale, final int roundingMode) {
        try {
            final double doubleValue = new BigDecimal(Double.toString(n)).setScale(newScale, roundingMode).doubleValue();
            return (doubleValue == 0.0) ? (0.0 * n) : doubleValue;
        }
        catch (final NumberFormatException ex) {
            if (Double.isInfinite(n)) {
                return n;
            }
            return Double.NaN;
        }
    }
    
    public static float round(final float n, final int n2) {
        return round(n, n2, 4);
    }
    
    public static float round(final float n, final int n2, final int n3) {
        final float copySign = FastMath.copySign(1.0f, n);
        final float n4 = (float)FastMath.pow(10.0, n2) * copySign;
        return (float)roundUnscaled(n * n4, copySign, n3) / n4;
    }
    
    private static double roundUnscaled(double n, final double n2, final int i) {
        switch (i) {
            case 2: {
                if (n2 == -1.0) {
                    n = FastMath.floor(FastMath.nextAfter(n, Double.NEGATIVE_INFINITY));
                    break;
                }
                n = FastMath.ceil(FastMath.nextAfter(n, Double.POSITIVE_INFINITY));
                break;
            }
            case 1: {
                n = FastMath.floor(FastMath.nextAfter(n, Double.NEGATIVE_INFINITY));
                break;
            }
            case 3: {
                if (n2 == -1.0) {
                    n = FastMath.ceil(FastMath.nextAfter(n, Double.POSITIVE_INFINITY));
                    break;
                }
                n = FastMath.floor(FastMath.nextAfter(n, Double.NEGATIVE_INFINITY));
                break;
            }
            case 5: {
                n = FastMath.nextAfter(n, Double.NEGATIVE_INFINITY);
                if (n - FastMath.floor(n) > 0.5) {
                    n = FastMath.ceil(n);
                    break;
                }
                n = FastMath.floor(n);
                break;
            }
            case 6: {
                final double n3 = n - FastMath.floor(n);
                if (n3 > 0.5) {
                    n = FastMath.ceil(n);
                    break;
                }
                if (n3 < 0.5) {
                    n = FastMath.floor(n);
                    break;
                }
                if (FastMath.floor(n) / 2.0 == FastMath.floor(FastMath.floor(n) / 2.0)) {
                    n = FastMath.floor(n);
                    break;
                }
                n = FastMath.ceil(n);
                break;
            }
            case 4: {
                n = FastMath.nextAfter(n, Double.POSITIVE_INFINITY);
                if (n - FastMath.floor(n) >= 0.5) {
                    n = FastMath.ceil(n);
                    break;
                }
                n = FastMath.floor(n);
                break;
            }
            case 7: {
                if (n != FastMath.floor(n)) {
                    throw new MathArithmeticException();
                }
                break;
            }
            case 0: {
                if (n != FastMath.floor(n)) {
                    n = FastMath.ceil(FastMath.nextAfter(n, Double.POSITIVE_INFINITY));
                    break;
                }
                break;
            }
            default: {
                throw new MathIllegalArgumentException(LocalizedFormats.INVALID_ROUNDING_METHOD, new Object[] { i, "ROUND_CEILING", 2, "ROUND_DOWN", 1, "ROUND_FLOOR", 3, "ROUND_HALF_DOWN", 5, "ROUND_HALF_EVEN", 6, "ROUND_HALF_UP", 4, "ROUND_UNNECESSARY", 7, "ROUND_UP", 0 });
            }
        }
        return n;
    }
    
    public static double representableDelta(final double n, final double n2) {
        return n + n2 - n;
    }
    
    static {
        POSITIVE_ZERO_DOUBLE_BITS = Double.doubleToRawLongBits(0.0);
        NEGATIVE_ZERO_DOUBLE_BITS = Double.doubleToRawLongBits(-0.0);
        POSITIVE_ZERO_FLOAT_BITS = Float.floatToRawIntBits(0.0f);
        NEGATIVE_ZERO_FLOAT_BITS = Float.floatToRawIntBits(-0.0f);
        EPSILON = Double.longBitsToDouble(4368491638549381120L);
        SAFE_MIN = Double.longBitsToDouble(4503599627370496L);
    }
}
