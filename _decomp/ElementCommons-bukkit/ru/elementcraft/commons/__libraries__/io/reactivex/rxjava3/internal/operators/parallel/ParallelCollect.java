// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.DeferredScalarSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelCollect<T, C> extends ParallelFlowable<C>
{
    final ParallelFlowable<? extends T> source;
    final Supplier<? extends C> initialCollection;
    final BiConsumer<? super C, ? super T> collector;
    
    public ParallelCollect(final ParallelFlowable<? extends T> source, final Supplier<? extends C> initialCollection, final BiConsumer<? super C, ? super T> collector) {
        this.source = source;
        this.initialCollection = initialCollection;
        this.collector = collector;
    }
    
    @Override
    public void subscribe(Subscriber<? super C>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<T>[] parents = new Subscriber[n];
        for (int i = 0; i < n; ++i) {
            C initialValue;
            try {
                initialValue = Objects.requireNonNull((C)this.initialCollection.get(), "The initialSupplier returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.reportError(subscribers, ex);
                return;
            }
            parents[i] = new ParallelCollectSubscriber<T, Object>(subscribers[i], initialValue, this.collector);
        }
        this.source.subscribe(parents);
    }
    
    void reportError(final Subscriber<?>[] subscribers, final Throwable ex) {
        for (final Subscriber<?> s : subscribers) {
            EmptySubscription.error(ex, s);
        }
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C>
    {
        private static final long serialVersionUID = -4767392946044436228L;
        final BiConsumer<? super C, ? super T> collector;
        C collection;
        boolean done;
        
        ParallelCollectSubscriber(final Subscriber<? super C> subscriber, final C initialValue, final BiConsumer<? super C, ? super T> collector) {
            super(subscriber);
            this.collection = initialValue;
            this.collector = collector;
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
            try {
                this.collector.accept((Object)this.collection, (Object)t);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.cancel();
                this.onError(ex);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.collection = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final C c = this.collection;
            this.collection = null;
            this.complete((R)c);
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }
}
