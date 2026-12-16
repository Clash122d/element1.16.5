// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io;

import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.internal.shaded.fdp.v2_18_2.JavaFloatParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.internal.shaded.fdp.v2_18_2.JavaDoubleParser;
import java.util.regex.Pattern;

public final class NumberInput
{
    @Deprecated
    public static final String NASTY_SMALL_DOUBLE = "2.2250738585072012e-308";
    static final long L_BILLION = 1000000000L;
    static final String MIN_LONG_STR_NO_SIGN;
    static final String MAX_LONG_STR;
    private static final Pattern PATTERN_FLOAT;
    private static final Pattern PATTERN_FLOAT_TRAILING_DOT;
    
    public static int parseInt(final char[] ch, int off, int len) {
        if (len > 0 && ch[off] == '+') {
            ++off;
            --len;
        }
        int num = ch[off + len - 1] - '0';
        switch (len) {
            case 9: {
                num += (ch[off++] - '0') * 100000000;
            }
            case 8: {
                num += (ch[off++] - '0') * 10000000;
            }
            case 7: {
                num += (ch[off++] - '0') * 1000000;
            }
            case 6: {
                num += (ch[off++] - '0') * 100000;
            }
            case 5: {
                num += (ch[off++] - '0') * 10000;
            }
            case 4: {
                num += (ch[off++] - '0') * 1000;
            }
            case 3: {
                num += (ch[off++] - '0') * 100;
            }
            case 2: {
                num += (ch[off] - '0') * 10;
                break;
            }
        }
        return num;
    }
    
    public static int parseInt(final String s) {
        char c = s.charAt(0);
        final int len = s.length();
        final boolean neg = c == '-';
        int offset = 1;
        if (neg) {
            if (len == 1 || len > 10) {
                return Integer.parseInt(s);
            }
            c = s.charAt(offset++);
        }
        else if (len > 9) {
            return Integer.parseInt(s);
        }
        if (c > '9' || c < '0') {
            return Integer.parseInt(s);
        }
        int num = c - '0';
        if (offset < len) {
            c = s.charAt(offset++);
            if (c > '9' || c < '0') {
                return Integer.parseInt(s);
            }
            num = num * 10 + (c - '0');
            if (offset < len) {
                c = s.charAt(offset++);
                if (c > '9' || c < '0') {
                    return Integer.parseInt(s);
                }
                num = num * 10 + (c - '0');
                if (offset < len) {
                    do {
                        c = s.charAt(offset++);
                        if (c > '9' || c < '0') {
                            return Integer.parseInt(s);
                        }
                        num = num * 10 + (c - '0');
                    } while (offset < len);
                }
            }
        }
        return neg ? (-num) : num;
    }
    
    public static long parseLong(final char[] ch, final int off, final int len) {
        final int len2 = len - 9;
        final long val = parseInt(ch, off, len2) * 1000000000L;
        return val + parseInt(ch, off + len2, 9);
    }
    
    public static long parseLong19(final char[] ch, final int off, final boolean negative) {
        long num = 0L;
        for (int i = 0; i < 19; ++i) {
            final char c = ch[off + i];
            num = num * 10L + (c - '0');
        }
        return negative ? (-num) : num;
    }
    
    public static long parseLong(final String s) {
        final int length = s.length();
        if (length <= 9) {
            return parseInt(s);
        }
        return Long.parseLong(s);
    }
    
    public static boolean inLongRange(final char[] ch, final int off, final int len, final boolean negative) {
        final String cmpStr = negative ? NumberInput.MIN_LONG_STR_NO_SIGN : NumberInput.MAX_LONG_STR;
        final int cmpLen = cmpStr.length();
        if (len < cmpLen) {
            return true;
        }
        if (len > cmpLen) {
            return false;
        }
        for (int i = 0; i < cmpLen; ++i) {
            final int diff = ch[off + i] - cmpStr.charAt(i);
            if (diff != 0) {
                return diff < 0;
            }
        }
        return true;
    }
    
    public static boolean inLongRange(final String s, final boolean negative) {
        final String cmp = negative ? NumberInput.MIN_LONG_STR_NO_SIGN : NumberInput.MAX_LONG_STR;
        final int cmpLen = cmp.length();
        final int alen = s.length();
        if (alen < cmpLen) {
            return true;
        }
        if (alen > cmpLen) {
            return false;
        }
        for (int i = 0; i < cmpLen; ++i) {
            final int diff = s.charAt(i) - cmp.charAt(i);
            if (diff != 0) {
                return diff < 0;
            }
        }
        return true;
    }
    
    public static int parseAsInt(String s, final int def) {
        if (s == null) {
            return def;
        }
        s = s.trim();
        int len = s.length();
        if (len == 0) {
            return def;
        }
        int i = 0;
        final char sign = s.charAt(0);
        if (sign == '+') {
            s = s.substring(1);
            len = s.length();
        }
        else if (sign == '-') {
            i = 1;
        }
        while (i < len) {
            final char c = s.charAt(i);
            Label_0098: {
                if (c <= '9') {
                    if (c >= '0') {
                        break Label_0098;
                    }
                }
                try {
                    return (int)parseDouble(s, true);
                }
                catch (final NumberFormatException e) {
                    return def;
                }
            }
            ++i;
        }
        try {
            return Integer.parseInt(s);
        }
        catch (final NumberFormatException ex) {
            return def;
        }
    }
    
