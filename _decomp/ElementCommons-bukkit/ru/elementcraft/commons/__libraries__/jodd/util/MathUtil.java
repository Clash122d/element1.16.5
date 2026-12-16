// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.concurrent.ThreadLocalRandom;

public class MathUtil
{
    public static int parseDigit(final char digit) {
        if (digit >= '0' && digit <= '9') {
            return digit - '0';
        }
        if (CharUtil.isLowercaseAlpha(digit)) {
            return '\n' + digit - 97;
        }
        return '\n' + digit - 65;
    }
    
    public static long randomLong(final long min, final long max) {
        return min + (long)(ThreadLocalRandom.current().nextDouble() * (max - min));
    }
    
    public static int randomInt(final int min, final int max) {
        return min + (int)(ThreadLocalRandom.current().nextDouble() * (max - min));
    }
    
    public static boolean isEven(final int x) {
        return x % 2 == 0;
    }
    
    public static boolean isOdd(final int x) {
        return x % 2 != 0;
    }
    
    public static String humanReadableByteCount(final long bytes, final boolean useSi) {
        final int unit = useSi ? 1000 : 1024;
        if (bytes < unit) {
            return bytes + " B";
        }
        final int exp = (int)(Math.log((double)bytes) / Math.log(unit));
        final String pre = (useSi ? "kMGTPE" : "KMGTPE").charAt(exp - 1) + (useSi ? "" : "i");
        return String.format("%.1f %sB", bytes / Math.pow(unit, exp), pre);
    }
}
