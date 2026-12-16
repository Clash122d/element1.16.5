// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class FlowableMergeWithMaybe<T> extends AbstractFlowableWithUpstream<T, T>
{
    final MaybeSource<? extends T> other;
    
    public FlowableMergeWithMaybe(final Flowable<T> source, final MaybeSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> subscriber) {
        final MergeWithObserver<T> parent = new MergeWithObserver<T>(subscriber);
        subscriber.onSubscribe(parent);
        this.source.subscribe((FlowableSubscriber<? super T>)parent);
        this.other.subscribe(parent.otherObserver);
    }
    
    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -4592979584110982903L;
        final Subscriber<? super T> downstream;
        final AtomicReference<Subscription> mainSubscription;
        final OtherObserver<T> otherObserver;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final int prefetch;
        final int limit;
        volatile SimplePlainQueue<T> queue;
        T singleItem;
        volatile boolean cancelled;
        volatile boolean mainDone;
        volatile int otherState;
        long emitted;
        int consumed;
        static final int OTHER_STATE_HAS_VALUE = 1;
        static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
        
        MergeWithObserver(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
            this.mainSubscription = new AtomicReference<Subscription>();
            this.otherObserver = new OtherObserver<T>(this);
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.prefetch = Flowable.bufferSize();
            this.limit = this.prefetch - (this.prefetch >> 2);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this.mainSubscription, s, this.prefetch);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.compareAndSet(0, 1)) {
                final long e = this.emitted;
                if (this.requested.get() != e) {
                    final SimplePlainQueue<T> q = this.queue;
                    if (q == null || q.isEmpty()) {
                        this.emitted = e + 1L;
                        this.downstream.onNext(t);
                        final int c = this.consumed + 1;
                        if (c == this.limit) {
                            this.consumed = 0;
                            this.mainSubscription.get().request(c);
                        }
                        else {
                            this.consumed = c;
                        }
                    }
                    else {
                        q.offer(t);
                    }
                }
                else {
                    final SimplePlainQueue<T> q = this.getOrCreateQueue();
                    q.offer(t);
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimplePlainQueue<T> q2 = this.getOrCreateQueue();
                q2.offer(t);
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                DisposableHelper.dispose(this.otherObserver);
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.mainDone = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            BackpressureHelper.add(this.requested, n);
            this.drain();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            SubscriptionHelper.cancel(this.mainSubscription);
            DisposableHelper.dispose(this.otherObserver);
            this.errors.tryTerminateAndReport();
            if (this.getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }
        
        void otherSuccess(final T value) {
            if (this.compareAndSet(0, 1)) {
                final long e = this.emitted;
                if (this.requested.get() != e) {
                    this.emitted = e + 1L;
                    this.downstream.onNext(value);
                    this.otherState = 2;
                }
                else {
                    this.singleItem = value;
                    this.otherState = 1;
                    if (this.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
            else {
                this.singleItem = value;
                this.otherState = 1;
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        void otherError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                SubscriptionHelper.cancel(this.mainSubscription);
                this.drain();
            }
        }
        
        void otherComplete() {
            this.otherState = 2;
            this.drain();
        }
        
        SimplePlainQueue<T> getOrCreateQueue() {
            SimplePlainQueue<T> q = this.queue;
            if (q == null) {
                q = new SpscArrayQueue<T>(Flowable.bufferSize());
                this.queue = q;
            }
            return q;
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final Subscriber<? super T> actual = this.downstream;
            int missed = 1;
            long e = this.emitted;
            int c = this.consumed;
            final int lim = this.limit;
            while (true) {
                final long r = this.requested.get();
                while (e != r) {
                    if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    }
                    if (this.errors.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    int os = this.otherState;
                    if (os == 1) {
                        final T v = this.singleItem;
                        this.singleItem = null;
                        this.otherState = 2;
                        os = 2;
                        actual.onNext(v);
                        ++e;
                    }
                    else {
                        final boolean d = this.mainDone;
                        final SimplePlainQueue<T> q = this.queue;
                        final T v2 = (q != null) ? q.poll() : null;
                        final boolean empty = v2 == null;
                        if (d && empty && os == 2) {
                            this.queue = null;
                            actual.onComplete();
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        actual.onNext(v2);
                        ++e;
                        if (++c != lim) {
                            continue;
                        }
                        c = 0;
                        this.mainSubscription.get().request(lim);
                    }
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.singleItem = null;
                        this.queue = null;
                        return;
                    }
                    if (this.errors.get() != null) {
                        this.singleItem = null;
                        this.queue = null;
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    final boolean d2 = this.mainDone;
                    final SimplePlainQueue<T> q2 = this.queue;
                    final boolean empty2 = q2 == null || q2.isEmpty();
                    if (d2 && empty2 && this.otherState == 2) {
                        this.queue = null;
                        actual.onComplete();
                        return;
                    }
                }
                this.emitted = e;
                this.consumed = c;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>
        {
            private static final long serialVersionUID = -2935427570954647017L;
            final MergeWithObserver<T> parent;
            
            OtherObserver(final MergeWithObserver<T> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final T t) {
                this.parent.otherSuccess(t);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.otherError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.otherComplete();
            }
        }
    }
}
