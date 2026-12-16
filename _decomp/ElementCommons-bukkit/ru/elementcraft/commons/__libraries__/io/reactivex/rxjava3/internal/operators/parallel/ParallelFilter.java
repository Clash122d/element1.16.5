// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelFilter<T> extends ParallelFlowable<T>
{
    final ParallelFlowable<T> source;
    final Predicate<? super T> predicate;
    
    public ParallelFilter(final ParallelFlowable<T> source, final Predicate<? super T> predicate) {
        this.source = source;
        this.predicate = predicate;
    }
    
    @Override
    public void subscribe(Subscriber<? super T>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<? super T>[] parents = new Subscriber[n];
        for (int i = 0; i < n; ++i) {
            final Subscriber<? super T> a = subscribers[i];
            if (a instanceof ConditionalSubscriber) {
                parents[i] = new ParallelFilterConditionalSubscriber<Object>((ConditionalSubscriber)a, this.predicate);
            }
            else {
                parents[i] = new ParallelFilterSubscriber<Object>(a, this.predicate);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    abstract static class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription
    {
        final Predicate<? super T> predicate;
        Subscription upstream;
        boolean done;
        
        BaseFilterSubscriber(final Predicate<? super T> predicate) {
            this.predicate = predicate;
        }
        
        @Override
        public final void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public final void cancel() {
            this.upstream.cancel();
        }
        
        @Override
        public final void onNext(final T t) {
            if (!this.tryOnNext(t) && !this.done) {
                this.upstream.request(1L);
            }
        }
    }
    
    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T>
    {
        final Subscriber<? super T> downstream;
        
        ParallelFilterSubscriber(final Subscriber<? super T> actual, final Predicate<? super T> predicate) {
            super(predicate);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (!this.done) {
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.cancel();
                    this.onError(ex);
                    return false;
                }
                if (b) {
                    this.downstream.onNext(t);
                    return true;
                }
            }
            return false;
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
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }
    }
    
    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T>
    {
        final ConditionalSubscriber<? super T> downstream;
        
        ParallelFilterConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Predicate<? super T> predicate) {
            super(predicate);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (!this.done) {
                boolean b;
                try {
                    b = this.predicate.test(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.cancel();
                    this.onError(ex);
                    return false;
                }
                if (b) {
                    return this.downstream.tryOnNext(t);
                }
            }
            return false;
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
            if (!this.done) {
                this.done = true;
                this.downstream.onComplete();
            }
        }
    }
}
