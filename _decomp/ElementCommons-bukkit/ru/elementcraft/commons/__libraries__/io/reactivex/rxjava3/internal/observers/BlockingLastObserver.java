// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

public final class BlockingLastObserver<T> extends BlockingBaseObserver<T>
{
    @Override
    public void onNext(final T t) {
        this.value = t;
    }
    
    @Override
    public void onError(final Throwable t) {
        this.value = null;
        this.error = t;
        this.countDown();
    }
}