    public static long parseAsLong(String s, final long def) {
        if (s == null) {
            return def;
        }
        s = s.trim();
        int len = s.length();
        if (len == 0) {
            return def;
        }
        int i = 0;
        final char sign = s.charAt(0);
        if (sign == '+') {
            s = s.substring(1);
            len = s.length();
        }
        else if (sign == '-') {
            i = 1;
        }
        while (i < len) {
            final char c = s.charAt(i);
            Label_0102: {
                if (c <= '9') {
                    if (c >= '0') {
                        break Label_0102;
                    }
                }
                try {
                    return (long)parseDouble(s, true);
                }
                catch (final NumberFormatException e) {
                    return def;
                }
            }
            ++i;
        }
        try {
            return Long.parseLong(s);
        }
        catch (final NumberFormatException ex) {
            return def;
        }
    }
    
    public static double parseAsDouble(final String s, final double def) {
        return parseAsDouble(s, def, false);
    }
    
    public static double parseAsDouble(String s, final double def, final boolean useFastParser) {
        if (s == null) {
            return def;
        }
        s = s.trim();
        if (s.isEmpty()) {
            return def;
        }
        try {
            return parseDouble(s, useFastParser);
        }
        catch (final NumberFormatException ex) {
            return def;
        }
    }
    
    @Deprecated
    public static double parseDouble(final String s) throws NumberFormatException {
        return parseDouble(s, false);
    }
    
    public static double parseDouble(final String s, final boolean useFastParser) throws NumberFormatException {
        return useFastParser ? JavaDoubleParser.parseDouble(s) : Double.parseDouble(s);
    }
    
    public static double parseDouble(final char[] array, final boolean useFastParser) throws NumberFormatException {
        return parseDouble(array, 0, array.length, useFastParser);
    }
    
    public static double parseDouble(final char[] array, final int offset, final int len, final boolean useFastParser) throws NumberFormatException {
        return useFastParser ? JavaDoubleParser.parseDouble(array, offset, len) : Double.parseDouble(new String(array, offset, len));
    }
    
    @Deprecated
    public static float parseFloat(final String s) throws NumberFormatException {
        return parseFloat(s, false);
    }
    
    public static float parseFloat(final String s, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return JavaFloatParser.parseFloat(s);
        }
        return Float.parseFloat(s);
    }
    
    public static float parseFloat(final char[] array, final boolean useFastParser) throws NumberFormatException {
        return parseFloat(array, 0, array.length, useFastParser);
    }
    
    public static float parseFloat(final char[] array, final int offset, final int len, final boolean useFastParser) throws NumberFormatException {
        return useFastParser ? JavaFloatParser.parseFloat(array, offset, len) : Float.parseFloat(new String(array, offset, len));
    }
    
    @Deprecated
    public static BigDecimal parseBigDecimal(final String s) throws NumberFormatException {
        return parseBigDecimal(s, false);
    }
    
    public static BigDecimal parseBigDecimal(final String s, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return BigDecimalParser.parseWithFastParser(s);
        }
        return BigDecimalParser.parse(s);
    }
    
    @Deprecated
    public static BigDecimal parseBigDecimal(final char[] ch, final int off, final int len) throws NumberFormatException {
        return BigDecimalParser.parse(ch, off, len);
    }
    
    public static BigDecimal parseBigDecimal(final char[] ch, final int off, final int len, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return BigDecimalParser.parseWithFastParser(ch, off, len);
        }
        return BigDecimalParser.parse(ch, off, len);
    }
    
    @Deprecated
    public static BigDecimal parseBigDecimal(final char[] ch) throws NumberFormatException {
        return BigDecimalParser.parse(ch);
    }
    
    public static BigDecimal parseBigDecimal(final char[] ch, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return BigDecimalParser.parseWithFastParser(ch, 0, ch.length);
        }
        return BigDecimalParser.parse(ch);
    }
    
    @Deprecated
    public static BigInteger parseBigInteger(final String s) throws NumberFormatException {
        return parseBigInteger(s, false);
    }
    
    public static BigInteger parseBigInteger(final String s, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return BigIntegerParser.parseWithFastParser(s);
        }
        return new BigInteger(s);
    }
    
    public static BigInteger parseBigIntegerWithRadix(final String s, final int radix, final boolean useFastParser) throws NumberFormatException {
        if (useFastParser) {
            return BigIntegerParser.parseWithFastParser(s, radix);
        }
        return new BigInteger(s, radix);
    }
    
    public static boolean looksLikeValidNumber(final String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        if (s.length() == 1) {
            final char c = s.charAt(0);
            return c <= '9' && c >= '0';
        }
        return NumberInput.PATTERN_FLOAT.matcher(s).matches() || NumberInput.PATTERN_FLOAT_TRAILING_DOT.matcher(s).matches();
    }
    
    static {
        MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
        MAX_LONG_STR = String.valueOf(Long.MAX_VALUE);
        PATTERN_FLOAT = Pattern.compile("[+-]?[0-9]*[\\.]?[0-9]+([eE][+-]?[0-9]+)?");
        PATTERN_FLOAT_TRAILING_DOT = Pattern.compile("[+-]?[0-9]+[\\.]");
    }
}
