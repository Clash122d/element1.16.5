// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R>
{
    protected final Subscriber<? super R> downstream;
    protected Subscription upstream;
    protected QueueSubscription<T> qs;
    protected boolean done;
    protected int sourceMode;
    
    public BasicFuseableSubscriber(final Subscriber<? super R> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.validate(this.upstream, s)) {
            this.upstream = s;
            if (s instanceof QueueSubscription) {
                this.qs = (QueueSubscription)s;
            }
            if (this.beforeDownstream()) {
                this.downstream.onSubscribe(this);
                this.afterDownstream();
            }
        }
    }
    
    protected boolean beforeDownstream() {
        return true;
    }
    
    protected void afterDownstream() {
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.done = true;
        this.downstream.onError(t);
    }
    
    protected final void fail(final Throwable t) {
        Exceptions.throwIfFatal(t);
        this.upstream.cancel();
        this.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.downstream.onComplete();
    }
    
    protected final int transitiveBoundaryFusion(final int mode) {
        final QueueSubscription<T> qs = this.qs;
        if (qs != null && (mode & 0x4) == 0x0) {
            final int m = qs.requestFusion(mode);
            if (m != 0) {
                this.sourceMode = m;
            }
            return m;
        }
        return 0;
    }
    
    @Override
    public void request(final long n) {
        this.upstream.request(n);
    }
    
    @Override
    public void cancel() {
        this.upstream.cancel();
    }
    
    @Override
    public boolean isEmpty() {
        return this.qs.isEmpty();
    }
    
    @Override
    public void clear() {
        this.qs.clear();
    }
    
    @Override
    public final boolean offer(final R e) {
        throw new UnsupportedOperationException("Should not be called!");
    }
    
    @Override
    public final boolean offer(final R v1, final R v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
