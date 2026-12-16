// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelGroup<T> extends Flux<GroupedFlux<Integer, T>> implements Scannable, Fuseable
{
    final ParallelFlux<? extends T> source;
    
    ParallelGroup(final ParallelFlux<? extends T> source) {
        this.source = ParallelFlux.from(source);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super GroupedFlux<Integer, T>> actual) {
        final int n = this.source.parallelism();
        final ParallelInnerGroup<T>[] groups = new ParallelInnerGroup[n];
        for (int i = 0; i < n; ++i) {
            groups[i] = new ParallelInnerGroup<T>(i);
        }
        FluxArray.subscribe((CoreSubscriber<? super ParallelInnerGroup<T>>)actual, groups);
        this.source.subscribe(groups);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static final class ParallelInnerGroup<T> extends GroupedFlux<Integer, T> implements InnerOperator<T, T>
    {
        final int key;
        volatile int once;
        static final AtomicIntegerFieldUpdater<ParallelInnerGroup> ONCE;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ParallelInnerGroup, Subscription> S;
        volatile long requested;
        static final AtomicLongFieldUpdater<ParallelInnerGroup> REQUESTED;
        CoreSubscriber<? super T> actual;
        
        ParallelInnerGroup(final int key) {
            this.key = key;
        }
        
        @Override
        public Integer key() {
            return this.key;
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            if (ParallelInnerGroup.ONCE.compareAndSet(this, 0, 1)) {
                (this.actual = actual).onSubscribe(this);
            }
            else {
                Operators.error(actual, new IllegalStateException("This ParallelGroup can be subscribed to at most once."));
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(ParallelInnerGroup.S, this, s)) {
                final long r = ParallelInnerGroup.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    s.request(r);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Subscription a = this.s;
                if (a == null) {
                    Operators.addCap(ParallelInnerGroup.REQUESTED, this, n);
                    a = this.s;
                    if (a != null) {
                        final long r = ParallelInnerGroup.REQUESTED.getAndSet(this, 0L);
                        if (r != 0L) {
                            a.request(n);
                        }
                    }
                }
                else {
                    a.request(n);
                }
            }
        }
        
        @Override
        public void cancel() {
            Operators.terminate(ParallelInnerGroup.S, this);
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(ParallelInnerGroup.class, "once");
            S = AtomicReferenceFieldUpdater.newUpdater(ParallelInnerGroup.class, Subscription.class, "s");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ParallelInnerGroup.class, "requested");
        }
    }
}
