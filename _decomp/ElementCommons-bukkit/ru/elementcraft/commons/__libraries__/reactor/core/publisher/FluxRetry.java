// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxRetry<T> extends InternalFluxOperator<T, T>
{
    final long times;
    
    FluxRetry(final Flux<? extends T> source, final long times) {
        super(source);
        if (times < 0L) {
            throw new IllegalArgumentException("times >= 0 required but it was " + times);
        }
        this.times = times;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final RetrySubscriber<T> parent = new RetrySubscriber<T>((CorePublisher<? extends T>)this.source, actual, this.times);
        actual.onSubscribe(parent);
        if (!parent.isCancelled()) {
            parent.resubscribe();
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RetrySubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final CorePublisher<? extends T> source;
        long remaining;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<RetrySubscriber> WIP;
        long produced;
        
        RetrySubscriber(final CorePublisher<? extends T> source, final CoreSubscriber<? super T> actual, final long remaining) {
            super(actual);
            this.source = source;
            this.remaining = remaining;
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext((Object)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            final long r = this.remaining;
            if (r != Long.MAX_VALUE) {
                if (r == 0L) {
                    this.actual.onError(t);
                    return;
                }
                this.remaining = r - 1L;
            }
            this.resubscribe();
        }
        
        void resubscribe() {
            if (RetrySubscriber.WIP.getAndIncrement(this) == 0) {
                while (!this.isCancelled()) {
                    final long c = this.produced;
                    if (c != 0L) {
                        this.produced = 0L;
                        this.produced(c);
                    }
                    this.source.subscribe(Operators.restoreContextOnSubscriberIfPublisherNonInternal(this.source, (CoreSubscriber<? super T>)this));
                    if (RetrySubscriber.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(RetrySubscriber.class, "wip");
        }
    }
}
