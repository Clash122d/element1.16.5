// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class SingleFlatMapPublisher<T, R> extends Flowable<R>
{
    final SingleSource<T> source;
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    
    public SingleFlatMapPublisher(final SingleSource<T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> downstream) {
        this.source.subscribe(new SingleFlatMapPublisherObserver<Object, Object>(downstream, this.mapper));
    }
    
    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements SingleObserver<S>, FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 7759721921468635667L;
        final Subscriber<? super T> downstream;
        final Function<? super S, ? extends Publisher<? extends T>> mapper;
        final AtomicReference<Subscription> parent;
        Disposable disposable;
        
        SingleFlatMapPublisherObserver(final Subscriber<? super T> actual, final Function<? super S, ? extends Publisher<? extends T>> mapper) {
            this.downstream = actual;
            this.mapper = mapper;
            this.parent = new AtomicReference<Subscription>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.disposable = d;
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void onSuccess(final S value) {
            Publisher<? extends T> f;
            try {
                f = Objects.requireNonNull((Publisher<? extends T>)this.mapper.apply(value), "the mapper returned a null Publisher");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            if (this.parent.get() != SubscriptionHelper.CANCELLED) {
                f.subscribe(this);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.parent, this, s);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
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
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.parent, this, n);
        }
        
        @Override
        public void cancel() {
            this.disposable.dispose();
            SubscriptionHelper.cancel(this.parent);
        }
    }
}
