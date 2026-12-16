// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelPeek<T> extends ParallelFlowable<T>
{
    final ParallelFlowable<T> source;
    final Consumer<? super T> onNext;
    final Consumer<? super T> onAfterNext;
    final Consumer<? super Throwable> onError;
    final Action onComplete;
    final Action onAfterTerminated;
    final Consumer<? super Subscription> onSubscribe;
    final LongConsumer onRequest;
    final Action onCancel;
    
    public ParallelPeek(final ParallelFlowable<T> source, final Consumer<? super T> onNext, final Consumer<? super T> onAfterNext, final Consumer<? super Throwable> onError, final Action onComplete, final Action onAfterTerminated, final Consumer<? super Subscription> onSubscribe, final LongConsumer onRequest, final Action onCancel) {
        this.source = source;
        this.onNext = Objects.requireNonNull(onNext, "onNext is null");
        this.onAfterNext = Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        this.onError = Objects.requireNonNull(onError, "onError is null");
        this.onComplete = Objects.requireNonNull(onComplete, "onComplete is null");
        this.onAfterTerminated = Objects.requireNonNull(onAfterTerminated, "onAfterTerminated is null");
        this.onSubscribe = Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        this.onRequest = Objects.requireNonNull(onRequest, "onRequest is null");
        this.onCancel = Objects.requireNonNull(onCancel, "onCancel is null");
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
            parents[i] = new ParallelPeekSubscriber<Object>(subscribers[i], this);
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        final ParallelPeek<T> parent;
        Subscription upstream;
        boolean done;
        
        ParallelPeekSubscriber(final Subscriber<? super T> actual, final ParallelPeek<T> parent) {
            this.downstream = actual;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            try {
                this.parent.onRequest.accept(n);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            try {
                this.parent.onCancel.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
            this.upstream.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                try {
                    this.parent.onSubscribe.accept(s);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    s.cancel();
                    this.downstream.onSubscribe(EmptySubscription.INSTANCE);
                    this.onError(ex);
                    return;
                }
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done) {
                try {
                    this.parent.onNext.accept(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.onError(ex);
                    return;
                }
                this.downstream.onNext(t);
                try {
                    this.parent.onAfterNext.accept(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.onError(ex);
                }
            }
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            try {
                this.parent.onError.accept(t);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                t = new CompositeException(new Throwable[] { t, ex });
            }
            this.downstream.onError(t);
            try {
                this.parent.onAfterTerminated.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                try {
                    this.parent.onComplete.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.downstream.onError(ex);
                    return;
                }
                this.downstream.onComplete();
                try {
                    this.parent.onAfterTerminated.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    RxJavaPlugins.onError(ex);
                }
            }
        }
    }
}
