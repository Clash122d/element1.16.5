// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.doubleconv;

public final class DoubleConversion
{
    private static final int BUFFER_LENGTH = 30;
    
    public static String toShortestString(final double value) {
        final DtoaBuffer buffer = new DtoaBuffer(17);
        final double absValue = Math.abs(value);
        if (value < 0.0) {
            buffer.isNegative = true;
        }
        if (!fastDtoaShortest(absValue, buffer)) {
            buffer.reset();
            bignumDtoa(absValue, DtoaMode.SHORTEST, 0, buffer);
        }
        return buffer.format(DtoaMode.SHORTEST, 0);
    }
    
    public static String toFixed(final double value, final int requestedDigits) {
        final DtoaBuffer buffer = new DtoaBuffer(30);
        final double absValue = Math.abs(value);
        if (value < 0.0) {
            buffer.isNegative = true;
        }
        if (value == 0.0) {
            buffer.append('0');
            buffer.decimalPoint = 1;
        }
        else if (!fixedDtoa(absValue, requestedDigits, buffer)) {
            buffer.reset();
            bignumDtoa(absValue, DtoaMode.FIXED, requestedDigits, buffer);
        }
        return buffer.format(DtoaMode.FIXED, requestedDigits);
    }
    
    public static String toPrecision(final double value, final int precision) {
        final DtoaBuffer buffer = new DtoaBuffer(precision);
        final double absValue = Math.abs(value);
        if (value < 0.0) {
            buffer.isNegative = true;
        }
        if (value == 0.0) {
            for (int i = 0; i < precision; ++i) {
                buffer.append('0');
            }
            buffer.decimalPoint = 1;
        }
        else if (!fastDtoaCounted(absValue, precision, buffer)) {
            buffer.reset();
            bignumDtoa(absValue, DtoaMode.PRECISION, precision, buffer);
        }
        return buffer.format(DtoaMode.PRECISION, 0);
    }
    
    public static void bignumDtoa(final double v, final DtoaMode mode, final int digits, final DtoaBuffer buffer) {
        assert v > 0.0;
        assert !Double.isNaN(v);
        assert !Double.isInfinite(v);
        BignumDtoa.bignumDtoa(v, mode, digits, buffer);
    }
    
    public static boolean fastDtoaShortest(final double v, final DtoaBuffer buffer) {
        assert v > 0.0;
        assert !Double.isNaN(v);
        assert !Double.isInfinite(v);
        return FastDtoa.grisu3(v, buffer);
    }
    
    public static boolean fastDtoaCounted(final double v, final int precision, final DtoaBuffer buffer) {
        assert v > 0.0;
        assert !Double.isNaN(v);
        assert !Double.isInfinite(v);
        return FastDtoa.grisu3Counted(v, precision, buffer);
    }
    
    public static boolean fixedDtoa(final double v, final int digits, final DtoaBuffer buffer) {
        assert v > 0.0;
        assert !Double.isNaN(v);
        assert !Double.isInfinite(v);
        return FixedDtoa.fastFixedDtoa(v, digits, buffer);
    }
}
