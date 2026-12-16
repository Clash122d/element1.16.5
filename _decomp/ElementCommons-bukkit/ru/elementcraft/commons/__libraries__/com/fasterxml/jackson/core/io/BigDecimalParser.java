// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.internal.shaded.fdp.v2_18_2.JavaBigDecimalParser;
import java.math.BigDecimal;

public final class BigDecimalParser
{
    static final int MAX_CHARS_TO_REPORT = 1000;
    private static final int SIZE_FOR_SWITCH_TO_FASTDOUBLEPARSER = 500;
    
    private BigDecimalParser() {
    }
    
    public static BigDecimal parse(final String valueStr) {
        try {
            if (valueStr.length() < 500) {
                return new BigDecimal(valueStr);
            }
            return JavaBigDecimalParser.parseBigDecimal(valueStr);
        }
        catch (final ArithmeticException | NumberFormatException e) {
            throw _parseFailure(e, valueStr);
        }
    }
    
    public static BigDecimal parse(final char[] chars, final int off, final int len) {
        try {
            if (len < 500) {
                return new BigDecimal(chars, off, len);
            }
            return JavaBigDecimalParser.parseBigDecimal(chars, off, len);
        }
        catch (final ArithmeticException | NumberFormatException e) {
            throw _parseFailure(e, chars, off, len);
        }
    }
    
    public static BigDecimal parse(final char[] chars) {
        return parse(chars, 0, chars.length);
    }
    
    public static BigDecimal parseWithFastParser(final String valueStr) {
        try {
            return JavaBigDecimalParser.parseBigDecimal(valueStr);
        }
        catch (final ArithmeticException | NumberFormatException e) {
            throw _parseFailure(e, valueStr);
        }
    }
    
    public static BigDecimal parseWithFastParser(final char[] ch, final int off, final int len) {
        try {
            return JavaBigDecimalParser.parseBigDecimal(ch, off, len);
        }
        catch (final ArithmeticException | NumberFormatException e) {
            throw _parseFailure(e, ch, off, len);
        }
    }
    
    private static NumberFormatException _parseFailure(final Exception e, final String fullValue) {
        String desc = e.getMessage();
        if (desc == null) {
            desc = "Not a valid number representation";
        }
        final String valueToReport = _getValueDesc(fullValue);
        return new NumberFormatException(_generateExceptionMessage(valueToReport, desc));
    }
    
    private static NumberFormatException _parseFailure(final Exception e, final char[] array, final int offset, final int len) {
        String desc = e.getMessage();
        if (desc == null) {
            desc = "Not a valid number representation";
        }
        final String valueToReport = _getValueDesc(array, offset, len);
        return new NumberFormatException(_generateExceptionMessage(valueToReport, desc));
    }
    
    private static String _getValueDesc(final String fullValue) {
        final int len = fullValue.length();
        if (len <= 1000) {
            return String.format("\"%s\"", fullValue);
        }
        return String.format("\"%s\" (truncated to %d chars (from %d))", fullValue.substring(0, 1000), 1000, len);
    }
    
    private static String _getValueDesc(final char[] array, final int offset, final int len) {
        if (len <= 1000) {
            return String.format("\"%s\"", new String(array, offset, len));
        }
        return String.format("\"%s\" (truncated to %d chars (from %d))", new String(array, offset, 1000), 1000, len);
    }
    
    private static String _generateExceptionMessage(final String valueToReport, final String desc) {
        return String.format("Value %s can not be deserialized as `java.math.BigDecimal`, reason:  %s", valueToReport, desc);
    }
}
