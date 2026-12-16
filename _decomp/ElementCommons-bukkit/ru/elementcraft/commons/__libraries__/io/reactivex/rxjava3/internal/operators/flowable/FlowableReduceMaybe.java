// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class FlowableReduceMaybe<T> extends Maybe<T> implements HasUpstreamPublisher<T>, FuseToFlowable<T>
{
    final Flowable<T> source;
    final BiFunction<T, T, T> reducer;
    
    public FlowableReduceMaybe(final Flowable<T> source, final BiFunction<T, T, T> reducer) {
        this.source = source;
        this.reducer = reducer;
    }
    
    @Override
    public Publisher<T> source() {
        return this.source;
    }
    
    @Override
    public Flowable<T> fuseToFlowable() {
        return RxJavaPlugins.onAssembly(new FlowableReduce((Flowable<Object>)this.source, (BiFunction<Object, Object, Object>)this.reducer));
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new ReduceSubscriber<Object>(observer, this.reducer));
    }
    
    static final class ReduceSubscriber<T> implements FlowableSubscriber<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final BiFunction<T, T, T> reducer;
        T value;
        Subscription upstream;
        boolean done;
        
        ReduceSubscriber(final MaybeObserver<? super T> actual, final BiFunction<T, T, T> reducer) {
            this.downstream = actual;
            this.reducer = reducer;
        }
        
        @Override
        public void dispose() {
            this.upstream.cancel();
            this.done = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.done;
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
            final T v = this.value;
            if (v == null) {
                this.value = t;
            }
            else {
                try {
                    this.value = Objects.requireNonNull(this.reducer.apply(v, t), "The reducer returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.onError(ex);
                }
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
            final T v = this.value;
            if (v != null) {
                this.downstream.onSuccess(v);
            }
            else {
                this.downstream.onComplete();
            }
        }
    }
}
