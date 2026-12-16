// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromObservable<T> extends Flowable<T>
{
    private final ObservableSource<T> upstream;
    
    public FlowableFromObservable(final ObservableSource<T> upstream) {
        this.upstream = upstream;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.upstream.subscribe(new SubscriberObserver<Object>(s));
    }
    
    static final class SubscriberObserver<T> implements Observer<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        Disposable upstream;
        
        SubscriberObserver(final Subscriber<? super T> s) {
            this.downstream = s;
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onNext(final T value) {
            this.downstream.onNext(value);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.upstream = d;
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void cancel() {
            this.upstream.dispose();
        }
        
        @Override
        public void request(final long n) {
        }
    }
}
