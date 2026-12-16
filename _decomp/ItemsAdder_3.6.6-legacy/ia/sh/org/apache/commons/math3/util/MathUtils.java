// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.NullArgumentException;
import ia.sh.org.apache.commons.math3.exception.NotFiniteNumberException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathArithmeticException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.RealFieldElement;
import java.util.Arrays;

public final class MathUtils
{
    public static final double TWO_PI = 6.283185307179586;
    public static final double PI_SQUARED = 9.869604401089358;
    
    private MathUtils() {
    }
    
    public static int hash(final double value) {
        return new Double(value).hashCode();
    }
    
    public static boolean equals(final double value, final double value2) {
        return new Double(value).equals(new Double(value2));
    }
    
    public static int hash(final double[] a) {
        return Arrays.hashCode(a);
    }
    
    public static double normalizeAngle(final double n, final double n2) {
        return n - 6.283185307179586 * FastMath.floor((n + 3.141592653589793 - n2) / 6.283185307179586);
    }
    
    public static <T extends RealFieldElement<T>> T max(final T t, final T t2) {
        return (t.subtract(t2).getReal() >= 0.0) ? t : t2;
    }
    
    public static <T extends RealFieldElement<T>> T min(final T t, final T t2) {
        return (t.subtract(t2).getReal() >= 0.0) ? t2 : t;
    }
    
    public static double reduce(final double n, final double n2, final double n3) {
        final double abs = FastMath.abs(n2);
        return n - abs * FastMath.floor((n - n3) / abs) - n3;
    }
    
    public static byte copySign(final byte b, final byte b2) {
        if ((b >= 0 && b2 >= 0) || (b < 0 && b2 < 0)) {
            return b;
        }
        if (b2 >= 0 && b == -128) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return (byte)(-b);
    }
    
    public static short copySign(final short n, final short n2) {
        if ((n >= 0 && n2 >= 0) || (n < 0 && n2 < 0)) {
            return n;
        }
        if (n2 >= 0 && n == -32768) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return (short)(-n);
    }
    
    public static int copySign(final int n, final int n2) {
        if ((n >= 0 && n2 >= 0) || (n < 0 && n2 < 0)) {
            return n;
        }
        if (n2 >= 0 && n == Integer.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return -n;
    }
    
    public static long copySign(final long n, final long n2) {
        if ((n >= 0L && n2 >= 0L) || (n < 0L && n2 < 0L)) {
            return n;
        }
        if (n2 >= 0L && n == Long.MIN_VALUE) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return -n;
    }
    
    public static void checkFinite(final double d) {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw new NotFiniteNumberException(d, new Object[0]);
        }
    }
    
    public static void checkFinite(final double[] array) {
        for (int i = 0; i < array.length; ++i) {
            final double d = array[i];
            if (Double.isInfinite(d) || Double.isNaN(d)) {
                throw new NotFiniteNumberException(LocalizedFormats.ARRAY_ELEMENT, d, new Object[] { i });
            }
        }
    }
    
    public static void checkNotNull(final Object o, final Localizable localizable, final Object... array) {
        if (o == null) {
            throw new NullArgumentException(localizable, array);
        }
    }
    
    public static void checkNotNull(final Object o) {
        if (o == null) {
            throw new NullArgumentException();
        }
    }
}
