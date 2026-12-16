// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Locale;
import java.text.NumberFormat;

public class CompositeFormat
{
    private CompositeFormat() {
    }
    
    public static NumberFormat getDefaultNumberFormat() {
        return getDefaultNumberFormat(Locale.getDefault());
    }
    
    public static NumberFormat getDefaultNumberFormat(final Locale inLocale) {
        final NumberFormat instance = NumberFormat.getInstance(inLocale);
        instance.setMaximumFractionDigits(10);
        return instance;
    }
    
    public static void parseAndIgnoreWhitespace(final String s, final ParsePosition parsePosition) {
        parseNextCharacter(s, parsePosition);
        parsePosition.setIndex(parsePosition.getIndex() - 1);
    }
    
    public static char parseNextCharacter(final String s, final ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        final int length = s.length();
        char c = '\0';
        if (index < length) {
            char char1;
            do {
                char1 = s.charAt(index++);
            } while (Character.isWhitespace(char1) && index < length);
            parsePosition.setIndex(index);
            if (index < length) {
                c = char1;
            }
        }
        return c;
    }
    
    private static Number parseNumber(final String s, final double n, final ParsePosition parsePosition) {
        Number value = null;
        final StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(n);
        sb.append(')');
        final int length = sb.length();
        final int index = parsePosition.getIndex();
        final int n2 = index + length;
        if (n2 < s.length() && s.substring(index, n2).compareTo(sb.toString()) == 0) {
            value = n;
            parsePosition.setIndex(n2);
        }
        return value;
    }
    
    public static Number parseNumber(final String s, final NumberFormat numberFormat, final ParsePosition parsePosition) {
        final int index = parsePosition.getIndex();
        Number n = numberFormat.parse(s, parsePosition);
        if (index == parsePosition.getIndex()) {
            final double[] array = { Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY };
            for (int i = 0; i < array.length; ++i) {
                n = parseNumber(s, array[i], parsePosition);
                if (n != null) {
                    break;
                }
            }
        }
        return n;
    }
    
    public static boolean parseFixedstring(final String s, final String anotherString, final ParsePosition parsePosition) {
        final int index = parsePosition.getIndex();
        final int n = index + anotherString.length();
        if (index >= s.length() || n > s.length() || s.substring(index, n).compareTo(anotherString) != 0) {
            parsePosition.setIndex(index);
            parsePosition.setErrorIndex(index);
            return false;
        }
        parsePosition.setIndex(n);
        return true;
    }
    
    public static StringBuffer formatDouble(final double d, final NumberFormat numberFormat, final StringBuffer sb, final FieldPosition fieldPosition) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            sb.append('(');
            sb.append(d);
            sb.append(')');
        }
        else {
            numberFormat.format(d, sb, fieldPosition);
        }
        return sb;
    }
}
