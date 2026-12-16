// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;

public enum EmptySubscription implements QueueSubscription<Object>
{
    INSTANCE;
    
    @Override
    public void request(final long n) {
        SubscriptionHelper.validate(n);
    }
    
    @Override
    public void cancel() {
    }
    
    @Override
    public String toString() {
        return "EmptySubscription";
    }
    
    public static void error(final Throwable e, final Subscriber<?> s) {
        s.onSubscribe(EmptySubscription.INSTANCE);
        s.onError(e);
    }
    
    public static void complete(final Subscriber<?> s) {
        s.onSubscribe(EmptySubscription.INSTANCE);
        s.onComplete();
    }
    
    @Nullable
    @Override
    public Object poll() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public void clear() {
    }
    
    @Override
    public int requestFusion(final int mode) {
        return mode & 0x2;
    }
    
    @Override
    public boolean offer(final Object value) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public boolean offer(final Object v1, final Object v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
