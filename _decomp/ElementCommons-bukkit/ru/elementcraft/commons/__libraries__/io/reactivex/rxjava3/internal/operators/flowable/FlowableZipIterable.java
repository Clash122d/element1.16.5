// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class FlowableZipIterable<T, U, V> extends AbstractFlowableWithUpstream<T, V>
{
    final Iterable<U> other;
    final BiFunction<? super T, ? super U, ? extends V> zipper;
    
    public FlowableZipIterable(final Flowable<T> source, final Iterable<U> other, final BiFunction<? super T, ? super U, ? extends V> zipper) {
        super(source);
        this.other = other;
        this.zipper = zipper;
    }
    
    public void subscribeActual(final Subscriber<? super V> t) {
        Iterator<U> it;
        try {
            it = Objects.requireNonNull(this.other.iterator(), "The iterator returned by other is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, t);
            return;
        }
        boolean b;
        try {
            b = it.hasNext();
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            EmptySubscription.error(e2, t);
            return;
        }
        if (!b) {
            EmptySubscription.complete(t);
            return;
        }
        this.source.subscribe(new ZipIterableSubscriber<Object, Object, Object>(t, it, (BiFunction<? super T, ?, ?>)this.zipper));
    }
    
    static final class ZipIterableSubscriber<T, U, V> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super V> downstream;
        final Iterator<U> iterator;
        final BiFunction<? super T, ? super U, ? extends V> zipper;
        Subscription upstream;
        boolean done;
        
        ZipIterableSubscriber(final Subscriber<? super V> actual, final Iterator<U> iterator, final BiFunction<? super T, ? super U, ? extends V> zipper) {
            this.downstream = actual;
            this.iterator = iterator;
            this.zipper = zipper;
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
            if (this.done) {
                return;
            }
            U u;
            try {
                u = Objects.requireNonNull(this.iterator.next(), "The iterator returned a null value");
            }
            catch (final Throwable e) {
                this.fail(e);
                return;
            }
            V v;
            try {
                v = Objects.requireNonNull((V)this.zipper.apply((Object)t, (Object)u), "The zipper function returned a null value");
            }
            catch (final Throwable e2) {
                this.fail(e2);
                return;
            }
            this.downstream.onNext(v);
            boolean b;
            try {
                b = this.iterator.hasNext();
            }
            catch (final Throwable e3) {
                this.fail(e3);
                return;
            }
            if (!b) {
                this.done = true;
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
        
        void fail(final Throwable e) {
            Exceptions.throwIfFatal(e);
            this.done = true;
            this.upstream.cancel();
            this.downstream.onError(e);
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
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
