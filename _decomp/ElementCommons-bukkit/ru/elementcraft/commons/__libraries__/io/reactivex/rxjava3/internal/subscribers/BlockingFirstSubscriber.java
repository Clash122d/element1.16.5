// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;

public final class BlockingFirstSubscriber<T> extends BlockingBaseSubscriber<T>
{
    @Override
    public void onNext(final T t) {
        if (this.value == null) {
            this.value = t;
            this.upstream.cancel();
            this.countDown();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.value == null) {
            this.error = t;
        }
        else {
            RxJavaPlugins.onError(t);
        }
        this.countDown();
    }
}
