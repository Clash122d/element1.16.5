// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableTimeout<T, U, V> extends AbstractFlowableWithUpstream<T, T>
{
    final Publisher<U> firstTimeoutIndicator;
    final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator;
    final Publisher<? extends T> other;
    
    public FlowableTimeout(final Flowable<T> source, final Publisher<U> firstTimeoutIndicator, final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator, final Publisher<? extends T> other) {
        super(source);
        this.firstTimeoutIndicator = firstTimeoutIndicator;
        this.itemTimeoutIndicator = itemTimeoutIndicator;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (this.other == null) {
            final TimeoutSubscriber<T> parent = new TimeoutSubscriber<T>(s, this.itemTimeoutIndicator);
            s.onSubscribe(parent);
            parent.startFirstTimeout(this.firstTimeoutIndicator);
            this.source.subscribe((FlowableSubscriber<? super T>)parent);
        }
        else {
            final TimeoutFallbackSubscriber<T> parent2 = new TimeoutFallbackSubscriber<T>(s, this.itemTimeoutIndicator, this.other);
            s.onSubscribe(parent2);
            parent2.startFirstTimeout(this.firstTimeoutIndicator);
            this.source.subscribe((FlowableSubscriber<? super T>)parent2);
        }
    }
    
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSelectorSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Subscriber<? super T> downstream;
        final Function<? super T, ? extends Publisher<?>> itemTimeoutIndicator;
        final SequentialDisposable task;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        
        TimeoutSubscriber(final Subscriber<? super T> actual, final Function<? super T, ? extends Publisher<?>> itemTimeoutIndicator) {
            this.downstream = actual;
            this.itemTimeoutIndicator = itemTimeoutIndicator;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.get();
            if (idx == Long.MAX_VALUE || !this.compareAndSet(idx, idx + 1L)) {
                return;
            }
            final Disposable d = this.task.get();
            if (d != null) {
                d.dispose();
            }
            this.downstream.onNext(t);
            Publisher<?> itemTimeoutPublisher;
            try {
                itemTimeoutPublisher = Objects.requireNonNull((Publisher<?>)this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.get().cancel();
                this.getAndSet(Long.MAX_VALUE);
                this.downstream.onError(ex);
                return;
            }
            final TimeoutConsumer consumer = new TimeoutConsumer(idx + 1L, this);
            if (this.task.replace(consumer)) {
                itemTimeoutPublisher.subscribe(consumer);
            }
        }
        
        void startFirstTimeout(final Publisher<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                final TimeoutConsumer consumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(consumer)) {
                    firstTimeoutIndicator.subscribe(consumer);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(new TimeoutException());
            }
        }
        
        @Override
        public void onTimeoutError(final long idx, final Throwable ex) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.task.dispose();
        }
    }
    
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSelectorSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Subscriber<? super T> downstream;
        final Function<? super T, ? extends Publisher<?>> itemTimeoutIndicator;
        final SequentialDisposable task;
        final AtomicReference<Subscription> upstream;
        final AtomicLong index;
        Publisher<? extends T> fallback;
        long consumed;
        
        TimeoutFallbackSubscriber(final Subscriber<? super T> actual, final Function<? super T, ? extends Publisher<?>> itemTimeoutIndicator, final Publisher<? extends T> fallback) {
            super(true);
            this.downstream = actual;
            this.itemTimeoutIndicator = itemTimeoutIndicator;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Subscription>();
            this.fallback = fallback;
            this.index = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                this.setSubscription(s);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.index.get();
            if (idx == Long.MAX_VALUE || !this.index.compareAndSet(idx, idx + 1L)) {
                return;
            }
            final Disposable d = this.task.get();
            if (d != null) {
                d.dispose();
            }
            ++this.consumed;
            this.downstream.onNext(t);
            Publisher<?> itemTimeoutPublisher;
            try {
                itemTimeoutPublisher = Objects.requireNonNull((Publisher<?>)this.itemTimeoutIndicator.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.get().cancel();
                this.index.getAndSet(Long.MAX_VALUE);
                this.downstream.onError(ex);
                return;
            }
            final TimeoutConsumer consumer = new TimeoutConsumer(idx + 1L, this);
            if (this.task.replace(consumer)) {
                itemTimeoutPublisher.subscribe(consumer);
            }
        }
        
        void startFirstTimeout(final Publisher<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                final TimeoutConsumer consumer = new TimeoutConsumer(0L, this);
                if (this.task.replace(consumer)) {
                    firstTimeoutIndicator.subscribe(consumer);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.task.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.task.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                final Publisher<? extends T> f = this.fallback;
                this.fallback = null;
                final long c = this.consumed;
                if (c != 0L) {
                    this.produced(c);
                }
                f.subscribe(new FlowableTimeoutTimed.FallbackSubscriber<Object>(this.downstream, this));
            }
        }
        
        @Override
        public void onTimeoutError(final long idx, final Throwable ex) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.task.dispose();
        }
    }
    
    static final class TimeoutConsumer extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable
    {
        private static final long serialVersionUID = 8708641127342403073L;
        final TimeoutSelectorSupport parent;
        final long idx;
        
        TimeoutConsumer(final long idx, final TimeoutSelectorSupport parent) {
            this.idx = idx;
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            final Subscription upstream = this.get();
            if (upstream != SubscriptionHelper.CANCELLED) {
                upstream.cancel();
                ((AtomicReference<SubscriptionHelper>)this).lazySet(SubscriptionHelper.CANCELLED);
                this.parent.onTimeout(this.idx);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get() != SubscriptionHelper.CANCELLED) {
                ((AtomicReference<SubscriptionHelper>)this).lazySet(SubscriptionHelper.CANCELLED);
                this.parent.onTimeoutError(this.idx, t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.get() != SubscriptionHelper.CANCELLED) {
                ((AtomicReference<SubscriptionHelper>)this).lazySet(SubscriptionHelper.CANCELLED);
                this.parent.onTimeout(this.idx);
            }
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
    }
    
    interface TimeoutSelectorSupport extends FlowableTimeoutTimed.TimeoutSupport
    {
        void onTimeoutError(final long idx, final Throwable ex);
    }
}
