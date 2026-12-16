// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

public final class Rational extends Number implements Comparable<Rational>
{
    static final Rational ZERO;
    static final Rational NaN;
    private final long numerator;
    private final long denominator;
    
    private Rational() {
        this.numerator = 0L;
        this.denominator = 0L;
    }
    
    public Rational(final long n) {
        this(n, 1L);
    }
    
    public Rational(final long n, final long n2) {
        if (n2 == 0L) {
            throw new IllegalArgumentException("denominator == 0");
        }
        if (n == Long.MIN_VALUE || n2 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("value == Long.MIN_VALUE");
        }
        final long gcd = gcd(n, n2);
        final long n3 = n / gcd;
        final long n4 = n2 / gcd;
        this.numerator = ((n2 >= 0L) ? n3 : (-n3));
        this.denominator = ((n2 >= 0L) ? n4 : (-n4));
    }
    
    private static long gcd(final long n, final long n2) {
        if (n < 0L) {
            return gcd(n2, -n);
        }
        return (n2 == 0L) ? n : gcd(n2, n % n2);
    }
    
    private static long lcm(final long n, final long n2) {
        if (n < 0L) {
            return lcm(n2, -n);
        }
        return n * (n2 / gcd(n, n2));
    }
    
    public long numerator() {
        return this.numerator;
    }
    
    public long denominator() {
        return this.denominator;
    }
    
    @Override
    public int intValue() {
        return (int)this.doubleValue();
    }
    
    @Override
    public long longValue() {
        return (long)this.doubleValue();
    }
    
    @Override
    public float floatValue() {
        return (float)this.doubleValue();
    }
    
    @Override
    public double doubleValue() {
        if (this == Rational.NaN) {
            return Double.NaN;
        }
        return this.numerator / (double)this.denominator;
    }
    
    @Override
    public int compareTo(final Rational rational) {
        return Double.compare(this.doubleValue(), rational.doubleValue());
    }
    
    @Override
    public int hashCode() {
        return Float.floatToIntBits(this.floatValue());
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof Rational && this.compareTo((Rational)o) == 0);
    }
    
    @Override
    public String toString() {
        if (this == Rational.NaN) {
            return "NaN";
        }
        return (this.denominator == 1L) ? Long.toString(this.numerator) : String.format("%s/%s", this.numerator, this.denominator);
    }
    
    public Rational times(final Rational rational) {
        if (this.equals(Rational.ZERO) || rational.equals(Rational.ZERO)) {
            return Rational.ZERO;
        }
        final Rational rational2 = new Rational(this.numerator, rational.denominator);
        final Rational rational3 = new Rational(rational.numerator, this.denominator);
        return new Rational(rational2.numerator * rational3.numerator, rational2.denominator * rational3.denominator);
    }
    
    public Rational plus(final Rational rational) {
        if (this.equals(Rational.ZERO)) {
            return rational;
        }
        if (rational.equals(Rational.ZERO)) {
            return this;
        }
        final long gcd = gcd(this.numerator, rational.numerator);
        final long gcd2 = gcd(this.denominator, rational.denominator);
        return new Rational((this.numerator / gcd * (rational.denominator / gcd2) + rational.numerator / gcd * (this.denominator / gcd2)) * gcd, lcm(this.denominator, rational.denominator));
    }
    
    public Rational negate() {
        return new Rational(-this.numerator, this.denominator);
    }
    
    public Rational minus(final Rational rational) {
        return this.plus(rational.negate());
    }
    
    public Rational reciprocal() {
        return new Rational(this.denominator, this.numerator);
    }
    
    public Rational divides(final Rational rational) {
        if (rational.equals(Rational.ZERO)) {
            throw new ArithmeticException("/ by zero");
        }
        return this.times(rational.reciprocal());
    }
    
    static {
        ZERO = new Rational(0L, 1L);
        NaN = new Rational();
    }
}
