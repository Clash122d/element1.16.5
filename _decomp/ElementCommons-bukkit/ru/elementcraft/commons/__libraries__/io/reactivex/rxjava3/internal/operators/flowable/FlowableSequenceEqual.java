// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableSequenceEqual<T> extends Flowable<Boolean>
{
    final Publisher<? extends T> first;
    final Publisher<? extends T> second;
    final BiPredicate<? super T, ? super T> comparer;
    final int prefetch;
    
    public FlowableSequenceEqual(final Publisher<? extends T> first, final Publisher<? extends T> second, final BiPredicate<? super T, ? super T> comparer, final int prefetch) {
        this.first = first;
        this.second = second;
        this.comparer = comparer;
        this.prefetch = prefetch;
    }
    
    public void subscribeActual(final Subscriber<? super Boolean> s) {
        final EqualCoordinator<T> parent = new EqualCoordinator<T>(s, this.prefetch, this.comparer);
        s.onSubscribe(parent);
        parent.subscribe(this.first, this.second);
    }
    
    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements EqualCoordinatorHelper
    {
        private static final long serialVersionUID = -6178010334400373240L;
        final BiPredicate<? super T, ? super T> comparer;
        final EqualSubscriber<T> first;
        final EqualSubscriber<T> second;
        final AtomicThrowable errors;
        final AtomicInteger wip;
        T v1;
        T v2;
        
        EqualCoordinator(final Subscriber<? super Boolean> actual, final int prefetch, final BiPredicate<? super T, ? super T> comparer) {
            super(actual);
            this.comparer = comparer;
            this.wip = new AtomicInteger();
            this.first = new EqualSubscriber<T>(this, prefetch);
            this.second = new EqualSubscriber<T>(this, prefetch);
            this.errors = new AtomicThrowable();
        }
        
        void subscribe(final Publisher<? extends T> source1, final Publisher<? extends T> source2) {
            source1.subscribe(this.first);
            source2.subscribe(this.second);
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.first.cancel();
            this.second.cancel();
            this.errors.tryTerminateAndReport();
            if (this.wip.getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }
        
        void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }
        
        @Override
        public void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                final SimpleQueue<T> q1 = this.first.queue;
                final SimpleQueue<T> q2 = this.second.queue;
                Label_0479: {
                    if (q1 != null && q2 != null) {
                        while (!this.isCancelled()) {
                            final Throwable ex = this.errors.get();
                            if (ex != null) {
                                this.cancelAndClear();
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            final boolean d1 = this.first.done;
                            T a = this.v1;
                            if (a == null) {
                                try {
                                    a = q1.poll();
                                }
                                catch (final Throwable exc) {
                                    Exceptions.throwIfFatal(exc);
                                    this.cancelAndClear();
                                    this.errors.tryAddThrowableOrReport(exc);
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                                this.v1 = a;
                            }
                            final boolean e1 = a == null;
                            final boolean d2 = this.second.done;
                            T b = this.v2;
                            if (b == null) {
                                try {
                                    b = q2.poll();
                                }
                                catch (final Throwable exc2) {
                                    Exceptions.throwIfFatal(exc2);
                                    this.cancelAndClear();
                                    this.errors.tryAddThrowableOrReport(exc2);
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                                this.v2 = b;
                            }
                            final boolean e2 = b == null;
                            if (d1 && d2 && e1 && e2) {
                                this.complete(true);
                                return;
                            }
                            if (d1 && d2 && e1 != e2) {
                                this.cancelAndClear();
                                this.complete(false);
                                return;
                            }
                            if (e1) {
                                break Label_0479;
                            }
                            if (e2) {
                                break Label_0479;
                            }
                            boolean c;
                            try {
                                c = this.comparer.test((Object)a, (Object)b);
                            }
                            catch (final Throwable exc3) {
                                Exceptions.throwIfFatal(exc3);
                                this.cancelAndClear();
                                this.errors.tryAddThrowableOrReport(exc3);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            if (!c) {
                                this.cancelAndClear();
                                this.complete(false);
                                return;
                            }
                            this.v1 = null;
                            this.v2 = null;
                            this.first.request();
                            this.second.request();
                        }
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    if (this.isCancelled()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    }
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        this.cancelAndClear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                }
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        public void innerError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.drain();
            }
        }
    }
    
    static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 4804128302091633067L;
        final EqualCoordinatorHelper parent;
        final int prefetch;
        final int limit;
        long produced;
        volatile SimpleQueue<T> queue;
        volatile boolean done;
        int sourceMode;
        
        EqualSubscriber(final EqualCoordinatorHelper parent, final int prefetch) {
            this.parent = parent;
            this.limit = prefetch - (prefetch >> 2);
            this.prefetch = prefetch;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 0 && !this.queue.offer(t)) {
                this.onError(MissingBackpressureException.createDefault());
                return;
            }
            this.parent.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        public void request() {
            if (this.sourceMode != 1) {
                final long p = this.produced + 1L;
                if (p >= this.limit) {
                    this.produced = 0L;
                    this.get().request(p);
                }
                else {
                    this.produced = p;
                }
            }
        }
        
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
        
        void clear() {
            final SimpleQueue<T> sq = this.queue;
            if (sq != null) {
                sq.clear();
            }
        }
    }
    
    interface EqualCoordinatorHelper
    {
        void drain();
        
        void innerError(final Throwable ex);
    }
}
