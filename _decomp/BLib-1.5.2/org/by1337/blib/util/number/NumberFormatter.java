// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.number;

import java.text.DecimalFormat;

public class NumberFormatter
{
    private static final double ONE_K = 1000.0;
    private static final DecimalFormat df;
    
    public static String formatNumberK(final Double number) {
        if (number < 1000.0) {
            return NumberFormatter.df.format(number);
        }
        double d;
        int x;
        for (d = number / 1000.0, x = 1; d > 1000.0; d /= 1000.0, ++x) {}
        return NumberFormatter.df.format(d) + "K".repeat(x);
    }
    
    public static String formatNumberWithThousandsSeparator(final Double raw, final String integerSeparator, final String thousandSeparator) {
        return formatNumberWithThousandsSeparator(NumberFormatter.df.format(raw), integerSeparator, thousandSeparator);
    }
    
    public static String formatNumberWithThousandsSeparator(final String raw, final String integerSeparator, final String thousandSeparator) {
        final StringBuilder formatted = new StringBuilder();
        final String[] parts = raw.split("\\D");
        final String integerPart = parts[0];
        final String decimalPart = (parts.length == 2) ? (integerSeparator + parts[1]) : "";
        final char[] integerDigits = integerPart.toCharArray();
        for (int i = integerDigits.length - 1, count = 0; i >= 0; --i, ++count) {
            if (count > 0 && count % 3 == 0) {
                formatted.append(thousandSeparator);
            }
            formatted.append(integerDigits[i]);
        }
        return String.valueOf(formatted.reverse()) + decimalPart;
    }
    
    static {
        df = new DecimalFormat("#.####");
    }
}
