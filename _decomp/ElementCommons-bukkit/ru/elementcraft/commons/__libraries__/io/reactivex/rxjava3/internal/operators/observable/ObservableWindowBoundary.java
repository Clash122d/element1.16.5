// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.DisposableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.Subject;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableWindowBoundary<T, B> extends AbstractObservableWithUpstream<T, Observable<T>>
{
    final ObservableSource<B> other;
    final int capacityHint;
    
    public ObservableWindowBoundary(final ObservableSource<T> source, final ObservableSource<B> other, final int capacityHint) {
        super(source);
        this.other = other;
        this.capacityHint = capacityHint;
    }
    
    public void subscribeActual(final Observer<? super Observable<T>> observer) {
        final WindowBoundaryMainObserver<T, B> parent = new WindowBoundaryMainObserver<T, B>(observer, this.capacityHint);
        observer.onSubscribe(parent);
        this.other.subscribe((Observer<? super B>)parent.boundaryObserver);
        this.source.subscribe(parent);
    }
    
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 2233020065421370272L;
        final Observer<? super Observable<T>> downstream;
        final int capacityHint;
        final WindowBoundaryInnerObserver<T, B> boundaryObserver;
        final AtomicReference<Disposable> upstream;
        final AtomicInteger windows;
        final MpscLinkedQueue<Object> queue;
        final AtomicThrowable errors;
        final AtomicBoolean stopWindows;
        static final Object NEXT_WINDOW;
        volatile boolean done;
        UnicastSubject<T> window;
        
        WindowBoundaryMainObserver(final Observer<? super Observable<T>> downstream, final int capacityHint) {
            this.downstream = downstream;
            this.capacityHint = capacityHint;
            this.boundaryObserver = new WindowBoundaryInnerObserver<T, B>(this);
            this.upstream = new AtomicReference<Disposable>();
            this.windows = new AtomicInteger(1);
            this.queue = new MpscLinkedQueue<Object>();
            this.errors = new AtomicThrowable();
            this.stopWindows = new AtomicBoolean();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this.upstream, d)) {
                this.innerNext();
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.boundaryObserver.dispose();
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.boundaryObserver.dispose();
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (this.stopWindows.compareAndSet(false, true)) {
                this.boundaryObserver.dispose();
                if (this.windows.decrementAndGet() == 0) {
                    DisposableHelper.dispose(this.upstream);
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.stopWindows.get();
        }
        
        @Override
        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.upstream);
            }
        }
        
        void innerNext() {
            this.queue.offer(WindowBoundaryMainObserver.NEXT_WINDOW);
            this.drain();
        }
        
        void innerError(final Throwable e) {
            DisposableHelper.dispose(this.upstream);
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        void innerComplete() {
            DisposableHelper.dispose(this.upstream);
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super Observable<T>> downstream = this.downstream;
            final MpscLinkedQueue<Object> queue = this.queue;
            final AtomicThrowable errors = this.errors;
            while (this.windows.get() != 0) {
                UnicastSubject<T> w = this.window;
                final boolean d = this.done;
                if (d && errors.get() != null) {
                    queue.clear();
                    final Throwable ex = errors.terminate();
                    if (w != null) {
                        this.window = null;
                        w.onError(ex);
                    }
                    downstream.onError(ex);
                    return;
                }
                final Object v = queue.poll();
                final boolean empty = v == null;
                if (d && empty) {
                    final Throwable ex2 = errors.terminate();
                    if (ex2 == null) {
                        if (w != null) {
                            this.window = null;
                            w.onComplete();
                        }
                        downstream.onComplete();
                    }
                    else {
                        if (w != null) {
                            this.window = null;
                            w.onError(ex2);
                        }
                        downstream.onError(ex2);
                    }
                    return;
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else if (v != WindowBoundaryMainObserver.NEXT_WINDOW) {
                    w.onNext((T)v);
                }
                else {
                    if (w != null) {
                        this.window = null;
                        w.onComplete();
                    }
                    if (this.stopWindows.get()) {
                        continue;
                    }
                    w = UnicastSubject.create(this.capacityHint, this);
                    this.window = w;
                    this.windows.getAndIncrement();
                    final ObservableWindowSubscribeIntercept<T> intercept = new ObservableWindowSubscribeIntercept<T>(w);
                    downstream.onNext(intercept);
                    if (!intercept.tryAbandon()) {
                        continue;
                    }
                    w.onComplete();
                }
            }
            queue.clear();
            this.window = null;
        }
        
        static {
            NEXT_WINDOW = new Object();
        }
    }
    
    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B>
    {
        final WindowBoundaryMainObserver<T, B> parent;
        boolean done;
        
        WindowBoundaryInnerObserver(final WindowBoundaryMainObserver<T, B> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onNext(final B t) {
            if (this.done) {
                return;
            }
            this.parent.innerNext();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.innerComplete();
        }
    }
}
