// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class FlowableLastSingle<T> extends Single<T>
{
    final Publisher<T> source;
    final T defaultItem;
    
    public FlowableLastSingle(final Publisher<T> source, final T defaultItem) {
        this.source = source;
        this.defaultItem = defaultItem;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new LastSubscriber<Object>(observer, this.defaultItem));
    }
    
    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        final T defaultItem;
        Subscription upstream;
        T item;
        
        LastSubscriber(final SingleObserver<? super T> actual, final T defaultItem) {
            this.downstream = actual;
            this.defaultItem = defaultItem;
        }
        
        @Override
        public void dispose() {
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream == SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.item = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.upstream = SubscriptionHelper.CANCELLED;
            this.item = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.upstream = SubscriptionHelper.CANCELLED;
            T v = this.item;
            if (v != null) {
                this.item = null;
                this.downstream.onSuccess(v);
            }
            else {
                v = this.defaultItem;
                if (v != null) {
                    this.downstream.onSuccess(v);
                }
                else {
                    this.downstream.onError(new NoSuchElementException());
                }
            }
        }
    }
}
