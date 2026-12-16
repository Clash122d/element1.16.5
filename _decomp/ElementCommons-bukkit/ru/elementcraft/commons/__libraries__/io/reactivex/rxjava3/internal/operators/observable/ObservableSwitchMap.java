// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
    final int bufferSize;
    final boolean delayErrors;
    
    public ObservableSwitchMap(final ObservableSource<T> source, final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize, final boolean delayErrors) {
        super(source);
        this.mapper = mapper;
        this.bufferSize = bufferSize;
        this.delayErrors = delayErrors;
    }
    
    public void subscribeActual(final Observer<? super R> t) {
        if (ObservableScalarXMap.tryScalarXMapSubscribe(this.source, (Observer<? super Object>)t, (Function<? super T, ? extends ObservableSource<?>>)this.mapper)) {
            return;
        }
        this.source.subscribe(new SwitchMapObserver<Object, Object>(t, this.mapper, this.bufferSize, this.delayErrors));
    }
    
    static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -3491074160481096299L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        final int bufferSize;
        final boolean delayErrors;
        final AtomicThrowable errors;
        volatile boolean done;
        volatile boolean cancelled;
        Disposable upstream;
        final AtomicReference<SwitchMapInnerObserver<T, R>> active;
        static final SwitchMapInnerObserver<Object, Object> CANCELLED;
        volatile long unique;
        
        SwitchMapObserver(final Observer<? super R> actual, final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize, final boolean delayErrors) {
            this.active = new AtomicReference<SwitchMapInnerObserver<T, R>>();
            this.downstream = actual;
            this.mapper = mapper;
            this.bufferSize = bufferSize;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final long c = this.unique + 1L;
            this.unique = c;
            SwitchMapInnerObserver<T, R> inner = this.active.get();
            if (inner != null) {
                inner.cancel();
            }
            ObservableSource<? extends R> p;
            try {
                p = Objects.requireNonNull((ObservableSource<? extends R>)this.mapper.apply(t), "The ObservableSource returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.dispose();
                this.onError(e);
                return;
            }
            final SwitchMapInnerObserver<T, R> nextInner = new SwitchMapInnerObserver<T, R>(this, c, this.bufferSize);
            do {
                inner = this.active.get();
                if (inner == SwitchMapObserver.CANCELLED) {
                    return;
                }
            } while (!this.active.compareAndSet(inner, nextInner));
            p.subscribe(nextInner);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.done && this.errors.tryAddThrowable(t)) {
                if (!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
                this.drain();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                this.disposeInner();
                this.errors.tryTerminateAndReport();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void disposeInner() {
            final SwitchMapInnerObserver<T, R> a = this.active.getAndSet((SwitchMapInnerObserver<T, R>)SwitchMapObserver.CANCELLED);
            if (a != null) {
                a.cancel();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Observer<? super R> a = this.downstream;
            final AtomicReference<SwitchMapInnerObserver<T, R>> active = this.active;
            final boolean delayErrors = this.delayErrors;
            int missing = 1;
        Label_0026:
            while (!this.cancelled) {
                if (this.done) {
                    final boolean empty = active.get() == null;
                    if (delayErrors) {
                        if (empty) {
                            final Throwable ex = this.errors.get();
                            if (ex != null) {
                                a.onError(ex);
                            }
                            else {
                                a.onComplete();
                            }
                            return;
                        }
                    }
                    else {
                        final Throwable ex = this.errors.get();
                        if (ex != null) {
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                        if (empty) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                final SwitchMapInnerObserver<T, R> inner = active.get();
                Label_0362: {
                    if (inner != null) {
                        final SimpleQueue<R> q = inner.queue;
                        if (q != null) {
                            boolean retry = false;
                            while (!this.cancelled) {
                                if (inner != active.get()) {
                                    retry = true;
                                }
                                else {
                                    if (!delayErrors) {
                                        final Throwable ex2 = this.errors.get();
                                        if (ex2 != null) {
                                            this.errors.tryTerminateConsumer(a);
                                            return;
                                        }
                                    }
                                    final boolean d = inner.done;
                                    R v;
                                    try {
                                        v = q.poll();
                                    }
                                    catch (final Throwable ex3) {
                                        Exceptions.throwIfFatal(ex3);
                                        this.errors.tryAddThrowableOrReport(ex3);
                                        active.compareAndSet(inner, null);
                                        if (!delayErrors) {
                                            this.disposeInner();
                                            this.upstream.dispose();
                                            this.done = true;
                                        }
                                        else {
                                            inner.cancel();
                                        }
                                        v = null;
                                        retry = true;
                                    }
                                    final boolean empty2 = v == null;
                                    if (d && empty2) {
                                        active.compareAndSet(inner, null);
                                        retry = true;
                                    }
                                    else if (!empty2) {
                                        a.onNext(v);
                                        continue;
                                    }
                                }
                                if (retry) {
                                    continue Label_0026;
                                }
                                break Label_0362;
                            }
                            return;
                        }
                    }
                }
                missing = this.addAndGet(-missing);
                if (missing == 0) {
                    return;
                }
            }
        }
        
        void innerError(final SwitchMapInnerObserver<T, R> inner, final Throwable ex) {
            if (inner.index == this.unique && this.errors.tryAddThrowable(ex)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.done = true;
                }
                inner.done = true;
                this.drain();
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        static {
            (CANCELLED = new SwitchMapInnerObserver<Object, Object>(null, -1L, 1)).cancel();
        }
    }
    
    static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>
    {
        private static final long serialVersionUID = 3837284832786408377L;
        final SwitchMapObserver<T, R> parent;
        final long index;
        final int bufferSize;
        volatile SimpleQueue<R> queue;
        volatile boolean done;
        
        SwitchMapInnerObserver(final SwitchMapObserver<T, R> parent, final long index, final int bufferSize) {
            this.parent = parent;
            this.index = index;
            this.bufferSize = bufferSize;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                if (d instanceof QueueDisposable) {
                    final QueueDisposable<R> qd = (QueueDisposable<R>)d;
                    final int m = qd.requestFusion(7);
                    if (m == 1) {
                        this.queue = qd;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (m == 2) {
                        this.queue = qd;
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue<R>(this.bufferSize);
            }
        }
        
        @Override
        public void onNext(final R t) {
            final SimpleQueue<R> q = this.queue;
            if (this.index == this.parent.unique && q != null) {
                if (t != null) {
                    q.offer(t);
                }
                this.parent.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this, t);
        }
        
        @Override
        public void onComplete() {
            if (this.index == this.parent.unique) {
                this.done = true;
                this.parent.drain();
            }
        }
        
        public void cancel() {
            DisposableHelper.dispose(this);
        }
    }
}
