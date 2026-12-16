// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class FlowableWithLatestFrom<T, U, R> extends AbstractFlowableWithUpstream<T, R>
{
    final BiFunction<? super T, ? super U, ? extends R> combiner;
    final Publisher<? extends U> other;
    
    public FlowableWithLatestFrom(final Flowable<T> source, final BiFunction<? super T, ? super U, ? extends R> combiner, final Publisher<? extends U> other) {
        super(source);
        this.combiner = combiner;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        final SerializedSubscriber<R> serial = new SerializedSubscriber<R>(s);
        final WithLatestFromSubscriber<T, U, R> wlf = new WithLatestFromSubscriber<T, U, R>(serial, this.combiner);
        serial.onSubscribe(wlf);
        this.other.subscribe(new FlowableWithLatestSubscriber(wlf));
        this.source.subscribe((FlowableSubscriber<? super T>)wlf);
    }
    
    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements ConditionalSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -312246233408980075L;
        final Subscriber<? super R> downstream;
        final BiFunction<? super T, ? super U, ? extends R> combiner;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        final AtomicReference<Subscription> other;
        
        WithLatestFromSubscriber(final Subscriber<? super R> actual, final BiFunction<? super T, ? super U, ? extends R> combiner) {
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
            this.other = new AtomicReference<Subscription>();
            this.downstream = actual;
            this.combiner = combiner;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.get().request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            final U u = this.get();
            if (u != null) {
                R r;
                try {
                    r = Objects.requireNonNull((R)this.combiner.apply((Object)t, (Object)u), "The combiner returned a null value");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.cancel();
                    this.downstream.onError(e);
                    return false;
                }
                this.downstream.onNext(r);
                return true;
            }
            return false;
        }
        
        @Override
        public void onError(final Throwable t) {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            this.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }
        
        public boolean setOther(final Subscription o) {
            return SubscriptionHelper.setOnce(this.other, o);
        }
        
        public void otherError(final Throwable e) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(e);
        }
    }
    
    final class FlowableWithLatestSubscriber implements FlowableSubscriber<U>
    {
        private final WithLatestFromSubscriber<T, U, R> wlf;
        
        FlowableWithLatestSubscriber(final WithLatestFromSubscriber<T, U, R> wlf) {
            this.wlf = wlf;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.wlf.setOther(s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final U t) {
            this.wlf.lazySet((U)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.wlf.otherError(t);
        }
        
        @Override
        public void onComplete() {
        }
    }
}
