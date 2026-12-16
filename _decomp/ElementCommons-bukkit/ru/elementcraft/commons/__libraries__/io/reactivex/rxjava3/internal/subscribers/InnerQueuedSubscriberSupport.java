// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

public interface InnerQueuedSubscriberSupport<T>
{
    void innerNext(final InnerQueuedSubscriber<T> inner, final T value);
    
    void innerError(final InnerQueuedSubscriber<T> inner, final Throwable e);
    
    void innerComplete(final InnerQueuedSubscriber<T> inner);
    
    void drain();
}
