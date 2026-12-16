// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

public interface InnerQueuedObserverSupport<T>
{
    void innerNext(final InnerQueuedObserver<T> inner, final T value);
    
    void innerError(final InnerQueuedObserver<T> inner, final Throwable e);
    
    void innerComplete(final InnerQueuedObserver<T> inner);
    
    void drain();
}
