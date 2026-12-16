// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class FlowableReduceSeedSingle<T, R> extends Single<R>
{
    final Publisher<T> source;
    final R seed;
    final BiFunction<R, ? super T, R> reducer;
    
    public FlowableReduceSeedSingle(final Publisher<T> source, final R seed, final BiFunction<R, ? super T, R> reducer) {
        this.source = source;
        this.seed = seed;
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> observer) {
        this.source.subscribe(new ReduceSeedObserver<Object, Object>(observer, this.reducer, this.seed));
    }
    
    static final class ReduceSeedObserver<T, R> implements FlowableSubscriber<T>, Disposable
    {
        final SingleObserver<? super R> downstream;
        final BiFunction<R, ? super T, R> reducer;
        R value;
        Subscription upstream;
        
        ReduceSeedObserver(final SingleObserver<? super R> actual, final BiFunction<R, ? super T, R> reducer, final R value) {
            this.downstream = actual;
            this.value = value;
            this.reducer = reducer;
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
        public void onNext(final T value) {
            final R v = this.value;
            if (v != null) {
                try {
                    this.value = Objects.requireNonNull(this.reducer.apply(v, value), "The reducer returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.onError(ex);
                }
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.value != null) {
                this.value = null;
                this.upstream = SubscriptionHelper.CANCELLED;
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            final R v = this.value;
            if (v != null) {
                this.value = null;
                this.upstream = SubscriptionHelper.CANCELLED;
                this.downstream.onSuccess(v);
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
