// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableFlatMapMaybe<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final boolean delayErrors;
    final int maxConcurrency;
    
    public FlowableFlatMapMaybe(final Flowable<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayError, final int maxConcurrency) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayError;
        this.maxConcurrency = maxConcurrency;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new FlatMapMaybeSubscriber<Object, Object>(s, this.mapper, this.delayErrors, this.maxConcurrency));
    }
    
    static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 8600231336733376951L;
        final Subscriber<? super R> downstream;
        final boolean delayErrors;
        final int maxConcurrency;
        final AtomicLong requested;
        final CompositeDisposable set;
        final AtomicInteger active;
        final AtomicThrowable errors;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final AtomicReference<SpscLinkedArrayQueue<R>> queue;
        Subscription upstream;
        volatile boolean cancelled;
        
        FlatMapMaybeSubscriber(final Subscriber<? super R> actual, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency) {
            this.downstream = actual;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.maxConcurrency = maxConcurrency;
            this.requested = new AtomicLong();
            this.set = new CompositeDisposable();
            this.errors = new AtomicThrowable();
            this.active = new AtomicInteger(1);
            this.queue = new AtomicReference<SpscLinkedArrayQueue<R>>();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                final int m = this.maxConcurrency;
                if (m == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                }
                else {
                    s.request(this.maxConcurrency);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            MaybeSource<? extends R> ms;
            try {
                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(t), "The mapper returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            this.active.getAndIncrement();
            final InnerObserver inner = new InnerObserver();
            if (!this.cancelled && this.set.add(inner)) {
                ms.subscribe(inner);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.active.decrementAndGet();
            if (this.errors.tryAddThrowableOrReport(t)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.active.decrementAndGet();
            this.drain();
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        void innerSuccess(final InnerObserver inner, final R value) {
            this.set.delete(inner);
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                final boolean d = this.active.decrementAndGet() == 0;
                if (this.requested.get() != 0L) {
                    this.downstream.onNext(value);
                    final SpscLinkedArrayQueue<R> q = this.queue.get();
                    if (checkTerminate(d, q)) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    BackpressureHelper.produced(this.requested, 1L);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1L);
                    }
                }
                else {
                    final SpscLinkedArrayQueue<R> q = this.getOrCreateQueue();
                    synchronized (q) {
                        q.offer(value);
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SpscLinkedArrayQueue<R> q2 = this.getOrCreateQueue();
                synchronized (q2) {
                    q2.offer(value);
                }
                this.active.decrementAndGet();
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        SpscLinkedArrayQueue<R> getOrCreateQueue() {
            SpscLinkedArrayQueue<R> current = this.queue.get();
            if (current != null) {
                return current;
            }
            current = new SpscLinkedArrayQueue<R>(Flowable.bufferSize());
            if (this.queue.compareAndSet(null, current)) {
                return current;
            }
            return this.queue.get();
        }
        
        void innerError(final InnerObserver inner, final Throwable e) {
            this.set.delete(inner);
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    this.set.dispose();
                }
                else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                this.active.decrementAndGet();
                this.drain();
            }
        }
        
        void innerComplete(final InnerObserver inner) {
            this.set.delete(inner);
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                final boolean d = this.active.decrementAndGet() == 0;
                final SpscLinkedArrayQueue<R> q = this.queue.get();
                if (checkTerminate(d, q)) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
                this.drainLoop();
            }
            else {
                this.active.decrementAndGet();
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1L);
                }
                this.drain();
            }
        }
        
        static boolean checkTerminate(final boolean d, final SpscLinkedArrayQueue<?> q) {
            return d && (q == null || q.isEmpty());
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void clear() {
            final SpscLinkedArrayQueue<R> q = this.queue.get();
            if (q != null) {
                q.clear();
            }
        }
        
        void drainLoop() {
            int missed = 1;
            final Subscriber<? super R> a = this.downstream;
            final AtomicInteger n = this.active;
            final AtomicReference<SpscLinkedArrayQueue<R>> qr = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested.get(), e = 0L; e != r; ++e) {
                    if (this.cancelled) {
                        this.clear();
                        return;
                    }
                    if (!this.delayErrors) {
                        final Throwable ex = this.errors.get();
                        if (ex != null) {
                            this.clear();
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                    }
                    final boolean d = n.get() == 0;
                    final SpscLinkedArrayQueue<R> q = qr.get();
                    final R v = (q != null) ? q.poll() : null;
                    final boolean empty = v == null;
                    if (d && empty) {
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.clear();
                        return;
                    }
                    if (!this.delayErrors) {
                        final Throwable ex = this.errors.get();
                        if (ex != null) {
                            this.clear();
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                    }
                    final boolean d = n.get() == 0;
                    final SpscLinkedArrayQueue<R> q = qr.get();
                    final boolean empty2 = q == null || q.isEmpty();
                    if (d && empty2) {
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(e);
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable
        {
            private static final long serialVersionUID = -502562646270949838L;
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final R value) {
                FlatMapMaybeSubscriber.this.innerSuccess(this, value);
            }
            
            @Override
            public void onError(final Throwable e) {
                FlatMapMaybeSubscriber.this.innerError(this, e);
            }
            
            @Override
            public void onComplete() {
                FlatMapMaybeSubscriber.this.innerComplete(this);
            }
            
            @Override
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(this.get());
            }
            
            @Override
            public void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
