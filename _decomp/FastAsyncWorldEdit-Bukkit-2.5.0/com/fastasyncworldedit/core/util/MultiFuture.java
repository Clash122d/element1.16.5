// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.util.concurrent.TimeoutException;
import javax.annotation.Nonnull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.List;
import java.util.concurrent.Future;

public class MultiFuture implements Future<Object[]>
{
    private final List<Future<?>> futures;
    
    public MultiFuture(final List<Future<?>> futures) {
        this.futures = futures;
    }
    
    @Override
    public boolean cancel(final boolean mayInterruptIfRunning) {
        return this.futures.stream().allMatch(f -> f.cancel(mayInterruptIfRunning));
    }
    
    @Override
    public boolean isCancelled() {
        return this.futures.stream().allMatch(Future::isCancelled);
    }
    
    @Override
    public boolean isDone() {
        return this.futures.stream().allMatch(Future::isDone);
    }
    
    @Override
    public Object[] get() {
        return this.futures.stream().map(f -> {
            try {
                return f.get();
            }
            catch (final InterruptedException | ExecutionException e) {
                return e;
            }
        }).toArray();
    }
    
    @Override
    public Object[] get(final long timeout, @Nonnull final TimeUnit unit) {
        return this.futures.stream().map(f -> {
            try {
                return f.get(timeout / this.futures.size(), unit);
            }
            catch (final InterruptedException | ExecutionException | TimeoutException e) {
                return e;
            }
        }).toArray();
    }
}
