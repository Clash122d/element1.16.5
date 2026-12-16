// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.Objects;
import java.util.function.BinaryOperator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class ParallelCollector<T, A, R> extends Flowable<R>
{
    final ParallelFlowable<? extends T> source;
    final Collector<T, A, R> collector;
    
    public ParallelCollector(final ParallelFlowable<? extends T> source, final Collector<T, A, R> collector) {
        this.source = source;
        this.collector = collector;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        ParallelCollectorSubscriber<T, A, R> parent;
        try {
            parent = new ParallelCollectorSubscriber<T, A, R>(s, this.source.parallelism(), this.collector);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        s.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    static final class ParallelCollectorSubscriber<T, A, R> extends DeferredScalarSubscription<R>
    {
        private static final long serialVersionUID = -5370107872170712765L;
        final ParallelCollectorInnerSubscriber<T, A, R>[] subscribers;
        final AtomicReference<SlotPair<A>> current;
        final AtomicInteger remaining;
        final AtomicThrowable error;
        final Function<A, R> finisher;
        
        ParallelCollectorSubscriber(final Subscriber<? super R> subscriber, final int n, final Collector<T, A, R> collector) {
            super(subscriber);
            this.current = new AtomicReference<SlotPair<A>>();
            this.remaining = new AtomicInteger();
            this.error = new AtomicThrowable();
            this.finisher = collector.finisher();
            final ParallelCollectorInnerSubscriber<T, A, R>[] a = new ParallelCollectorInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new ParallelCollectorInnerSubscriber<T, A, R>(this, collector.supplier().get(), collector.accumulator(), collector.combiner());
            }
            this.subscribers = a;
            this.remaining.lazySet(n);
        }
        
        SlotPair<A> addValue(final A value) {
            SlotPair<A> curr;
            int c;
            while (true) {
                curr = this.current.get();
                if (curr == null) {
                    curr = new SlotPair<A>();
                    if (!this.current.compareAndSet(null, curr)) {
                        continue;
                    }
                }
                c = curr.tryAcquireSlot();
                if (c >= 0) {
                    break;
                }
                this.current.compareAndSet(curr, null);
            }
            if (c == 0) {
                curr.first = value;
            }
            else {
                curr.second = value;
            }
            if (curr.releaseSlot()) {
                this.current.compareAndSet(curr, null);
                return curr;
            }
            return null;
        }
        
        @Override
        public void cancel() {
            for (final ParallelCollectorInnerSubscriber<T, A, R> inner : this.subscribers) {
                inner.cancel();
            }
        }
        
        void innerError(final Throwable ex) {
            if (this.error.compareAndSet(null, ex)) {
                this.cancel();
                this.downstream.onError(ex);
            }
            else if (ex != this.error.get()) {
                RxJavaPlugins.onError(ex);
            }
        }
        
        void innerComplete(A value, final BinaryOperator<A> combiner) {
            while (true) {
                final SlotPair<A> sp = this.addValue(value);
                if (sp == null) {
                    break;
                }
                try {
                    value = combiner.apply(sp.first, sp.second);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.innerError(ex);
                    return;
                }
            }
            if (this.remaining.decrementAndGet() == 0) {
                final SlotPair<A> sp = this.current.get();
                this.current.lazySet(null);
                R result;
                try {
                    result = Objects.requireNonNull(this.finisher.apply(sp.first), "The finisher returned a null value");
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    this.innerError(ex2);
                    return;
                }
                this.complete(result);
            }
        }
    }
    
    static final class ParallelCollectorInnerSubscriber<T, A, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -7954444275102466525L;
        final ParallelCollectorSubscriber<T, A, R> parent;
        final BiConsumer<A, T> accumulator;
        final BinaryOperator<A> combiner;
        A container;
        boolean done;
        
        ParallelCollectorInnerSubscriber(final ParallelCollectorSubscriber<T, A, R> parent, final A container, final BiConsumer<A, T> accumulator, final BinaryOperator<A> combiner) {
            this.parent = parent;
            this.accumulator = accumulator;
            this.combiner = combiner;
            this.container = container;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done) {
                try {
                    this.accumulator.accept(this.container, t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.get().cancel();
                    this.onError(ex);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.container = null;
            this.done = true;
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                final A v = this.container;
                this.container = null;
                this.done = true;
                this.parent.innerComplete(v, this.combiner);
            }
        }
        
        void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }
    
    static final class SlotPair<T> extends AtomicInteger
    {
        private static final long serialVersionUID = 473971317683868662L;
        T first;
        T second;
        final AtomicInteger releaseIndex;
        
        SlotPair() {
            this.releaseIndex = new AtomicInteger();
        }
        
        int tryAcquireSlot() {
            while (true) {
                final int acquired = this.get();
                if (acquired >= 2) {
                    return -1;
                }
                if (this.compareAndSet(acquired, acquired + 1)) {
                    return acquired;
                }
            }
        }
        
        boolean releaseSlot() {
            return this.releaseIndex.incrementAndGet() == 2;
        }
    }
}
