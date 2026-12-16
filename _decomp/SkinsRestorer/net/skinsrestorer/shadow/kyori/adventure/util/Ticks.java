// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.util;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.time.Duration;

public interface Ticks
{
    public static final int TICKS_PER_SECOND = 20;
    public static final long SINGLE_TICK_DURATION_MS = 50L;
    
    @NotNull
    default Duration duration(final long ticks) {
        return Duration.ofMillis(ticks * 50L);
    }
}
