// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import java.time.Duration;

public class InfinityUpdateDelay<T> implements Delayable<T>
{
    private final boolean ignoreForce;
    
    public InfinityUpdateDelay() {
        this.ignoreForce = false;
    }
    
    @Override
    public Duration onUpdateTime(final T data, final boolean force) {
        if (this.ignoreForce) {
            return Duration.ofMillis(Long.MAX_VALUE);
        }
        if (force) {
            return Duration.ZERO;
        }
        return Duration.ofMillis(Long.MAX_VALUE);
    }
    
    public InfinityUpdateDelay(final boolean ignoreForce) {
        this.ignoreForce = ignoreForce;
    }
}
