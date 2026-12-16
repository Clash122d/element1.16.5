// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import java.time.Duration;

public class DefaultUpdateDelay<T> implements Delayable<T>
{
    @Override
    public Duration onUpdateTime(final T inventoryPage, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return Duration.ofMillis(250L);
    }
}
