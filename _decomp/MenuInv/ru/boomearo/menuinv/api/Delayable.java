// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import java.time.Duration;

@FunctionalInterface
public interface Delayable<T>
{
    Duration onUpdateTime(final T p0, final boolean p1);
    
    default boolean canUpdate(final T data, final boolean force, final long time) {
        Duration duration = this.onUpdateTime(data, force);
        if (duration == null) {
            duration = Duration.ZERO;
        }
        final long miliseconds = duration.toMillis();
        return miliseconds != Long.MAX_VALUE && (miliseconds <= 0L || System.currentTimeMillis() - time > miliseconds);
    }
}
