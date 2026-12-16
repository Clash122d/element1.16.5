// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

public class NumberFormatUtil
{
    private static final int MAX_FRACTION_DIGITS = 5;
    private static final long[] POWER_OF_TENS;
    private static final int[] POWER_OF_TENS_INT;
    
    private NumberFormatUtil() {
    }
    
    public static int formatFloatFast(final float value, final int maxFractionDigits, final byte[] asciiBuffer) {
        if (Float.isNaN(value) || Float.isInfinite(value) || value > 9.223372E18f || value <= -9.223372E18f || maxFractionDigits > 5) {
            return -1;
        }
        int offset = 0;
        long integerPart = (long)value;
        if (value < 0.0f) {
            asciiBuffer[offset++] = 45;
            integerPart = -integerPart;
        }
        long fractionPart = (long)((Math.abs((double)value) - integerPart) * NumberFormatUtil.POWER_OF_TENS[maxFractionDigits] + 0.5);
        if (fractionPart >= NumberFormatUtil.POWER_OF_TENS[maxFractionDigits]) {
            ++integerPart;
            fractionPart -= NumberFormatUtil.POWER_OF_TENS[maxFractionDigits];
        }
        offset = formatPositiveNumber(integerPart, getExponent(integerPart), false, asciiBuffer, offset);
        if (fractionPart > 0L && maxFractionDigits > 0) {
            asciiBuffer[offset++] = 46;
            offset = formatPositiveNumber(fractionPart, maxFractionDigits - 1, true, asciiBuffer, offset);
        }
        return offset;
    }
    
    private static int formatPositiveNumber(final long number, int exp, final boolean omitTrailingZeros, final byte[] asciiBuffer, final int startOffset) {
        int offset;
        long remaining;
        long digit;
        for (offset = startOffset, remaining = number; remaining > 2147483647L && (!omitTrailingZeros || remaining > 0L); remaining -= digit * NumberFormatUtil.POWER_OF_TENS[exp], asciiBuffer[offset++] = (byte)(48L + digit), --exp) {
            digit = remaining / NumberFormatUtil.POWER_OF_TENS[exp];
        }
        int digit2;
        for (int remainingInt = (int)remaining; exp >= 0 && (!omitTrailingZeros || remainingInt > 0); remainingInt -= digit2 * NumberFormatUtil.POWER_OF_TENS_INT[exp], asciiBuffer[offset++] = (byte)(48 + digit2), --exp) {
            digit2 = remainingInt / NumberFormatUtil.POWER_OF_TENS_INT[exp];
        }
        return offset;
    }
    
    private static int getExponent(final long number) {
        for (int exp = 0; exp < NumberFormatUtil.POWER_OF_TENS.length - 1; ++exp) {
            if (number < NumberFormatUtil.POWER_OF_TENS[exp + 1]) {
                return exp;
            }
        }
        return NumberFormatUtil.POWER_OF_TENS.length - 1;
    }
    
    static {
        (POWER_OF_TENS = new long[19])[0] = 1L;
        for (int exp = 1; exp < NumberFormatUtil.POWER_OF_TENS.length; ++exp) {
            NumberFormatUtil.POWER_OF_TENS[exp] = NumberFormatUtil.POWER_OF_TENS[exp - 1] * 10L;
        }
        (POWER_OF_TENS_INT = new int[10])[0] = 1;
        for (int exp = 1; exp < NumberFormatUtil.POWER_OF_TENS_INT.length; ++exp) {
            NumberFormatUtil.POWER_OF_TENS_INT[exp] = NumberFormatUtil.POWER_OF_TENS_INT[exp - 1] * 10;
        }
    }
}
