// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;

public final class FlowableSkipWhile<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Predicate<? super T> predicate;
    
    public FlowableSkipWhile(final Flowable<T> source, final Predicate<? super T> predicate) {
        super(source);
        this.predicate = predicate;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new SkipWhileSubscriber<Object>((Subscriber<? super T>)s, (Predicate<? super T>)this.predicate));
    }
    
    static final class SkipWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        final Predicate<? super T> predicate;
        Subscription upstream;
        boolean notSkipping;
        
        SkipWhileSubscriber(final Subscriber<? super T> actual, final Predicate<? super T> predicate) {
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
        public void onNext(final T t) {
            if (this.notSkipping) {
                this.downstream.onNext(t);
            }
            else {
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.upstream.cancel();
                    this.downstream.onError(e);
                    return;
                }
                if (b) {
                    this.upstream.request(1L);
                }
                else {
                    this.notSkipping = true;
                    this.downstream.onNext(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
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
