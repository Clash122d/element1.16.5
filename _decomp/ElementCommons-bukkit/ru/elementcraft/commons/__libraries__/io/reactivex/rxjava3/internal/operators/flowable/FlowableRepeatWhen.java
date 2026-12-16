// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableRepeatWhen<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super Flowable<Object>, ? extends Publisher<?>> handler;
    
    public FlowableRepeatWhen(final Flowable<T> source, final Function<? super Flowable<Object>, ? extends Publisher<?>> handler) {
        super(source);
        this.handler = handler;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final SerializedSubscriber<T> z = new SerializedSubscriber<T>(s);
        final FlowableProcessor<Object> processor = UnicastProcessor.create(8).toSerialized();
        Publisher<?> when;
        try {
            when = Objects.requireNonNull((Publisher<?>)this.handler.apply(processor), "handler returned a null Publisher");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        final WhenReceiver<T, Object> receiver = new WhenReceiver<T, Object>((Publisher<T>)this.source);
        final RepeatWhenSubscriber<T> subscriber = new RepeatWhenSubscriber<T>(z, processor, receiver);
        s.onSubscribe(receiver.subscriber = (WhenSourceSubscriber<T, Object>)subscriber);
        when.subscribe(receiver);
        receiver.onNext(0);
    }
    
    static final class WhenReceiver<T, U> extends AtomicInteger implements FlowableSubscriber<Object>, Subscription
    {
        private static final long serialVersionUID = 2827772011130406689L;
        final Publisher<T> source;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        WhenSourceSubscriber<T, U> subscriber;
        
        WhenReceiver(final Publisher<T> source) {
            this.source = source;
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final Object t) {
            if (this.getAndIncrement() == 0) {
                while (this.upstream.get() != SubscriptionHelper.CANCELLED) {
                    this.source.subscribe(this.subscriber);
                    if (this.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.subscriber.cancel();
            this.subscriber.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.subscriber.cancel();
            this.subscriber.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
        }
    }
    
    abstract static class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -5604623027276966720L;
        protected final Subscriber<? super T> downstream;
        protected final FlowableProcessor<U> processor;
        protected final Subscription receiver;
        private long produced;
        
        WhenSourceSubscriber(final Subscriber<? super T> actual, final FlowableProcessor<U> processor, final Subscription receiver) {
            super(false);
            this.downstream = actual;
            this.processor = processor;
            this.receiver = receiver;
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            this.setSubscription(s);
        }
        
        @Override
        public final void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext(t);
        }
        
        protected final void again(final U signal) {
            this.setSubscription(EmptySubscription.INSTANCE);
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.receiver.request(1L);
            this.processor.onNext(signal);
        }
        
        @Override
        public final void cancel() {
            super.cancel();
            this.receiver.cancel();
        }
    }
    
    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object>
    {
        private static final long serialVersionUID = -2680129890138081029L;
        
        RepeatWhenSubscriber(final Subscriber<? super T> actual, final FlowableProcessor<Object> processor, final Subscription receiver) {
            super((Subscriber<? super Object>)actual, processor, receiver);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.receiver.cancel();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.again(0);
        }
    }
}
