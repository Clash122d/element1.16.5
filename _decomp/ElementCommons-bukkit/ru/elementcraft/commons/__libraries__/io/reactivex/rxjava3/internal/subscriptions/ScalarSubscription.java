// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import java.util.concurrent.atomic.AtomicInteger;

public final class ScalarSubscription<T> extends AtomicInteger implements QueueSubscription<T>
{
    private static final long serialVersionUID = -3830916580126663321L;
    final T value;
    final Subscriber<? super T> subscriber;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    static final int CANCELLED = 2;
    
    public ScalarSubscription(final Subscriber<? super T> subscriber, final T value) {
        this.subscriber = subscriber;
        this.value = value;
    }
    
    @Override
    public void request(final long n) {
        if (!SubscriptionHelper.validate(n)) {
            return;
        }
        if (this.compareAndSet(0, 1)) {
            final Subscriber<? super T> s = this.subscriber;
            s.onNext(this.value);
            if (this.get() != 2) {
                s.onComplete();
            }
        }
    }
    
    @Override
    public void cancel() {
        this.lazySet(2);
    }
    
    public boolean isCancelled() {
        return this.get() == 2;
    }
    
    @Override
    public boolean offer(final T e) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public boolean offer(final T v1, final T v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Nullable
    @Override
    public T poll() {
        if (this.get() == 0) {
            this.lazySet(1);
            return this.value;
        }
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return this.get() != 0;
    }
    
    @Override
    public void clear() {
        this.lazySet(1);
    }
    
    @Override
    public int requestFusion(final int mode) {
        return mode & 0x1;
    }
}
