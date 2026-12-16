// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.exif;

@Deprecated
public final class Rational extends Number implements Comparable<Rational>
{
    private final com.twelvemonkeys.imageio.metadata.tiff.Rational delegate;
    
    public Rational(final long n) {
        this(new com.twelvemonkeys.imageio.metadata.tiff.Rational(n, 1L));
    }
    
    public Rational(final long n, final long n2) {
        this(new com.twelvemonkeys.imageio.metadata.tiff.Rational(n, n2));
    }
    
    private Rational(final com.twelvemonkeys.imageio.metadata.tiff.Rational delegate) {
        this.delegate = delegate;
    }
    
    public long numerator() {
        return this.delegate.numerator();
    }
    
    public long denominator() {
        return this.delegate.denominator();
    }
    
    @Override
    public byte byteValue() {
        return this.delegate.byteValue();
    }
    
    @Override
    public short shortValue() {
        return this.delegate.shortValue();
    }
    
    @Override
    public int intValue() {
        return this.delegate.intValue();
    }
    
    @Override
    public long longValue() {
        return this.delegate.longValue();
    }
    
    @Override
    public float floatValue() {
        return this.delegate.floatValue();
    }
    
    @Override
    public double doubleValue() {
        return this.delegate.doubleValue();
    }
    
    @Override
    public int compareTo(final Rational rational) {
        return this.delegate.compareTo(rational.delegate);
    }
    
    @Override
    public int hashCode() {
        return this.delegate.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof Rational && this.delegate.equals(((Rational)o).delegate));
    }
    
    @Override
    public String toString() {
        return this.delegate.toString();
    }
}
