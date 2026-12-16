// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromPublisher<T> extends Observable<T>
{
    final Publisher<? extends T> source;
    
    public ObservableFromPublisher(final Publisher<? extends T> publisher) {
        this.source = publisher;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> o) {
        this.source.subscribe(new PublisherSubscriber<Object>(o));
    }
    
    static final class PublisherSubscriber<T> implements FlowableSubscriber<T>, Disposable
    {
        final Observer<? super T> downstream;
        Subscription upstream;
        
        PublisherSubscriber(final Observer<? super T> o) {
            this.downstream = o;
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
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
        public void dispose() {
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream == SubscriptionHelper.CANCELLED;
        }
    }
}
