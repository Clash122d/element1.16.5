// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import java.util.TreeMap;
import java.util.Map;
import java.util.NavigableMap;

public class MathUtils
{
    private static final NavigableMap<Long, String> suffixes;
    private static final NavigableMap<Double, String> suffixes_d;
    
    public static boolean isInteger(final String s) {
        try {
            Integer.parseInt(s);
        }
        catch (final NumberFormatException | NullPointerException e) {
            return false;
        }
        return true;
    }
    
    public static boolean isDouble(final String s) {
        try {
            Double.parseDouble(s);
        }
        catch (final NumberFormatException | NullPointerException e) {
            return false;
        }
        return true;
    }
    
    public static String simplify(final long value) {
        if (value == Long.MIN_VALUE) {
            return simplify(-9223372036854775807L);
        }
        if (value < 0L) {
            return "-" + simplify(-value);
        }
        if (value < 1000L) {
            return Long.toString(value);
        }
        final Map.Entry<Long, String> e = MathUtils.suffixes.floorEntry(value);
        final Long divideBy = e.getKey();
        final String suffix = e.getValue();
        final long truncated = value / (divideBy / 10L);
        final boolean hasDecimal = truncated < 100L && truncated / 10.0 != truncated / 10.0;
        double finalValue = hasDecimal ? (truncated / 10.0) : (truncated / 10.0);
        finalValue = Math.round(finalValue * 100.0) / 100.0;
        return finalValue + suffix;
    }
    
    public static String simplify(final double value) {
        if (value == -9.223372036854776E18) {
            return simplify(-9223372036854775807L);
        }
        if (value < 0.0) {
            return "-" + simplify(-value);
        }
        if (value < 1000.0) {
            return Double.toString(value);
        }
        final Map.Entry<Double, String> e = MathUtils.suffixes_d.floorEntry(value);
        final Double divideBy = e.getKey();
        final String suffix = e.getValue();
        final double truncated = value / (divideBy / 10.0);
        final boolean hasDecimal = truncated < 100.0 && truncated / 10.0 != truncated / 10.0;
        double finalValue = hasDecimal ? (truncated / 10.0) : (truncated / 10.0);
        finalValue = Math.round(finalValue * 100.0) / 100.0;
        return finalValue + suffix;
    }
    
    static {
        (suffixes = new TreeMap<Long, String>()).put(1000L, "k");
        MathUtils.suffixes.put(1000000L, "M");
        MathUtils.suffixes.put(1000000000L, "G");
        MathUtils.suffixes.put(1000000000000L, "T");
        MathUtils.suffixes.put(1000000000000000L, "P");
        MathUtils.suffixes.put(1000000000000000000L, "E");
        (suffixes_d = new TreeMap<Double, String>()).put(1000.0, "k");
        MathUtils.suffixes_d.put(1000000.0, "M");
        MathUtils.suffixes_d.put(1.0E9, "G");
        MathUtils.suffixes_d.put(1.0E12, "T");
        MathUtils.suffixes_d.put(1.0E15, "P");
        MathUtils.suffixes_d.put(1.0E18, "E");
    }
}
