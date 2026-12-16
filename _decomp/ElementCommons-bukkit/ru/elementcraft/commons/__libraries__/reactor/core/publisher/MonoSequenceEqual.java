// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiPredicate;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class MonoSequenceEqual<T> extends Mono<Boolean> implements SourceProducer<Boolean>
{
    final Publisher<? extends T> first;
    final Publisher<? extends T> second;
    final BiPredicate<? super T, ? super T> comparer;
    final int prefetch;
    
    MonoSequenceEqual(final Publisher<? extends T> first, final Publisher<? extends T> second, final BiPredicate<? super T, ? super T> comparer, final int prefetch) {
        this.first = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)first, "first"));
        this.second = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)second, "second"));
        this.comparer = Objects.requireNonNull(comparer, "comparer");
        if (prefetch < 1) {
            throw new IllegalArgumentException("Buffer size must be strictly positive: " + prefetch);
        }
        this.prefetch = prefetch;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Boolean> actual) {
        final EqualCoordinator<T> ec = new EqualCoordinator<T>(actual, this.prefetch, this.first, this.second, this.comparer);
        actual.onSubscribe(ec);
        ec.subscribe();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PREFETCH) {
            return this.prefetch;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class EqualCoordinator<T> implements InnerProducer<Boolean>
    {
        final CoreSubscriber<? super Boolean> actual;
        final BiPredicate<? super T, ? super T> comparer;
        final Publisher<? extends T> first;
        final Publisher<? extends T> second;
        final EqualSubscriber<T> firstSubscriber;
        final EqualSubscriber<T> secondSubscriber;
        volatile boolean cancelled;
        volatile int once;
        static final AtomicIntegerFieldUpdater<EqualCoordinator> ONCE;
        T v1;
        T v2;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<EqualCoordinator> WIP;
        
        EqualCoordinator(final CoreSubscriber<? super Boolean> actual, final int prefetch, final Publisher<? extends T> first, final Publisher<? extends T> second, final BiPredicate<? super T, ? super T> comparer) {
            this.actual = actual;
            this.first = first;
            this.second = second;
            this.comparer = comparer;
            this.firstSubscriber = new EqualSubscriber<T>(this, prefetch);
            this.secondSubscriber = new EqualSubscriber<T>(this, prefetch);
        }
        
        @Override
        public CoreSubscriber<? super Boolean> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])new EqualSubscriber[] { this.firstSubscriber, this.secondSubscriber });
        }
        
        void subscribe() {
            if (EqualCoordinator.ONCE.compareAndSet(this, 0, 1)) {
                this.first.subscribe(this.firstSubscriber);
                this.second.subscribe(this.secondSubscriber);
            }
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            if (EqualCoordinator.ONCE.compareAndSet(this, 0, 1)) {
                this.first.subscribe(this.firstSubscriber);
                this.second.subscribe(this.secondSubscriber);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelInner(this.firstSubscriber);
                this.cancelInner(this.secondSubscriber);
                if (EqualCoordinator.WIP.getAndIncrement(this) == 0) {
                    this.firstSubscriber.queue.clear();
                    this.secondSubscriber.queue.clear();
                }
            }
        }
        
        void cancel(final EqualSubscriber<T> s1, final Queue<T> q1, final EqualSubscriber<T> s2, final Queue<T> q2) {
            this.cancelled = true;
            this.cancelInner(s1);
            q1.clear();
            this.cancelInner(s2);
            q2.clear();
        }
        
        void cancelInner(final EqualSubscriber<T> innerSubscriber) {
            Subscription s = innerSubscriber.subscription;
            if (s != Operators.cancelledSubscription()) {
                s = EqualSubscriber.S.getAndSet(innerSubscriber, Operators.cancelledSubscription());
                if (s != null && s != Operators.cancelledSubscription()) {
                    s.cancel();
                }
            }
        }
        
        void drain() {
            if (EqualCoordinator.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            final EqualSubscriber<T> s1 = this.firstSubscriber;
            final Queue<T> q1 = s1.queue;
            final EqualSubscriber<T> s2 = this.secondSubscriber;
            final Queue<T> q2 = s2.queue;
        Label_0036:
            while (true) {
                long r = 0L;
                while (!this.cancelled) {
                    final boolean d1 = s1.done;
                    if (d1) {
                        final Throwable e = s1.error;
                        if (e != null) {
                            this.cancel(s1, q1, s2, q2);
                            this.actual.onError(e);
                            return;
                        }
                    }
                    final boolean d2 = s2.done;
                    if (d2) {
                        final Throwable e2 = s2.error;
                        if (e2 != null) {
                            this.cancel(s1, q1, s2, q2);
                            this.actual.onError(e2);
                            return;
                        }
                    }
                    if (this.v1 == null) {
                        this.v1 = q1.poll();
                    }
                    final boolean e3 = this.v1 == null;
                    if (this.v2 == null) {
                        this.v2 = q2.poll();
                    }
                    final boolean e4 = this.v2 == null;
                    if (d1 && d2 && e3 && e4) {
                        this.actual.onNext(true);
                        this.actual.onComplete();
                        return;
                    }
                    if (d1 && d2 && e3 != e4) {
                        this.cancel(s1, q1, s2, q2);
                        this.actual.onNext(false);
                        this.actual.onComplete();
                        return;
                    }
                    if (!e3 && !e4) {
                        boolean c;
                        try {
                            c = this.comparer.test((Object)this.v1, (Object)this.v2);
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.cancel(s1, q1, s2, q2);
                            this.actual.onError(Operators.onOperatorError(ex, this.actual.currentContext()));
                            return;
                        }
                        if (!c) {
                            this.cancel(s1, q1, s2, q2);
                            this.actual.onNext(false);
                            this.actual.onComplete();
                            return;
                        }
                        ++r;
                        this.v1 = null;
                        this.v2 = null;
                    }
                    if (!e3 && !e4) {
                        continue;
                    }
                    if (r != 0L) {
                        s1.cachedSubscription.request(r);
                        s2.cachedSubscription.request(r);
                    }
                    missed = EqualCoordinator.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue Label_0036;
                }
                q1.clear();
                q2.clear();
            }
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(EqualCoordinator.class, "once");
            WIP = AtomicIntegerFieldUpdater.newUpdater(EqualCoordinator.class, "wip");
        }
    }
    
    static final class EqualSubscriber<T> implements InnerConsumer<T>
    {
        final EqualCoordinator<T> parent;
        final Queue<T> queue;
        final int prefetch;
        volatile boolean done;
        Throwable error;
        Subscription cachedSubscription;
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<EqualSubscriber, Subscription> S;
        
        EqualSubscriber(final EqualCoordinator<T> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.queue = (Queue)Queues.get(prefetch).get();
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.subscription == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(EqualSubscriber.S, this, s)) {
                (this.cachedSubscription = s).request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this.cachedSubscription, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.currentContext()));
                return;
            }
            this.parent.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.parent.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(EqualSubscriber.class, Subscription.class, "subscription");
        }
    }
}
