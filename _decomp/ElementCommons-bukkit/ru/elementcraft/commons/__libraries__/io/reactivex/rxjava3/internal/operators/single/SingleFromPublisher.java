// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleFromPublisher<T> extends Single<T>
{
    final Publisher<? extends T> publisher;
    
    public SingleFromPublisher(final Publisher<? extends T> publisher) {
        this.publisher = publisher;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.publisher.subscribe(new ToSingleObserver<Object>(observer));
    }
    
    static final class ToSingleObserver<T> implements FlowableSubscriber<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        Subscription upstream;
        T value;
        boolean done;
        volatile boolean disposed;
        
        ToSingleObserver(final SingleObserver<? super T> downstream) {
            this.downstream = downstream;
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
            if (this.done) {
                return;
            }
            if (this.value != null) {
                this.upstream.cancel();
                this.done = true;
                this.value = null;
                this.downstream.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
            }
            else {
                this.value = t;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.value = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final T v = this.value;
            this.value = null;
            if (v == null) {
                this.downstream.onError(new NoSuchElementException("The source Publisher is empty"));
            }
            else {
                this.downstream.onSuccess(v);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.upstream.cancel();
        }
    }
}
