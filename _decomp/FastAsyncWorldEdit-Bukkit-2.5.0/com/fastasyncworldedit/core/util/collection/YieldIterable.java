// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.io.Closeable;
import java.util.function.Consumer;

public class YieldIterable<T> implements Iterable<T>, Consumer<T>, Closeable
{
    private static final Object END_MARKER;
    private final LinkedBlockingQueue<T> queue;
    private Future<?> future;
    
    public YieldIterable(@Nullable final Future<?> task) {
        this.queue = new LinkedBlockingQueue<T>();
        this.future = task;
    }
    
    public YieldIterable() {
        this(null);
    }
    
    public void setFuture(final Future<?> future) {
        this.future = future;
    }
    
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private boolean interrupted;
            private T buffer;
            
            @Override
            public boolean hasNext() {
                try {
                    while (this.buffer == null && !this.interrupted && (YieldIterable.this.future == null || !YieldIterable.this.future.isCancelled())) {
                        this.buffer = YieldIterable.this.queue.poll(50L, TimeUnit.MILLISECONDS);
                        if (this.buffer == YieldIterable.END_MARKER) {
                            this.interrupted = true;
                            this.buffer = null;
                            return false;
                        }
                    }
                }
                catch (final InterruptedException e) {
                    this.interrupted = true;
                    this.buffer = null;
                }
                return this.buffer != null;
            }
            
            @Override
            public T next() {
                this.hasNext();
                final T result = this.buffer;
                this.buffer = null;
                return result;
            }
        };
    }
    
    @Override
    public void accept(final T t) {
        this.queue.add(t);
    }
    
    @Override
    public void close() {
        this.queue.add((T)YieldIterable.END_MARKER);
    }
    
    static {
        END_MARKER = new Object();
    }
}
