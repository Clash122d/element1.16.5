// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFlatMapStream<T, R> extends Flowable<R>
{
    final Flowable<T> source;
    final Function<? super T, ? extends Stream<? extends R>> mapper;
    final int prefetch;
    
    public FlowableFlatMapStream(final Flowable<T> source, final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        if (this.source instanceof Supplier) {
            Stream<? extends R> stream = null;
            try {
                final T t = ((Supplier)this.source).get();
                if (t != null) {
                    stream = Objects.requireNonNull((Stream<? extends R>)this.mapper.apply(t), "The mapper returned a null Stream");
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptySubscription.error(ex, s);
                return;
            }
            if (stream != null) {
                FlowableFromStream.subscribeStream(s, stream);
            }
            else {
                EmptySubscription.complete(s);
            }
        }
        else {
            this.source.subscribe(subscribe((Subscriber<? super Object>)s, (Function<? super T, ? extends Stream<?>>)this.mapper, this.prefetch));
        }
    }
    
    public static <T, R> Subscriber<T> subscribe(final Subscriber<? super R> downstream, final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        return new FlatMapStreamSubscriber<T, Object>(downstream, mapper, prefetch);
    }
    
    static final class FlatMapStreamSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5127032662980523968L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Stream<? extends R>> mapper;
        final int prefetch;
        final AtomicLong requested;
        SimpleQueue<T> queue;
        Subscription upstream;
        Iterator<? extends R> currentIterator;
        AutoCloseable currentCloseable;
        volatile boolean cancelled;
        volatile boolean upstreamDone;
        final AtomicThrowable error;
        long emitted;
        int consumed;
        int sourceMode;
        
        FlatMapStreamSubscriber(final Subscriber<? super R> downstream, final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.requested = new AtomicLong();
            this.error = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(@NonNull final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.upstreamDone = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.downstream.onSubscribe(this);
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode != 2 && !this.queue.offer(t)) {
                this.upstream.cancel();
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.error.compareAndSet(null, t)) {
                this.upstreamDone = true;
                this.drain();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            this.upstreamDone = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> downstream = this.downstream;
            final SimpleQueue<T> queue = this.queue;
            final AtomicThrowable error = this.error;
            Iterator<? extends R> iterator = this.currentIterator;
            long requested = this.requested.get();
            long emitted = this.emitted;
            final int limit = this.prefetch - (this.prefetch >> 2);
            final boolean canRequest = this.sourceMode != 1;
            while (true) {
                if (this.cancelled) {
                    queue.clear();
                    this.clearCurrentSuppressCloseError();
                }
                else {
                    final boolean isDone = this.upstreamDone;
                    if (error.get() != null) {
                        downstream.onError(error.get());
                        this.cancelled = true;
                        continue;
                    }
                    if (iterator == null) {
                        T t;
                        try {
                            t = queue.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.trySignalError(downstream, ex);
                            continue;
                        }
                        final boolean isEmpty = t == null;
                        if (isDone && isEmpty) {
                            downstream.onComplete();
                            this.cancelled = true;
                        }
                        else if (!isEmpty) {
                            if (canRequest && ++this.consumed == limit) {
                                this.consumed = 0;
                                this.upstream.request(limit);
                            }
                            try {
                                final Stream<? extends R> stream = Objects.requireNonNull((Stream<? extends R>)this.mapper.apply(t), "The mapper returned a null Stream");
                                iterator = stream.iterator();
                                if (iterator.hasNext()) {
                                    this.currentIterator = iterator;
                                    this.currentCloseable = stream;
                                }
                                else {
                                    iterator = null;
                                }
                            }
                            catch (final Throwable ex2) {
                                Exceptions.throwIfFatal(ex2);
                                this.trySignalError(downstream, ex2);
                            }
                            continue;
                        }
                    }
                    if (iterator != null && emitted != requested) {
                        R item;
                        try {
                            item = Objects.requireNonNull((R)iterator.next(), "The Stream.Iterator returned a null value");
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.trySignalError(downstream, ex);
                            continue;
                        }
                        if (this.cancelled) {
                            continue;
                        }
                        downstream.onNext(item);
                        ++emitted;
                        if (!this.cancelled) {
                            try {
                                if (iterator.hasNext()) {
                                    continue;
                                }
                                iterator = null;
                                this.clearCurrentRethrowCloseError();
                            }
                            catch (final Throwable ex) {
                                Exceptions.throwIfFatal(ex);
                                this.trySignalError(downstream, ex);
                            }
                            continue;
                        }
                        continue;
                    }
                }
                this.emitted = emitted;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
                requested = this.requested.get();
            }
        }
        
        void clearCurrentRethrowCloseError() throws Throwable {
            this.currentIterator = null;
            final AutoCloseable ac = this.currentCloseable;
            this.currentCloseable = null;
            if (ac != null) {
                ac.close();
            }
        }
        
        void clearCurrentSuppressCloseError() {
            try {
                this.clearCurrentRethrowCloseError();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                RxJavaPlugins.onError(ex);
            }
        }
        
        void trySignalError(final Subscriber<?> downstream, final Throwable ex) {
            if (this.error.compareAndSet(null, ex)) {
                this.upstream.cancel();
                this.cancelled = true;
                downstream.onError(ex);
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
    }
}
