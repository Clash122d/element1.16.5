// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxLimitRequest<T> extends InternalFluxOperator<T, T>
{
    final long cap;
    
    FluxLimitRequest(final Flux<T> flux, final long cap) {
        super(flux);
        if (cap < 0L) {
            throw new IllegalArgumentException("cap >= 0 required but it was " + cap);
        }
        this.cap = cap;
    }
    
    @Nullable
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (this.cap == 0L) {
            Operators.complete(actual);
            return null;
        }
        return new FluxLimitRequestSubscriber<Object>(actual, this.cap);
    }
    
    @Override
    public int getPrefetch() {
        return 0;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
            return this.cap;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static class FluxLimitRequestSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        Subscription parent;
        long toProduce;
        boolean done;
        volatile long requestRemaining;
        static final AtomicLongFieldUpdater<FluxLimitRequestSubscriber> REQUEST_REMAINING;
        
        FluxLimitRequestSubscriber(final CoreSubscriber<? super T> actual, final long cap) {
            this.actual = actual;
            this.toProduce = cap;
            this.requestRemaining = cap;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long r = this.toProduce;
            if (r > 0L) {
                r = (this.toProduce = r - 1L);
                this.actual.onNext(t);
                if (r == 0L) {
                    this.done = true;
                    this.parent.cancel();
                    this.actual.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (this.done) {
                Operators.onErrorDropped(throwable, this.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(throwable);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.parent, s)) {
                this.parent = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void request(final long l) {
            long r;
            long newRequest;
            long u;
            do {
                r = this.requestRemaining;
                if (r <= l) {
                    newRequest = r;
                }
                else {
                    newRequest = l;
                }
                u = r - newRequest;
            } while (!FluxLimitRequestSubscriber.REQUEST_REMAINING.compareAndSet(this, r, u));
            if (newRequest != 0L) {
                this.parent.request(newRequest);
            }
        }
        
        @Override
        public void cancel() {
            this.parent.cancel();
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUEST_REMAINING = AtomicLongFieldUpdater.newUpdater(FluxLimitRequestSubscriber.class, "requestRemaining");
        }
    }
}
