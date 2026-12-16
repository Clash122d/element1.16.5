// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableAmb<T> extends Flowable<T>
{
    final Publisher<? extends T>[] sources;
    final Iterable<? extends Publisher<? extends T>> sourcesIterable;
    
    public FlowableAmb(final Publisher<? extends T>[] sources, final Iterable<? extends Publisher<? extends T>> sourcesIterable) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        Publisher<? extends T>[] sources = this.sources;
        int count = 0;
        Label_0128: {
            if (sources == null) {
                sources = new Publisher[8];
                try {
                    for (final Publisher<? extends T> p : this.sourcesIterable) {
                        if (p == null) {
                            EmptySubscription.error(new NullPointerException("One of the sources is null"), s);
                            return;
                        }
                        if (count == sources.length) {
                            final Publisher<? extends T>[] b = new Publisher[count + (count >> 2)];
                            System.arraycopy(sources, 0, b, 0, count);
                            sources = b;
                        }
                        sources[count++] = p;
                    }
                    break Label_0128;
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    EmptySubscription.error(e, s);
                    return;
                }
            }
            count = sources.length;
        }
        if (count == 0) {
            EmptySubscription.complete(s);
            return;
        }
        if (count == 1) {
            sources[0].subscribe(s);
            return;
        }
        final AmbCoordinator<T> ac = new AmbCoordinator<T>(s, count);
        ac.subscribe(sources);
    }
    
    static final class AmbCoordinator<T> implements Subscription
    {
        final Subscriber<? super T> downstream;
        final AmbInnerSubscriber<T>[] subscribers;
        final AtomicInteger winner;
        
        AmbCoordinator(final Subscriber<? super T> actual, final int count) {
            this.winner = new AtomicInteger();
            this.downstream = actual;
            this.subscribers = new AmbInnerSubscriber[count];
        }
        
        public void subscribe(final Publisher<? extends T>[] sources) {
            final AmbInnerSubscriber<T>[] as = this.subscribers;
            final int len = as.length;
            for (int i = 0; i < len; ++i) {
                as[i] = new AmbInnerSubscriber<T>(this, i + 1, this.downstream);
            }
            this.winner.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i = 0; i < len; ++i) {
                if (this.winner.get() != 0) {
                    return;
                }
                sources[i].subscribe(as[i]);
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                final int w = this.winner.get();
                if (w > 0) {
                    this.subscribers[w - 1].request(n);
                }
                else if (w == 0) {
                    for (final AmbInnerSubscriber<T> a : this.subscribers) {
                        a.request(n);
                    }
                }
            }
        }
        
        public boolean win(final int index) {
            final int w = this.winner.get();
            if (w == 0 && this.winner.compareAndSet(0, index)) {
                final AmbInnerSubscriber<T>[] a = this.subscribers;
                for (int n = a.length, i = 0; i < n; ++i) {
                    if (i + 1 != index) {
                        a[i].cancel();
                    }
                }
                return true;
            }
            return false;
        }
        
        @Override
        public void cancel() {
            if (this.winner.get() != -1) {
                this.winner.lazySet(-1);
                for (final AmbInnerSubscriber<T> a : this.subscribers) {
                    a.cancel();
                }
            }
        }
    }
    
    static final class AmbInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -1185974347409665484L;
        final AmbCoordinator<T> parent;
        final int index;
        final Subscriber<? super T> downstream;
        boolean won;
        final AtomicLong missedRequested;
        
        AmbInnerSubscriber(final AmbCoordinator<T> parent, final int index, final Subscriber<? super T> downstream) {
            this.missedRequested = new AtomicLong();
            this.parent = parent;
            this.index = index;
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, s);
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, n);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.won) {
                this.downstream.onNext(t);
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onNext(t);
            }
            else {
                this.get().cancel();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.won) {
                this.downstream.onError(t);
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onError(t);
            }
            else {
                this.get().cancel();
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onComplete();
            }
            else {
                this.get().cancel();
            }
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }
}
