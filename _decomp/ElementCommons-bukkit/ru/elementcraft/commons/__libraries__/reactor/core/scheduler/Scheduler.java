// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

public interface Scheduler extends Disposable
{
    Disposable schedule(final Runnable p0);
    
    default Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
        throw Exceptions.failWithRejectedNotTimeCapable();
    }
    
    default Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
        throw Exceptions.failWithRejectedNotTimeCapable();
    }
    
    default long now(final TimeUnit unit) {
        if (unit.compareTo(TimeUnit.MILLISECONDS) >= 0) {
            return unit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
        return unit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }
    
    Worker createWorker();
    
    default void dispose() {
    }
    
    default Mono<Void> disposeGracefully() {
        return Mono.fromRunnable(this::dispose);
    }
    
    @Deprecated
    default void start() {
    }
    
    default void init() {
        this.start();
    }
    
    public interface Worker extends Disposable
    {
        Disposable schedule(final Runnable p0);
        
        default Disposable schedule(final Runnable task, final long delay, final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
        
        default Disposable schedulePeriodically(final Runnable task, final long initialDelay, final long period, final TimeUnit unit) {
            throw Exceptions.failWithRejectedNotTimeCapable();
        }
    }
}
