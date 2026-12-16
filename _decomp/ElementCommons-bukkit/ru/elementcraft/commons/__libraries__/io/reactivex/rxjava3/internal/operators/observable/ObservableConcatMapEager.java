// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.InnerQueuedObserver;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.InnerQueuedObserverSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
    final ErrorMode errorMode;
    final int maxConcurrency;
    final int prefetch;
    
    public ObservableConcatMapEager(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final ErrorMode errorMode, final int maxConcurrency, final int prefetch) {
        super(source);
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new ConcatMapEagerMainObserver<Object, Object>(observer, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode));
    }
    
    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InnerQueuedObserverSupport<R>
    {
        private static final long serialVersionUID = 8080567949447303262L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final ArrayDeque<InnerQueuedObserver<R>> observers;
        SimpleQueue<T> queue;
        Disposable upstream;
        volatile boolean done;
        int sourceMode;
        volatile boolean cancelled;
        InnerQueuedObserver<R> current;
        int activeCount;
        
        ConcatMapEagerMainObserver(final Observer<? super R> actual, final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int maxConcurrency, final int prefetch, final ErrorMode errorMode) {
            this.downstream = actual;
            this.mapper = mapper;
            this.maxConcurrency = maxConcurrency;
            this.prefetch = prefetch;
            this.errorMode = errorMode;
            this.errors = new AtomicThrowable();
            this.observers = new ArrayDeque<InnerQueuedObserver<R>>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (d instanceof QueueDisposable) {
                    final QueueDisposable<T> qd = (QueueDisposable<T>)d;
                    final int m = qd.requestFusion(3);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qd;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue<T>(this.prefetch);
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            if (this.sourceMode == 0) {
                this.queue.offer(value);
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
            this.errors.tryTerminateAndReport();
            this.drainAndDispose();
        }
        
        void drainAndDispose() {
            if (this.getAndIncrement() == 0) {
                do {
                    this.queue.clear();
                    this.disposeAll();
                } while (this.decrementAndGet() != 0);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void disposeAll() {
            InnerQueuedObserver<R> inner = this.current;
            if (inner != null) {
                inner.dispose();
            }
            while (true) {
                inner = this.observers.poll();
                if (inner == null) {
                    break;
                }
                inner.dispose();
            }
        }
        
        @Override
        public void innerNext(final InnerQueuedObserver<R> inner, final R value) {
            inner.queue().offer(value);
            this.drain();
        }
        
        @Override
        public void innerError(final InnerQueuedObserver<R> inner, final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.upstream.dispose();
                }
                inner.setDone();
                this.drain();
            }
        }
        
        @Override
        public void innerComplete(final InnerQueuedObserver<R> inner) {
            inner.setDone();
            this.drain();
        }
        
        @Override
        public void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final SimpleQueue<T> q = this.queue;
            final ArrayDeque<InnerQueuedObserver<R>> observers = this.observers;
            final Observer<? super R> a = this.downstream;
            final ErrorMode errorMode = this.errorMode;
        Label_0032:
            while (true) {
                int ac;
                for (ac = this.activeCount; ac != this.maxConcurrency; ++ac) {
                    if (this.cancelled) {
                        q.clear();
                        this.disposeAll();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE) {
                        final Throwable ex = this.errors.get();
                        if (ex != null) {
                            q.clear();
                            this.disposeAll();
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    ObservableSource<? extends R> source;
                    try {
                        final T v = q.poll();
                        if (v == null) {
                            break;
                        }
                        source = Objects.requireNonNull((ObservableSource<? extends R>)this.mapper.apply(v), "The mapper returned a null ObservableSource");
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        this.upstream.dispose();
                        q.clear();
                        this.disposeAll();
                        this.errors.tryAddThrowableOrReport(ex2);
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    final InnerQueuedObserver<R> inner = new InnerQueuedObserver<R>(this, this.prefetch);
                    observers.offer(inner);
                    source.subscribe(inner);
                }
                this.activeCount = ac;
                if (this.cancelled) {
                    q.clear();
                    this.disposeAll();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE) {
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        q.clear();
                        this.disposeAll();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                }
                InnerQueuedObserver<R> active = this.current;
                if (active == null) {
                    if (errorMode == ErrorMode.BOUNDARY) {
                        final Throwable ex3 = this.errors.get();
                        if (ex3 != null) {
                            q.clear();
                            this.disposeAll();
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                    }
                    final boolean d = this.done;
                    active = observers.poll();
                    final boolean empty = active == null;
                    if (d && empty) {
                        final Throwable ex4 = this.errors.get();
                        if (ex4 != null) {
                            q.clear();
                            this.disposeAll();
                            this.errors.tryTerminateConsumer(a);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                    if (!empty) {
                        this.current = active;
                    }
                }
                Label_0647: {
                    if (active != null) {
                        final SimpleQueue<R> aq = active.queue();
                        while (!this.cancelled) {
                            final boolean d2 = active.isDone();
                            if (errorMode == ErrorMode.IMMEDIATE) {
                                final Throwable ex4 = this.errors.get();
                                if (ex4 != null) {
                                    q.clear();
                                    this.disposeAll();
                                    this.errors.tryTerminateConsumer(a);
                                    return;
                                }
                            }
                            R w;
                            try {
                                w = aq.poll();
                            }
                            catch (final Throwable ex5) {
                                Exceptions.throwIfFatal(ex5);
                                this.errors.tryAddThrowableOrReport(ex5);
                                this.current = null;
                                --this.activeCount;
                                continue Label_0032;
                            }
                            final boolean empty2 = w == null;
                            if (d2 && empty2) {
                                this.current = null;
                                --this.activeCount;
                                continue Label_0032;
                            }
                            if (empty2) {
                                break Label_0647;
                            }
                            a.onNext(w);
                        }
                        q.clear();
                        this.disposeAll();
                        return;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
}
