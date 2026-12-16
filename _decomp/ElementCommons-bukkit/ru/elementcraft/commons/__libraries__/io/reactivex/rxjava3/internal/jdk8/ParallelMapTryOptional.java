// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFailureHandling;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelMapTryOptional<T, R> extends ParallelFlowable<R>
{
    final ParallelFlowable<T> source;
    final Function<? super T, Optional<? extends R>> mapper;
    final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
    
    public ParallelMapTryOptional(final ParallelFlowable<T> source, final Function<? super T, Optional<? extends R>> mapper, final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
        this.source = source;
        this.mapper = mapper;
        this.errorHandler = errorHandler;
    }
    
    @Override
    public void subscribe(final Subscriber<? super R>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<? super T>[] parents = new Subscriber[n];
        for (int i = 0; i < n; ++i) {
            final Subscriber<? super R> a = subscribers[i];
            if (a instanceof ConditionalSubscriber) {
                parents[i] = new ParallelMapTryConditionalSubscriber<Object, Object>((ConditionalSubscriber)a, (Function<? super T, Optional<?>>)this.mapper, this.errorHandler);
            }
            else {
                parents[i] = new ParallelMapTrySubscriber<Object, Object>(a, (Function<? super T, Optional<?>>)this.mapper, this.errorHandler);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    static final class ParallelMapTrySubscriber<T, R> implements ConditionalSubscriber<T>, Subscription
    {
        final Subscriber<? super R> downstream;
        final Function<? super T, Optional<? extends R>> mapper;
        final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
        Subscription upstream;
        boolean done;
        
        ParallelMapTrySubscriber(final Subscriber<? super R> actual, final Function<? super T, Optional<? extends R>> mapper, final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
            this.downstream = actual;
            this.mapper = mapper;
            this.errorHandler = errorHandler;
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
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
            if (!this.tryOnNext(t) && !this.done) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            long retries = 0L;
            Optional<? extends R> v;
            while (true) {
                try {
                    v = Objects.requireNonNull(this.mapper.apply(t), "The mapper returned a null Optional");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    ParallelFailureHandling h;
                    try {
                        h = Objects.requireNonNull(this.errorHandler.apply(++retries, ex), "The errorHandler returned a null ParallelFailureHandling");
                    }
                    catch (final Throwable exc) {
                        Exceptions.throwIfFatal(exc);
                        this.cancel();
                        this.onError(new CompositeException(new Throwable[] { ex, exc }));
                        return false;
                    }
                    switch (h) {
                        case RETRY: {
                            continue;
                        }
                        case SKIP: {
                            return false;
                        }
                        case STOP: {
                            this.cancel();
                            this.onComplete();
                            return false;
                        }
                        default: {
                            this.cancel();
                            this.onError(ex);
                            return false;
                        }
                    }
                }
                break;
            }
            if (v.isPresent()) {
                this.downstream.onNext((Object)v.get());
                return true;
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
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }
    }
    
    static final class ParallelMapTryConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription
    {
        final ConditionalSubscriber<? super R> downstream;
        final Function<? super T, Optional<? extends R>> mapper;
        final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
        Subscription upstream;
        boolean done;
        
        ParallelMapTryConditionalSubscriber(final ConditionalSubscriber<? super R> actual, final Function<? super T, Optional<? extends R>> mapper, final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler) {
            this.downstream = actual;
            this.mapper = mapper;
            this.errorHandler = errorHandler;
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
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
            if (!this.tryOnNext(t) && !this.done) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return false;
            }
            long retries = 0L;
            Optional<? extends R> v;
            while (true) {
                try {
                    v = Objects.requireNonNull(this.mapper.apply(t), "The mapper returned a null Optional");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    ParallelFailureHandling h;
                    try {
                        h = Objects.requireNonNull(this.errorHandler.apply(++retries, ex), "The errorHandler returned a null ParallelFailureHandling");
                    }
                    catch (final Throwable exc) {
                        Exceptions.throwIfFatal(exc);
                        this.cancel();
                        this.onError(new CompositeException(new Throwable[] { ex, exc }));
                        return false;
                    }
                    switch (h) {
                        case RETRY: {
                            continue;
                        }
                        case SKIP: {
                            return false;
                        }
                        case STOP: {
                            this.cancel();
                            this.onComplete();
                            return false;
                        }
                        default: {
                            this.cancel();
                            this.onError(ex);
                            return false;
                        }
                    }
                }
                break;
            }
            return v.isPresent() && this.downstream.tryOnNext((Object)v.get());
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
            this.downstream.onComplete();
        }
    }
}
