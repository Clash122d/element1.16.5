// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.numbers;

import org.jetbrains.annotations.Nullable;
import java.util.UUID;

public class NumbersUtils
{
    public static final String[] suffix;
    
    public static double evalToHalf(final double value) {
        return (int)value + ((value - (int)value >= 0.5) ? 0.5 : 0.0);
    }
    
    public static int toPercent(final double value) {
        return (int)(value * 100.0);
    }
    
    public static double toPercent(final double value, final int digits) {
        return round(value * 100.0, digits);
    }
    
    public static double round(final double value, final int digits) {
        final double scale = Math.pow(10.0, digits);
        return Math.ceil(value * scale) / scale;
    }
    
    public static boolean isNumber(final String str) {
        return str.matches("^-?\\d+(?:\\.\\d+)?$");
    }
    
    public static boolean isInteger(final String str) {
        if (str == null) {
            return false;
        }
        final char[] data = str.toCharArray();
        if (data.length == 0) {
            return false;
        }
        int index = 0;
        if (data[0] == '-' && data.length > 1) {
            index = 1;
        }
        while (index < data.length) {
            if (data[index] < '0' || data[index] > '9') {
                return false;
            }
            ++index;
        }
        return true;
    }
    
    public static int bound(final int value, final int min, final int max) {
        return Math.max(Math.min(value, max), min);
    }
    
    public static int notGreater(final int value, final int max) {
        return Math.min(value, max);
    }
    
    public static int notLower(final int value, final int min) {
        return Math.max(value, min);
    }
    
    public static double bound(final double value, final double min, final double max) {
        return Math.max(Math.min(value, max), min);
    }
    
    public static double notGreater(final double value, final double max) {
        return Math.min(value, max);
    }
    
    public static double notLower(final double value, final double min) {
        return Math.max(value, min);
    }
    
    public static String shortNumberFormat(double number) {
        int index;
        for (index = 0; number >= 1000.0; number /= 1000.0, ++index) {}
        String formatted = String.format("%.1f", number).replace(',', '.');
        if (formatted.endsWith(".0")) {
            formatted = formatted.substring(0, formatted.length() - 2);
        }
        if (NumbersUtils.suffix.length <= index) {
            return formatted;
        }
        return formatted + NumbersUtils.suffix[index];
    }
    
    public static double absolute(final double min, final double max, final double current) {
        return (current - min) / (max - min);
    }
    
    public static double absolute(final double max, final double current) {
        return current / max;
    }
    
    public static String format(final int value) {
        final String formatted = String.valueOf(value);
        final int length = formatted.length();
        final int count = (length - 1) / 3 + 1;
        final String[] parts = new String[count];
        int begin = 0;
        int end = length % 3;
        end = ((end == 0) ? 3 : end);
        for (int k = 0; k < count; ++k) {
            parts[k] = formatted.substring(begin, end);
            begin = end;
            end += 3;
        }
        return String.join(" ", (CharSequence[])parts);
    }
    
    public static int[] convertToInts(@Nullable final UUID uuid) {
        if (uuid == null) {
            return convertToInts(UUID.randomUUID());
        }
        final long msb = uuid.getMostSignificantBits();
        final long lsb = uuid.getLeastSignificantBits();
        final int msb2 = (int)(msb >> 32);
        final int msb3 = (int)msb;
        final int lsb2 = (int)(lsb >> 32);
        final int lsb3 = (int)lsb;
        return new int[] { msb2, msb3, lsb2, lsb3 };
    }
    
    static {
        suffix = new String[] { "", "k", "m", "b", "t" };
    }
}
