// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reactivestreams;

public interface Subscriber<T>
{
    void onSubscribe(final Subscription p0);
    
    void onNext(final T p0);
    
    void onError(final Throwable p0);
    
    void onComplete();
}
