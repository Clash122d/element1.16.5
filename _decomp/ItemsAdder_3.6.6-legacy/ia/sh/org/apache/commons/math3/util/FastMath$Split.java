// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

class FastMath$Split
{
    public static final FastMath$Split NAN;
    public static final FastMath$Split POSITIVE_INFINITY;
    public static final FastMath$Split NEGATIVE_INFINITY;
    private final double full;
    private final double high;
    private final double low;
    
    FastMath$Split(final double full) {
        this.full = full;
        this.high = Double.longBitsToDouble(Double.doubleToRawLongBits(full) & 0xFFFFFFFFF8000000L);
        this.low = full - this.high;
    }
    
    FastMath$Split(final double n, final double n2) {
        this((n == 0.0) ? ((n2 == 0.0 && Double.doubleToRawLongBits(n) == Long.MIN_VALUE) ? -0.0 : n2) : (n + n2), n, n2);
    }
    
    FastMath$Split(final double full, final double high, final double low) {
        this.full = full;
        this.high = high;
        this.low = low;
    }
    
    public FastMath$Split multiply(final FastMath$Split fastMath$Split) {
        final FastMath$Split fastMath$Split2 = new FastMath$Split(this.full * fastMath$Split.full);
        return new FastMath$Split(fastMath$Split2.high, fastMath$Split2.low + (this.low * fastMath$Split.low - (fastMath$Split2.full - this.high * fastMath$Split.high - this.low * fastMath$Split.high - this.high * fastMath$Split.low)));
    }
    
    public FastMath$Split reciprocal() {
        final FastMath$Split fastMath$Split = new FastMath$Split(1.0 / this.full);
        final FastMath$Split multiply = this.multiply(fastMath$Split);
        final double v = multiply.high - 1.0 + multiply.low;
        return Double.isNaN(v) ? fastMath$Split : new FastMath$Split(fastMath$Split.high, fastMath$Split.low - v / this.full);
    }
    
    private FastMath$Split pow(final long n) {
        FastMath$Split multiply = new FastMath$Split(1.0);
        FastMath$Split multiply2 = new FastMath$Split(this.full, this.high, this.low);
        for (long n2 = n; n2 != 0L; n2 >>>= 1) {
            if ((n2 & 0x1L) != 0x0L) {
                multiply = multiply.multiply(multiply2);
            }
            multiply2 = multiply2.multiply(multiply2);
        }
        if (!Double.isNaN(multiply.full)) {
            return multiply;
        }
        if (Double.isNaN(this.full)) {
            return FastMath$Split.NAN;
        }
        if (FastMath.abs(this.full) < 1.0) {
            return new FastMath$Split(FastMath.copySign(0.0, this.full), 0.0);
        }
        if (this.full < 0.0 && (n & 0x1L) == 0x1L) {
            return FastMath$Split.NEGATIVE_INFINITY;
        }
        return FastMath$Split.POSITIVE_INFINITY;
    }
    
    static {
        NAN = new FastMath$Split(Double.NaN, 0.0);
        POSITIVE_INFINITY = new FastMath$Split(Double.POSITIVE_INFINITY, 0.0);
        NEGATIVE_INFINITY = new FastMath$Split(Double.NEGATIVE_INFINITY, 0.0);
    }
}
