// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxRepeat<T> extends InternalFluxOperator<T, T>
{
    final long times;
    
    FluxRepeat(final Flux<? extends T> source, final long times) {
        super(source);
        if (times <= 0L) {
            throw new IllegalArgumentException("times > 0 required");
        }
        this.times = times;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final RepeatSubscriber<T> parent = new RepeatSubscriber<T>((CorePublisher<? extends T>)this.source, actual, this.times + 1L);
        actual.onSubscribe(parent);
        if (!parent.isCancelled()) {
            parent.onComplete();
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
    
    static final class RepeatSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final CorePublisher<? extends T> source;
        long remaining;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<RepeatSubscriber> WIP;
        long produced;
        
        RepeatSubscriber(final CorePublisher<? extends T> source, final CoreSubscriber<? super T> actual, final long remaining) {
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
        public void onComplete() {
            final long r = this.remaining;
            if (r != Long.MAX_VALUE) {
                if (r == 0L) {
                    this.actual.onComplete();
                    return;
                }
                this.remaining = r - 1L;
            }
            this.resubscribe();
        }
        
        void resubscribe() {
            if (RepeatSubscriber.WIP.getAndIncrement(this) == 0) {
                while (!this.isCancelled()) {
                    final long c = this.produced;
                    if (c != 0L) {
                        this.produced = 0L;
                        this.produced(c);
                    }
                    this.source.subscribe(this);
                    if (RepeatSubscriber.WIP.decrementAndGet(this) == 0) {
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
            WIP = AtomicIntegerFieldUpdater.newUpdater(RepeatSubscriber.class, "wip");
        }
    }
}
