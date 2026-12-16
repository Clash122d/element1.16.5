// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import java.util.OptionalInt;

public final class NumberUtil
{
    private NumberUtil() {
    }
    
    public static OptionalInt parseInt(final String s) {
        if (s == null) {
            return OptionalInt.empty();
        }
        int result = 0;
        boolean negative = false;
        int i = 0;
        final int len = s.length();
        int limit = -2147483647;
        if (len > 0) {
            final char firstChar = s.charAt(0);
            if (firstChar < '0') {
                if (firstChar == '-') {
                    negative = true;
                    limit = Integer.MIN_VALUE;
                }
                else if (firstChar != '+') {
                    return OptionalInt.empty();
                }
                if (len == 1) {
                    return OptionalInt.empty();
                }
                ++i;
            }
            final int multmin = limit / 10;
            while (i < len) {
                final int digit = Character.digit(s.charAt(i++), 10);
                if (digit < 0) {
                    return OptionalInt.empty();
                }
                if (result < multmin) {
                    return OptionalInt.empty();
                }
                result *= 10;
                if (result < limit + digit) {
                    return OptionalInt.empty();
                }
                result -= digit;
            }
            return OptionalInt.of(negative ? result : (-result));
        }
        return OptionalInt.empty();
    }
    
    public static int getChange(final int k, final int winnerRating, final int loserRating) {
        final double wr = r(winnerRating);
        final double lr = r(loserRating);
        return (int)Math.floor(k * (1.0 - wr / (wr + lr)));
    }
    
    private static double r(final int rating) {
        return Math.pow(10.0, rating / 400.0);
    }
    
    public static boolean isLower(String version, String otherVersion) {
        version = version.replace("-SNAPSHOT", "").replace(".", "");
        otherVersion = otherVersion.replace("-SNAPSHOT", "").replace(".", "");
        return parseInt(version).orElse(0) < parseInt(otherVersion).orElse(0);
    }
}
