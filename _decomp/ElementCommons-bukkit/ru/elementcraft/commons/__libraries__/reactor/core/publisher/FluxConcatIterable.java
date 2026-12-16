// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxConcatIterable<T> extends Flux<T> implements SourceProducer<T>
{
    final Iterable<? extends Publisher<? extends T>> iterable;
    
    FluxConcatIterable(final Iterable<? extends Publisher<? extends T>> iterable) {
        this.iterable = Objects.requireNonNull(iterable, "iterable");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Iterator<? extends Publisher<? extends T>> it;
        try {
            it = Objects.requireNonNull(this.iterable.iterator(), "The Iterator returned is null");
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
            return;
        }
        final ConcatIterableSubscriber<T> parent = new ConcatIterableSubscriber<T>(actual, it);
        actual.onSubscribe(parent);
        if (!parent.isCancelled()) {
            parent.onComplete();
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ConcatIterableSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Iterator<? extends Publisher<? extends T>> it;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ConcatIterableSubscriber> WIP;
        long produced;
        
        ConcatIterableSubscriber(final CoreSubscriber<? super T> actual, final Iterator<? extends Publisher<? extends T>> it) {
            super(actual);
            this.it = it;
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext((Object)t);
        }
        
        @Override
        public void onComplete() {
            if (ConcatIterableSubscriber.WIP.getAndIncrement(this) == 0) {
                final Iterator<? extends Publisher<? extends T>> a = this.it;
                while (!this.isCancelled()) {
                    boolean b;
                    try {
                        b = a.hasNext();
                    }
                    catch (final Throwable e) {
                        this.onError(Operators.onOperatorError(this, e, this.actual.currentContext()));
                        return;
                    }
                    if (this.isCancelled()) {
                        return;
                    }
                    if (!b) {
                        this.actual.onComplete();
                        return;
                    }
                    Publisher<? extends T> p;
                    try {
                        p = Objects.requireNonNull((Publisher<? extends T>)this.it.next(), "The Publisher returned by the iterator is null");
                    }
                    catch (final Throwable e2) {
                        this.actual.onError(Operators.onOperatorError(this, e2, this.actual.currentContext()));
                        return;
                    }
                    if (this.isCancelled()) {
                        return;
                    }
                    final long c = this.produced;
                    if (c != 0L) {
                        this.produced = 0L;
                        this.produced(c);
                    }
                    p = Operators.toFluxOrMono(p);
                    p.subscribe(this);
                    if (this.isCancelled()) {
                        return;
                    }
                    if (ConcatIterableSubscriber.WIP.decrementAndGet(this) == 0) {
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
            WIP = AtomicIntegerFieldUpdater.newUpdater(ConcatIterableSubscriber.class, "wip");
        }
    }
}
