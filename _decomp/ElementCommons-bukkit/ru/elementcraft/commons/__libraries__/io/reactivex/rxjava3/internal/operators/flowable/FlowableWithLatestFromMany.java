// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableWithLatestFromMany<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    @Nullable
    final Publisher<?>[] otherArray;
    @Nullable
    final Iterable<? extends Publisher<?>> otherIterable;
    final Function<? super Object[], R> combiner;
    
    public FlowableWithLatestFromMany(@NonNull final Flowable<T> source, @NonNull final Publisher<?>[] otherArray, final Function<? super Object[], R> combiner) {
        super(source);
        this.otherArray = otherArray;
        this.otherIterable = null;
        this.combiner = combiner;
    }
    
    public FlowableWithLatestFromMany(@NonNull final Flowable<T> source, @NonNull final Iterable<? extends Publisher<?>> otherIterable, @NonNull final Function<? super Object[], R> combiner) {
        super(source);
        this.otherArray = null;
        this.otherIterable = otherIterable;
        this.combiner = combiner;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        Publisher<?>[] others = this.otherArray;
        int n = 0;
        Label_0100: {
            if (others == null) {
                others = new Publisher[8];
                try {
                    for (final Publisher<?> p : this.otherIterable) {
                        if (n == others.length) {
                            others = Arrays.copyOf(others, n + (n >> 1));
                        }
                        others[n++] = p;
                    }
                    break Label_0100;
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptySubscription.error(ex, s);
                    return;
                }
            }
            n = others.length;
        }
        if (n == 0) {
            new FlowableMap(this.source, new SingletonArrayFunc()).subscribeActual((Subscriber)s);
            return;
        }
        final WithLatestFromSubscriber<T, R> parent = new WithLatestFromSubscriber<T, R>(s, this.combiner, n);
        s.onSubscribe(parent);
        parent.subscribe(others, n);
        this.source.subscribe(parent);
    }
    
    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 1577321883966341961L;
        final Subscriber<? super R> downstream;
        final Function<? super Object[], R> combiner;
        final WithLatestInnerSubscriber[] subscribers;
        final AtomicReferenceArray<Object> values;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        final AtomicThrowable error;
        volatile boolean done;
        
        WithLatestFromSubscriber(final Subscriber<? super R> actual, final Function<? super Object[], R> combiner, final int n) {
            this.downstream = actual;
            this.combiner = combiner;
            final WithLatestInnerSubscriber[] s = new WithLatestInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                s[i] = new WithLatestInnerSubscriber(this, i);
            }
            this.subscribers = s;
            this.values = new AtomicReferenceArray<Object>(n);
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
            this.error = new AtomicThrowable();
        }
        
        void subscribe(final Publisher<?>[] others, final int n) {
            final WithLatestInnerSubscriber[] subscribers = this.subscribers;
            final AtomicReference<Subscription> upstream = this.upstream;
            for (int i = 0; i < n; ++i) {
                if (upstream.get() == SubscriptionHelper.CANCELLED) {
                    return;
                }
                others[i].subscribe(subscribers[i]);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t) && !this.done) {
                this.upstream.get().request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            final AtomicReferenceArray<Object> ara = this.values;
            final int n = ara.length();
            final Object[] objects = new Object[n + 1];
            objects[0] = t;
            for (int i = 0; i < n; ++i) {
                final Object o = ara.get(i);
                if (o == null) {
                    return false;
                }
                objects[i + 1] = o;
            }
            R v;
            try {
                v = Objects.requireNonNull(this.combiner.apply(objects), "The combiner returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.cancel();
                this.onError(ex);
                return false;
            }
            HalfSerializer.onNext(this.downstream, v, this, this.error);
            return true;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.cancelAllBut(-1);
            HalfSerializer.onError(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.cancelAllBut(-1);
                HalfSerializer.onComplete(this.downstream, this, this.error);
            }
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            for (final WithLatestInnerSubscriber s : this.subscribers) {
                s.dispose();
            }
        }
        
        void innerNext(final int index, final Object o) {
            this.values.set(index, o);
        }
        
        void innerError(final int index, final Throwable t) {
            this.done = true;
            SubscriptionHelper.cancel(this.upstream);
            this.cancelAllBut(index);
            HalfSerializer.onError(this.downstream, t, this, this.error);
        }
        
        void innerComplete(final int index, final boolean nonEmpty) {
            if (!nonEmpty) {
                this.done = true;
                SubscriptionHelper.cancel(this.upstream);
                this.cancelAllBut(index);
                HalfSerializer.onComplete(this.downstream, this, this.error);
            }
        }
        
        void cancelAllBut(final int index) {
            final WithLatestInnerSubscriber[] subscribers = this.subscribers;
            for (int i = 0; i < subscribers.length; ++i) {
                if (i != index) {
                    subscribers[i].dispose();
                }
            }
        }
    }
    
    static final class WithLatestInnerSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
    {
        private static final long serialVersionUID = 3256684027868224024L;
        final WithLatestFromSubscriber<?, ?> parent;
        final int index;
        boolean hasValue;
        
        WithLatestInnerSubscriber(final WithLatestFromSubscriber<?, ?> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.innerNext(this.index, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this.index, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index, this.hasValue);
        }
        
        void dispose() {
            SubscriptionHelper.cancel(this);
        }
    }
    
    final class SingletonArrayFunc implements Function<T, R>
    {
        @Override
        public R apply(final T t) throws Throwable {
            return Objects.requireNonNull(FlowableWithLatestFromMany.this.combiner.apply(new Object[] { t }), "The combiner returned a null value");
        }
    }
}
