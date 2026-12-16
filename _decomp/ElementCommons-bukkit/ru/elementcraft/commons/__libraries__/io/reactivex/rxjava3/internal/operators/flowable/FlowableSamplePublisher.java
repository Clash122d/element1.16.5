// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableSamplePublisher<T> extends Flowable<T>
{
    final Publisher<T> source;
    final Publisher<?> other;
    final boolean emitLast;
    
    public FlowableSamplePublisher(final Publisher<T> source, final Publisher<?> other, final boolean emitLast) {
        this.source = source;
        this.other = other;
        this.emitLast = emitLast;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final SerializedSubscriber<T> serial = new SerializedSubscriber<T>(s);
        if (this.emitLast) {
            this.source.subscribe(new SampleMainEmitLast<Object>(serial, this.other));
        }
        else {
            this.source.subscribe(new SampleMainNoLast<Object>(serial, this.other));
        }
    }
    
    abstract static class SamplePublisherSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -3517602651313910099L;
        final Subscriber<? super T> downstream;
        final Publisher<?> sampler;
        final AtomicLong requested;
        final AtomicReference<Subscription> other;
        Subscription upstream;
        
        SamplePublisherSubscriber(final Subscriber<? super T> actual, final Publisher<?> other) {
            this.requested = new AtomicLong();
            this.other = new AtomicReference<Subscription>();
            this.downstream = actual;
            this.sampler = other;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                if (this.other.get() == null) {
                    this.sampler.subscribe(new SamplerSubscriber<Object>(this));
                    s.request(Long.MAX_VALUE);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.lazySet(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.completion();
        }
        
        void setOther(final Subscription o) {
            SubscriptionHelper.setOnce(this.other, o, Long.MAX_VALUE);
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            this.upstream.cancel();
        }
        
        public void error(final Throwable e) {
            this.upstream.cancel();
            this.downstream.onError(e);
        }
        
        public void complete() {
            this.upstream.cancel();
            this.completion();
        }
        
        void emit() {
            final T value = this.getAndSet(null);
            if (value != null) {
                final long r = this.requested.get();
                if (r != 0L) {
                    this.downstream.onNext(value);
                    BackpressureHelper.produced(this.requested, 1L);
                }
                else {
                    this.cancel();
                    this.downstream.onError(MissingBackpressureException.createDefault());
                }
            }
        }
        
        abstract void completion();
        
        abstract void run();
    }
    
    static final class SamplerSubscriber<T> implements FlowableSubscriber<Object>
    {
        final SamplePublisherSubscriber<T> parent;
        
        SamplerSubscriber(final SamplePublisherSubscriber<T> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.parent.setOther(s);
        }
        
        @Override
        public void onNext(final Object t) {
            this.parent.run();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.error(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.complete();
        }
    }
    
    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T>
    {
        private static final long serialVersionUID = -3029755663834015785L;
        
        SampleMainNoLast(final Subscriber<? super T> actual, final Publisher<?> other) {
            super(actual, other);
        }
        
        @Override
        void completion() {
            this.downstream.onComplete();
        }
        
        @Override
        void run() {
            this.emit();
        }
    }
    
    static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T>
    {
        private static final long serialVersionUID = -3029755663834015785L;
        final AtomicInteger wip;
        volatile boolean done;
        
        SampleMainEmitLast(final Subscriber<? super T> actual, final Publisher<?> other) {
            super(actual, other);
            this.wip = new AtomicInteger();
        }
        
        @Override
        void completion() {
            this.done = true;
            if (this.wip.getAndIncrement() == 0) {
                this.emit();
                this.downstream.onComplete();
            }
        }
        
        @Override
        void run() {
            if (this.wip.getAndIncrement() == 0) {
                do {
                    final boolean d = this.done;
                    this.emit();
                    if (d) {
                        this.downstream.onComplete();
                    }
                } while (this.wip.decrementAndGet() != 0);
            }
        }
    }
}
