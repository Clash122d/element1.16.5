// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

public final class Half extends Number implements Comparable<Half>
{
    public static final int SIZE = 16;
    private final short shortBits;
    private final transient float floatValue;
    
    public Half(final short shortBits) {
        this.shortBits = shortBits;
        this.floatValue = shortBitsToFloat(shortBits);
    }
    
    @Override
    public int intValue() {
        return (int)this.floatValue;
    }
    
    @Override
    public long longValue() {
        return (long)this.floatValue;
    }
    
    @Override
    public float floatValue() {
        return this.floatValue;
    }
    
    @Override
    public double doubleValue() {
        return this.floatValue;
    }
    
    @Override
    public int hashCode() {
        return this.shortBits;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Half && ((Half)o).shortBits == this.shortBits;
    }
    
    @Override
    public int compareTo(final Half half) {
        return Float.compare(this.floatValue, half.floatValue);
    }
    
    @Override
    public String toString() {
        return Float.toString(this.floatValue);
    }
    
    public static Half valueOf(final String s) throws NumberFormatException {
        return new Half(parseHalf(s));
    }
    
    public static short parseHalf(final String s) throws NumberFormatException {
        return floatToShortBits(Float.parseFloat(s));
    }
    
    public static float shortBitsToFloat(final short n) {
        int n2 = n & 0x3FF;
        int n3 = n & 0x7C00;
        if (n3 == 31744) {
            n3 = 261120;
        }
        else if (n3 != 0) {
            n3 += 114688;
            if (n2 == 0 && n3 > 115712) {
                return Float.intBitsToFloat((n & 0x8000) << 16 | n3 << 13 | 0x3FF);
            }
        }
        else if (n2 != 0) {
            n3 = 115712;
            do {
                n2 <<= 1;
                n3 -= 1024;
            } while ((n2 & 0x400) == 0x0);
            n2 &= 0x3FF;
        }
        return Float.intBitsToFloat((n & 0x8000) << 16 | (n3 | n2) << 13);
    }
    
    public static short floatToShortBits(final float n) {
        return (short)floatTo16Bits(n);
    }
    
    private static int floatTo16Bits(final float value) {
        final int floatToIntBits = Float.floatToIntBits(value);
        final int n = floatToIntBits >>> 16 & 0x8000;
        final int n2 = (floatToIntBits & Integer.MAX_VALUE) + 4096;
        if (n2 >= 1199570944) {
            if ((floatToIntBits & Integer.MAX_VALUE) < 1199570944) {
                return n | 0x7BFF;
            }
            if (n2 < 2139095040) {
                return n | 0x7C00;
            }
            return n | 0x7C00 | (floatToIntBits & 0x7FFFFF) >>> 13;
        }
        else {
            if (n2 >= 947912704) {
                return n | n2 - 939524096 >>> 13;
            }
            if (n2 < 855638016) {
                return n;
            }
            final int n3 = (floatToIntBits & Integer.MAX_VALUE) >>> 23;
            return n | ((floatToIntBits & 0x7FFFFF) | 0x800000) + (8388608 >>> n3 - 102) >>> 126 - n3;
        }
    }
    
    private Object readResolve() {
        return new Half(this.shortBits);
    }
}
