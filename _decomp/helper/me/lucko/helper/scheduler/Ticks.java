// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler;

import javax.annotation.Nonnull;
import java.util.concurrent.TimeUnit;

public final class Ticks
{
    public static final int TICKS_PER_SECOND = 20;
    public static final int MILLISECONDS_PER_SECOND = 1000;
    public static final int MILLISECONDS_PER_TICK = 50;
    
    public static long from(final long duration, @Nonnull final TimeUnit unit) {
        return unit.toMillis(duration) / 50L;
    }
    
    public static long to(final long ticks, @Nonnull final TimeUnit unit) {
        return unit.convert(ticks * 50L, TimeUnit.MILLISECONDS);
    }
    
    private Ticks() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
