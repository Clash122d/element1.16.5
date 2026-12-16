// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.netty;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public final class CancelledSubscriber<T> implements Subscriber<T>
{
    @Override
    public void onSubscribe(final Subscription subscription) {
        if (subscription == null) {
            throw new NullPointerException("Null subscription");
        }
        subscription.cancel();
    }
    
    @Override
    public void onNext(final T t) {
    }
    
    @Override
    public void onError(final Throwable error) {
        if (error == null) {
            throw new NullPointerException("Null error published");
        }
    }
    
    @Override
    public void onComplete() {
    }
}
