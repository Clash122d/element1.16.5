// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.time.Duration;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class Internal
{
    static long toNanosSaturated(final Duration duration) {
        try {
            return duration.toNanos();
        }
        catch (final ArithmeticException tooBig) {
            return duration.isNegative() ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
    }
    
    private Internal() {
    }
}
