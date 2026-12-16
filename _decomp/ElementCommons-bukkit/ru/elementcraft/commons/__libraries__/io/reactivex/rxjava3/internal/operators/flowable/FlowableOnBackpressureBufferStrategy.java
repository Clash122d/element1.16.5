// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.BackpressureOverflowStrategy;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;

public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long bufferSize;
    final Action onOverflow;
    final BackpressureOverflowStrategy strategy;
    final Consumer<? super T> onDropped;
    
    public FlowableOnBackpressureBufferStrategy(final Flowable<T> source, final long bufferSize, final Action onOverflow, final BackpressureOverflowStrategy strategy, final Consumer<? super T> onDropped) {
        super(source);
        this.bufferSize = bufferSize;
        this.onOverflow = onOverflow;
        this.strategy = strategy;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new OnBackpressureBufferStrategySubscriber<Object>((Subscriber<? super T>)s, this.onOverflow, this.strategy, this.bufferSize, (Consumer<? super T>)this.onDropped));
    }
    
    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 3240706908776709697L;
        final Subscriber<? super T> downstream;
        final Action onOverflow;
        final Consumer<? super T> onDropped;
        final BackpressureOverflowStrategy strategy;
        final long bufferSize;
        final AtomicLong requested;
        final Deque<T> deque;
        Subscription upstream;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        
        OnBackpressureBufferStrategySubscriber(final Subscriber<? super T> actual, final Action onOverflow, final BackpressureOverflowStrategy strategy, final long bufferSize, final Consumer<? super T> onDropped) {
            this.downstream = actual;
            this.onOverflow = onOverflow;
            this.strategy = strategy;
            this.bufferSize = bufferSize;
            this.requested = new AtomicLong();
            this.deque = new ArrayDeque<T>();
            this.onDropped = onDropped;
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
            boolean callOnOverflow = false;
            boolean callError = false;
            boolean callDrain = false;
            final Deque<T> dq = this.deque;
            T toDrop = null;
            synchronized (dq) {
                if (dq.size() == this.bufferSize) {
                    switch (this.strategy) {
                        case DROP_LATEST: {
                            toDrop = dq.pollLast();
                            dq.offer(t);
                            callOnOverflow = true;
                            break;
                        }
                        case DROP_OLDEST: {
                            toDrop = dq.poll();
                            dq.offer(t);
                            callOnOverflow = true;
                            break;
                        }
                        default: {
                            toDrop = t;
                            callError = true;
                            break;
                        }
                    }
                }
                else {
                    dq.offer(t);
                    callDrain = true;
                }
            }
            if (callOnOverflow && this.onOverflow != null) {
                try {
                    this.onOverflow.run();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.onError(ex);
                }
            }
            if (this.onDropped != null && toDrop != null) {
                try {
                    this.onDropped.accept(toDrop);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.onError(ex);
                }
            }
            if (callError) {
                this.upstream.cancel();
                this.onError(MissingBackpressureException.createDefault());
            }
            if (callDrain) {
                this.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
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
            if (this.getAndIncrement() == 0) {
                this.clear(this.deque);
            }
        }
        
        void clear(final Deque<T> dq) {
            synchronized (dq) {
                dq.clear();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Deque<T> dq = this.deque;
            final Subscriber<? super T> a = this.downstream;
            while (true) {
                long r;
                long e;
                for (r = this.requested.get(), e = 0L; e != r; ++e) {
                    if (this.cancelled) {
                        this.clear(dq);
                        return;
                    }
                    final boolean d = this.done;
                    final T v;
                    synchronized (dq) {
                        v = dq.poll();
                    }
                    final boolean empty = v == null;
                    if (d) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.clear(dq);
                            a.onError(ex);
                            return;
                        }
                        if (empty) {
                            a.onComplete();
                            return;
                        }
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.clear(dq);
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty2;
                    synchronized (dq) {
                        empty2 = dq.isEmpty();
                    }
                    if (d) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            this.clear(dq);
                            a.onError(ex2);
                            return;
                        }
                        if (empty2) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
}
