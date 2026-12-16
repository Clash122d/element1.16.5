// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers;

public final class BlockingFirstObserver<T> extends BlockingBaseObserver<T>
{
    @Override
    public void onNext(final T t) {
        if (this.value == null) {
            this.value = t;
            this.upstream.dispose();
            this.countDown();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.value == null) {
            this.error = t;
        }
        this.countDown();
    }
}
