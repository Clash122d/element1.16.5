// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import javax.annotation.Nonnull;
import java.time.Duration;
import me.lucko.helper.time.DurationFormatter;
import me.lucko.helper.time.Time;

@Deprecated
public final class TimeUtil
{
    public static long now() {
        return Time.nowMillis();
    }
    
    public static long nowUnix() {
        return Time.nowSeconds();
    }
    
    @Nonnull
    public static String toShortForm(final long seconds) {
        return DurationFormatter.CONCISE.format(Duration.ofSeconds(seconds));
    }
    
    @Nonnull
    public static String toLongForm(final long seconds) {
        return DurationFormatter.LONG.format(Duration.ofSeconds(seconds));
    }
    
    private TimeUtil() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
