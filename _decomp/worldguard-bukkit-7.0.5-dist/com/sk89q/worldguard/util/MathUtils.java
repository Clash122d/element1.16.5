// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

public final class MathUtils
{
    private MathUtils() {
    }
    
    private static void checkNoOverflow(final boolean condition) {
        if (!condition) {
            throw new ArithmeticException("overflow");
        }
    }
    
    public static long checkedMultiply(final long a, final long b) {
        final int leadingZeros = Long.numberOfLeadingZeros(a) + Long.numberOfLeadingZeros(~a) + Long.numberOfLeadingZeros(b) + Long.numberOfLeadingZeros(~b);
        if (leadingZeros > 65) {
            return a * b;
        }
        checkNoOverflow(leadingZeros >= 64);
        checkNoOverflow(a >= 0L | b != Long.MIN_VALUE);
        final long result = a * b;
        checkNoOverflow(a == 0L || result / a == b);
        return result;
    }
}
