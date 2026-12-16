// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.IOException;

public abstract class COSNumber extends COSBase
{
    @Deprecated
    public static final COSInteger ZERO;
    @Deprecated
    public static final COSInteger ONE;
    
    public abstract float floatValue();
    
    @Deprecated
    public abstract double doubleValue();
    
    public abstract int intValue();
    
    public abstract long longValue();
    
    public static COSNumber get(final String number) throws IOException {
        if (number.length() == 1) {
            final char digit = number.charAt(0);
            if ('0' <= digit && digit <= '9') {
                return COSInteger.get(digit - 48L);
            }
            if (digit == '-' || digit == '.') {
                return COSInteger.ZERO;
            }
            throw new IOException("Not a number: " + number);
        }
        else {
            if (isFloat(number)) {
                return new COSFloat(number);
            }
            try {
                if (number.charAt(0) == '+') {
                    return COSInteger.get(Long.parseLong(number.substring(1)));
                }
                return COSInteger.get(Long.parseLong(number));
            }
            catch (final NumberFormatException e) {
                final String numberString = (number.startsWith("+") || number.startsWith("-")) ? number.substring(1) : number;
                if (!numberString.matches("[0-9]*")) {
                    throw new IOException("Not a number: " + number);
                }
                return null;
            }
        }
    }
    
    private static boolean isFloat(final String number) {
        for (int length = number.length(), i = 0; i < length; ++i) {
            final char digit = number.charAt(i);
            if (digit == '.' || digit == 'e') {
                return true;
            }
        }
        return false;
    }
    
    static {
        ZERO = COSInteger.ZERO;
        ONE = COSInteger.ONE;
    }
}
