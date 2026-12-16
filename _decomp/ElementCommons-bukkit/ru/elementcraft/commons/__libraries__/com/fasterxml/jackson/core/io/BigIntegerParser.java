// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.internal.shaded.fdp.v2_18_2.JavaBigIntegerParser;
import java.math.BigInteger;

public final class BigIntegerParser
{
    private BigIntegerParser() {
    }
    
    public static BigInteger parseWithFastParser(final String valueStr) {
        try {
            return JavaBigIntegerParser.parseBigInteger(valueStr);
        }
        catch (final NumberFormatException nfe) {
            final String reportNum = (valueStr.length() <= 1000) ? valueStr : (valueStr.substring(0, 1000) + " [truncated]");
            throw new NumberFormatException("Value \"" + reportNum + "\" can not be represented as `java.math.BigInteger`, reason: " + nfe.getMessage());
        }
    }
    
    public static BigInteger parseWithFastParser(final String valueStr, final int radix) {
        try {
            return JavaBigIntegerParser.parseBigInteger(valueStr, radix);
        }
        catch (final NumberFormatException nfe) {
            final String reportNum = (valueStr.length() <= 1000) ? valueStr : (valueStr.substring(0, 1000) + " [truncated]");
            throw new NumberFormatException("Value \"" + reportNum + "\" can not be represented as `java.math.BigInteger` with radix " + radix + ", reason: " + nfe.getMessage());
        }
    }
}
