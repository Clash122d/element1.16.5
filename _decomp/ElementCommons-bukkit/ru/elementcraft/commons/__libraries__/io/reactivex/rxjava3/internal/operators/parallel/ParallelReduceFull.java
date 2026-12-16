// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class ParallelReduceFull<T> extends Flowable<T>
{
    final ParallelFlowable<? extends T> source;
    final BiFunction<T, T, T> reducer;
    
    public ParallelReduceFull(final ParallelFlowable<? extends T> source, final BiFunction<T, T, T> reducer) {
        this.source = source;
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final ParallelReduceFullMainSubscriber<T> parent = new ParallelReduceFullMainSubscriber<T>(s, this.source.parallelism(), this.reducer);
        s.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T>
    {
        private static final long serialVersionUID = -5370107872170712765L;
        final ParallelReduceFullInnerSubscriber<T>[] subscribers;
        final BiFunction<T, T, T> reducer;
        final AtomicReference<SlotPair<T>> current;
        final AtomicInteger remaining;
        final AtomicThrowable error;
        
        ParallelReduceFullMainSubscriber(final Subscriber<? super T> subscriber, final int n, final BiFunction<T, T, T> reducer) {
            super(subscriber);
            this.current = new AtomicReference<SlotPair<T>>();
            this.remaining = new AtomicInteger();
            this.error = new AtomicThrowable();
            final ParallelReduceFullInnerSubscriber<T>[] a = new ParallelReduceFullInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new ParallelReduceFullInnerSubscriber<T>(this, reducer);
            }
            this.subscribers = a;
            this.reducer = reducer;
            this.remaining.lazySet(n);
        }
        
        SlotPair<T> addValue(final T value) {
            SlotPair<T> curr;
            int c;
            while (true) {
                curr = this.current.get();
                if (curr == null) {
                    curr = new SlotPair<T>();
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
            for (final ParallelReduceFullInnerSubscriber<T> inner : this.subscribers) {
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
        
        void innerComplete(T value) {
            if (value != null) {
                while (true) {
                    final SlotPair<T> sp = this.addValue(value);
                    if (sp == null) {
                        break;
                    }
                    try {
                        value = Objects.requireNonNull(this.reducer.apply(sp.first, sp.second), "The reducer returned a null value");
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.innerError(ex);
                        return;
                    }
                }
            }
            if (this.remaining.decrementAndGet() == 0) {
                final SlotPair<T> sp = this.current.get();
                this.current.lazySet(null);
                if (sp != null) {
                    this.complete(sp.first);
                }
                else {
                    this.downstream.onComplete();
                }
            }
        }
    }
    
    static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -7954444275102466525L;
        final ParallelReduceFullMainSubscriber<T> parent;
        final BiFunction<T, T, T> reducer;
        T value;
        boolean done;
        
        ParallelReduceFullInnerSubscriber(final ParallelReduceFullMainSubscriber<T> parent, final BiFunction<T, T, T> reducer) {
            this.parent = parent;
            this.reducer = reducer;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done) {
                T v = this.value;
                if (v == null) {
                    this.value = t;
                }
                else {
                    try {
                        v = Objects.requireNonNull(this.reducer.apply(v, t), "The reducer returned a null value");
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.get().cancel();
                        this.onError(ex);
                        return;
                    }
                    this.value = v;
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.parent.innerComplete(this.value);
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
