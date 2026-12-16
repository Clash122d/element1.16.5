// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

public interface ListenableFuture<V> extends Future<V>
{
    void done();
    
    void abort(final Throwable p0);
    
    void touch();
    
    ListenableFuture<V> addListener(final Runnable p0, final Executor p1);
    
    CompletableFuture<V> toCompletableFuture();
    
    public static class CompletedFailure<T> implements ListenableFuture<T>
    {
        private final ExecutionException e;
        
        public CompletedFailure(final Throwable t) {
            this.e = new ExecutionException(t);
        }
        
        public CompletedFailure(final String message, final Throwable t) {
            this.e = new ExecutionException(message, t);
        }
        
        @Override
        public boolean cancel(final boolean mayInterruptIfRunning) {
            return true;
        }
        
        @Override
        public boolean isCancelled() {
            return false;
        }
        
        @Override
        public boolean isDone() {
            return true;
        }
        
        @Override
        public T get() throws ExecutionException {
            throw this.e;
        }
        
        @Override
        public T get(final long timeout, final TimeUnit unit) throws ExecutionException {
            throw this.e;
        }
        
        @Override
        public void done() {
        }
        
        @Override
        public void abort(final Throwable t) {
        }
        
        @Override
        public void touch() {
        }
        
        @Override
        public ListenableFuture<T> addListener(final Runnable listener, final Executor exec) {
            if (exec != null) {
                exec.execute(listener);
            }
            else {
                listener.run();
            }
            return this;
        }
        
        @Override
        public CompletableFuture<T> toCompletableFuture() {
            final CompletableFuture<T> future = new CompletableFuture<T>();
            future.completeExceptionally(this.e);
            return future;
        }
    }
}
