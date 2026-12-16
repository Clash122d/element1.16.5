// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class FlowableOnErrorComplete<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Predicate<? super Throwable> predicate;
    
    public FlowableOnErrorComplete(final Flowable<T> source, final Predicate<? super Throwable> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> observer) {
        this.source.subscribe(new OnErrorCompleteSubscriber<Object>((Subscriber<? super T>)observer, this.predicate));
    }
    
    public static final class OnErrorCompleteSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        final Predicate<? super Throwable> predicate;
        Subscription upstream;
        
        public OnErrorCompleteSubscriber(final Subscriber<? super T> actual, final Predicate<? super Throwable> predicate) {
            this.downstream = actual;
            this.predicate = predicate;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            this.downstream.onNext(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            boolean b;
            try {
                b = this.predicate.test(e);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { e, ex }));
                return;
            }
            if (b) {
                this.downstream.onComplete();
            }
            else {
                this.downstream.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
    }
}
