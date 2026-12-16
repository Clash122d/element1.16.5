// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableWindowBoundarySelector<T, B, V> extends AbstractObservableWithUpstream<T, Observable<T>>
{
    final ObservableSource<B> open;
    final Function<? super B, ? extends ObservableSource<V>> closingIndicator;
    final int bufferSize;
    
    public ObservableWindowBoundarySelector(final ObservableSource<T> source, final ObservableSource<B> open, final Function<? super B, ? extends ObservableSource<V>> closingIndicator, final int bufferSize) {
        super(source);
        this.open = open;
        this.closingIndicator = closingIndicator;
        this.bufferSize = bufferSize;
    }
    
    public void subscribeActual(final Observer<? super Observable<T>> t) {
        this.source.subscribe(new WindowBoundaryMainObserver<Object, Object, Object>((Observer<? super Observable<? super T>>)t, this.open, this.closingIndicator, this.bufferSize));
    }
    
    static final class WindowBoundaryMainObserver<T, B, V> extends AtomicInteger implements Observer<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 8646217640096099753L;
        final Observer<? super Observable<T>> downstream;
        final ObservableSource<B> open;
        final Function<? super B, ? extends ObservableSource<V>> closingIndicator;
        final int bufferSize;
        final CompositeDisposable resources;
        final WindowStartObserver<B> startObserver;
        final List<UnicastSubject<T>> windows;
        final SimplePlainQueue<Object> queue;
        final AtomicLong windowCount;
        final AtomicBoolean downstreamDisposed;
        final AtomicLong requested;
        long emitted;
        volatile boolean upstreamCanceled;
        volatile boolean upstreamDone;
        volatile boolean openDone;
        final AtomicThrowable error;
        Disposable upstream;
        
        WindowBoundaryMainObserver(final Observer<? super Observable<T>> downstream, final ObservableSource<B> open, final Function<? super B, ? extends ObservableSource<V>> closingIndicator, final int bufferSize) {
            this.downstream = downstream;
            this.queue = new MpscLinkedQueue<Object>();
            this.open = open;
            this.closingIndicator = closingIndicator;
            this.bufferSize = bufferSize;
            this.resources = new CompositeDisposable();
            this.windows = new ArrayList<UnicastSubject<T>>();
            this.windowCount = new AtomicLong(1L);
            this.downstreamDisposed = new AtomicBoolean();
            this.error = new AtomicThrowable();
            this.startObserver = new WindowStartObserver<B>(this);
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
                this.open.subscribe(this.startObserver);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.startObserver.dispose();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.startObserver.dispose();
            this.resources.dispose();
            this.upstreamDone = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (this.downstreamDisposed.compareAndSet(false, true)) {
                if (this.windowCount.decrementAndGet() == 0L) {
                    this.upstream.dispose();
                    this.startObserver.dispose();
                    this.resources.dispose();
                    this.error.tryTerminateAndReport();
                    this.upstreamCanceled = true;
                    this.drain();
                }
                else {
                    this.startObserver.dispose();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.downstreamDisposed.get();
        }
        
        @Override
        public void run() {
            if (this.windowCount.decrementAndGet() == 0L) {
                this.upstream.dispose();
                this.startObserver.dispose();
                this.resources.dispose();
                this.error.tryTerminateAndReport();
                this.upstreamCanceled = true;
                this.drain();
            }
        }
        
        void open(final B startValue) {
            this.queue.offer(new WindowStartItem(startValue));
            this.drain();
        }
        
        void openError(final Throwable t) {
            this.upstream.dispose();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        void openComplete() {
            this.openDone = true;
            this.drain();
        }
        
        void close(final WindowEndObserverIntercept<T, V> what) {
            this.queue.offer(what);
            this.drain();
        }
        
        void closeError(final Throwable t) {
            this.upstream.dispose();
            this.startObserver.dispose();
            this.resources.dispose();
            if (this.error.tryAddThrowableOrReport(t)) {
                this.upstreamDone = true;
                this.drain();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super Observable<T>> downstream = this.downstream;
            final SimplePlainQueue<Object> queue = this.queue;
            final List<UnicastSubject<T>> windows = this.windows;
            while (true) {
                if (this.upstreamCanceled) {
                    queue.clear();
                    windows.clear();
                }
                else {
                    final boolean isDone = this.upstreamDone;
                    final Object o = queue.poll();
                    final boolean isEmpty = o == null;
                    if (isDone && (isEmpty || this.error.get() != null)) {
                        this.terminateDownstream(downstream);
                        this.upstreamCanceled = true;
                        continue;
                    }
                    if (!isEmpty) {
                        if (o instanceof WindowStartItem) {
                            if (!this.downstreamDisposed.get()) {
                                final B startItem = (B)((WindowStartItem)o).item;
                                ObservableSource<V> endSource;
                                try {
                                    endSource = Objects.requireNonNull((ObservableSource<V>)this.closingIndicator.apply(startItem), "The closingIndicator returned a null ObservableSource");
                                }
                                catch (final Throwable ex) {
                                    Exceptions.throwIfFatal(ex);
                                    this.upstream.dispose();
                                    this.startObserver.dispose();
                                    this.resources.dispose();
                                    Exceptions.throwIfFatal(ex);
                                    this.error.tryAddThrowableOrReport(ex);
                                    this.upstreamDone = true;
                                    continue;
                                }
                                this.windowCount.getAndIncrement();
                                final UnicastSubject<T> newWindow = UnicastSubject.create(this.bufferSize, this);
                                final WindowEndObserverIntercept<T, V> endObserver = new WindowEndObserverIntercept<T, V>(this, newWindow);
                                downstream.onNext((Object)endObserver);
                                if (endObserver.tryAbandon()) {
                                    newWindow.onComplete();
                                }
                                else {
                                    windows.add(newWindow);
                                    this.resources.add(endObserver);
                                    endSource.subscribe(endObserver);
                                }
                                continue;
                            }
                            continue;
                        }
                        else {
                            if (o instanceof WindowEndObserverIntercept) {
                                final UnicastSubject<T> w = (UnicastSubject<T>)((WindowEndObserverIntercept)o).window;
                                windows.remove(w);
                                this.resources.delete((Disposable)o);
                                w.onComplete();
                                continue;
                            }
                            final T item = (T)o;
                            for (final UnicastSubject<T> w2 : windows) {
                                w2.onNext(item);
                            }
                            continue;
                        }
                    }
                    else if (this.openDone && windows.size() == 0) {
                        this.upstream.dispose();
                        this.startObserver.dispose();
                        this.resources.dispose();
                        this.terminateDownstream(downstream);
                        this.upstreamCanceled = true;
                        continue;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    break;
                }
            }
        }
        
        void terminateDownstream(final Observer<?> downstream) {
            final Throwable ex = this.error.terminate();
            if (ex == null) {
                for (final UnicastSubject<T> w : this.windows) {
                    w.onComplete();
                }
                downstream.onComplete();
            }
            else if (ex != ExceptionHelper.TERMINATED) {
                for (final UnicastSubject<T> w : this.windows) {
                    w.onError(ex);
                }
                downstream.onError(ex);
            }
        }
        
        static final class WindowStartItem<B>
        {
            final B item;
            
            WindowStartItem(final B item) {
                this.item = item;
            }
        }
        
        static final class WindowStartObserver<B> extends AtomicReference<Disposable> implements Observer<B>
        {
            private static final long serialVersionUID = -3326496781427702834L;
            final WindowBoundaryMainObserver<?, B, ?> parent;
            
            WindowStartObserver(final WindowBoundaryMainObserver<?, B, ?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onNext(final B t) {
                this.parent.open(t);
            }
            
            @Override
            public void onError(final Throwable t) {
                this.parent.openError(t);
            }
            
            @Override
            public void onComplete() {
                this.parent.openComplete();
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
        
        static final class WindowEndObserverIntercept<T, V> extends Observable<T> implements Observer<V>, Disposable
        {
            final WindowBoundaryMainObserver<T, ?, V> parent;
            final UnicastSubject<T> window;
            final AtomicReference<Disposable> upstream;
            final AtomicBoolean once;
            
            WindowEndObserverIntercept(final WindowBoundaryMainObserver<T, ?, V> parent, final UnicastSubject<T> window) {
                this.parent = parent;
                this.window = window;
                this.upstream = new AtomicReference<Disposable>();
                this.once = new AtomicBoolean();
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this.upstream, d);
            }
            
            @Override
            public void onNext(final V t) {
                if (DisposableHelper.dispose(this.upstream)) {
                    this.parent.close(this);
                }
            }
            
            @Override
            public void onError(final Throwable t) {
                if (this.isDisposed()) {
                    RxJavaPlugins.onError(t);
                }
                else {
                    this.parent.closeError(t);
                }
            }
            
            @Override
            public void onComplete() {
                this.parent.close(this);
            }
            
            @Override
            public void dispose() {
                DisposableHelper.dispose(this.upstream);
            }
            
            @Override
            public boolean isDisposed() {
                return this.upstream.get() == DisposableHelper.DISPOSED;
            }
            
            @Override
            protected void subscribeActual(final Observer<? super T> o) {
                this.window.subscribe(o);
                this.once.set(true);
            }
            
            boolean tryAbandon() {
                return !this.once.get() && this.once.compareAndSet(false, true);
            }
        }
    }
}
