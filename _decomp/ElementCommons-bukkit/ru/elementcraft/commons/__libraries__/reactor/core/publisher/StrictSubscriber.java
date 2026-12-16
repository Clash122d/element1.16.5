// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class StrictSubscriber<T> implements Scannable, CoreSubscriber<T>, Subscription
{
    final Subscriber<? super T> actual;
    volatile Subscription s;
    static final AtomicReferenceFieldUpdater<StrictSubscriber, Subscription> S;
    volatile long requested;
    static final AtomicLongFieldUpdater<StrictSubscriber> REQUESTED;
    volatile int wip;
    static final AtomicIntegerFieldUpdater<StrictSubscriber> WIP;
    volatile Throwable error;
    static final AtomicReferenceFieldUpdater<StrictSubscriber, Throwable> ERROR;
    volatile boolean done;
    
    StrictSubscriber(final Subscriber<? super T> actual) {
        this.actual = actual;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (Operators.validate(this.s, s)) {
            this.actual.onSubscribe(this);
            if (Operators.setOnce(StrictSubscriber.S, this, s)) {
                final long r = StrictSubscriber.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    s.request(r);
                }
            }
        }
        else {
            this.onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }
    
    @Override
    public void onNext(final T t) {
        if (StrictSubscriber.WIP.get(this) == 0 && StrictSubscriber.WIP.compareAndSet(this, 0, 1)) {
            this.actual.onNext(t);
            if (StrictSubscriber.WIP.decrementAndGet(this) != 0) {
                final Throwable ex = Exceptions.terminate(StrictSubscriber.ERROR, this);
                if (ex != null) {
                    this.actual.onError(ex);
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.done = true;
        if (Exceptions.addThrowable(StrictSubscriber.ERROR, this, t)) {
            if (StrictSubscriber.WIP.getAndIncrement(this) == 0) {
                this.actual.onError(Exceptions.terminate(StrictSubscriber.ERROR, this));
            }
        }
        else {
            Operators.onErrorDropped(t, Context.empty());
        }
    }
    
    @Override
    public void onComplete() {
        this.done = true;
        if (StrictSubscriber.WIP.getAndIncrement(this) == 0) {
            final Throwable ex = Exceptions.terminate(StrictSubscriber.ERROR, this);
            if (ex != null) {
                this.actual.onError(ex);
            }
            else {
                this.actual.onComplete();
            }
        }
    }
    
    @Override
    public void request(final long n) {
        if (n <= 0L) {
            this.cancel();
            this.onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + n));
            return;
        }
        Subscription a = this.s;
        if (a != null) {
            a.request(n);
        }
        else {
            Operators.addCap(StrictSubscriber.REQUESTED, this, n);
            a = this.s;
            if (a != null) {
                final long r = StrictSubscriber.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    a.request(n);
                }
            }
        }
    }
    
    @Override
    public void cancel() {
        if (!this.done) {
            Operators.terminate(StrictSubscriber.S, this);
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.s;
        }
        if (key == Attr.CANCELLED) {
            return this.s == Operators.cancelledSubscription();
        }
        if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
            return this.requested;
        }
        if (key == Attr.ACTUAL) {
            return this.actual;
        }
        return null;
    }
    
    @Override
    public Context currentContext() {
        return Context.empty();
    }
    
    static {
        S = AtomicReferenceFieldUpdater.newUpdater(StrictSubscriber.class, Subscription.class, "s");
        REQUESTED = AtomicLongFieldUpdater.newUpdater(StrictSubscriber.class, "requested");
        WIP = AtomicIntegerFieldUpdater.newUpdater(StrictSubscriber.class, "wip");
        ERROR = AtomicReferenceFieldUpdater.newUpdater(StrictSubscriber.class, Throwable.class, "error");
    }
}
