// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableDematerialize<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends Notification<R>> selector;
    
    public FlowableDematerialize(final Flowable<T> source, final Function<? super T, ? extends Notification<R>> selector) {
        super(source);
        this.selector = selector;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> subscriber) {
        this.source.subscribe(new DematerializeSubscriber<Object, Object>(subscriber, this.selector));
    }
    
    static final class DematerializeSubscriber<T, R> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Notification<R>> selector;
        boolean done;
        Subscription upstream;
        
        DematerializeSubscriber(final Subscriber<? super R> downstream, final Function<? super T, ? extends Notification<R>> selector) {
            this.downstream = downstream;
            this.selector = selector;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T item) {
            if (this.done) {
                if (item instanceof Notification) {
                    final Notification<?> notification = (Notification<?>)item;
                    if (notification.isOnError()) {
                        RxJavaPlugins.onError(notification.getError());
                    }
                }
                return;
            }
            Notification<R> notification2;
            try {
                notification2 = Objects.requireNonNull((Notification<R>)this.selector.apply(item), "The selector returned a null Notification");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            if (notification2.isOnError()) {
                this.upstream.cancel();
                this.onError(notification2.getError());
            }
            else if (notification2.isOnComplete()) {
                this.upstream.cancel();
                this.onComplete();
            }
            else {
                this.downstream.onNext(notification2.getValue());
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
