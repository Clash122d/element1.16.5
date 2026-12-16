// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.function.BiConsumer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;

public interface RFuture<V> extends Future<V>, CompletionStage<V>
{
    @Deprecated
    boolean isSuccess();
    
    @Deprecated
    Throwable cause();
    
    @Deprecated
    V getNow();
    
    @Deprecated
    V join();
    
    @Deprecated
    boolean await(final long p0, final TimeUnit p1) throws InterruptedException;
    
    @Deprecated
    boolean await(final long p0) throws InterruptedException;
    
    @Deprecated
    RFuture<V> sync() throws InterruptedException;
    
    @Deprecated
    RFuture<V> syncUninterruptibly();
    
    @Deprecated
    RFuture<V> await() throws InterruptedException;
    
    @Deprecated
    RFuture<V> awaitUninterruptibly();
    
    @Deprecated
    boolean awaitUninterruptibly(final long p0, final TimeUnit p1);
    
    @Deprecated
    boolean awaitUninterruptibly(final long p0);
    
    @Deprecated
    void onComplete(final BiConsumer<? super V, ? super Throwable> p0);
}
