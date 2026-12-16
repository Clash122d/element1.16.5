// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableZip<T, R> extends Observable<R>
{
    final ObservableSource<? extends T>[] sources;
    final Iterable<? extends ObservableSource<? extends T>> sourcesIterable;
    final Function<? super Object[], ? extends R> zipper;
    final int bufferSize;
    final boolean delayError;
    
    public ObservableZip(final ObservableSource<? extends T>[] sources, final Iterable<? extends ObservableSource<? extends T>> sourcesIterable, final Function<? super Object[], ? extends R> zipper, final int bufferSize, final boolean delayError) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
        this.zipper = zipper;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super R> observer) {
        ObservableSource<? extends T>[] sources = this.sources;
        int count = 0;
        if (sources == null) {
            sources = new ObservableSource[8];
            for (final ObservableSource<? extends T> p : this.sourcesIterable) {
                if (count == sources.length) {
                    final ObservableSource<? extends T>[] b = new ObservableSource[count + (count >> 2)];
                    System.arraycopy(sources, 0, b, 0, count);
                    sources = b;
                }
                sources[count++] = p;
            }
        }
        else {
            count = sources.length;
        }
        if (count == 0) {
            EmptyDisposable.complete(observer);
            return;
        }
        final ZipCoordinator<T, R> zc = new ZipCoordinator<T, R>(observer, this.zipper, count, this.delayError);
        zc.subscribe(sources, this.bufferSize);
    }
    
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = 2983708048395377667L;
        final Observer<? super R> downstream;
        final Function<? super Object[], ? extends R> zipper;
        final ZipObserver<T, R>[] observers;
        final T[] row;
        final boolean delayError;
        volatile boolean cancelled;
        
        ZipCoordinator(final Observer<? super R> actual, final Function<? super Object[], ? extends R> zipper, final int count, final boolean delayError) {
            this.downstream = actual;
            this.zipper = zipper;
            this.observers = new ZipObserver[count];
            this.row = (T[])new Object[count];
            this.delayError = delayError;
        }
        
        public void subscribe(final ObservableSource<? extends T>[] sources, final int bufferSize) {
            final ZipObserver<T, R>[] s = this.observers;
            final int len = s.length;
            for (int i = 0; i < len; ++i) {
                s[i] = new ZipObserver<T, R>(this, bufferSize);
            }
            this.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i = 0; i < len; ++i) {
                if (this.cancelled) {
                    return;
                }
                sources[i].subscribe(s[i]);
            }
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelSources();
                if (this.getAndIncrement() == 0) {
                    this.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void cancel() {
            this.clear();
            this.cancelSources();
        }
        
        void cancelSources() {
            for (final ZipObserver<?, ?> zs : this.observers) {
                zs.dispose();
            }
        }
        
        void clear() {
            for (final ZipObserver<?, ?> zs : this.observers) {
                zs.queue.clear();
            }
        }
        
        public void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missing = 1;
            final ZipObserver<T, R>[] zs = this.observers;
            final Observer<? super R> a = this.downstream;
            final T[] os = this.row;
            final boolean delayError = this.delayError;
            while (true) {
                int i = 0;
                int emptyCount = 0;
                for (final ZipObserver<T, R> z : zs) {
                    if (os[i] == null) {
                        final boolean d = z.done;
                        final T v = z.queue.poll();
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, empty, a, delayError, z)) {
                            return;
                        }
                        if (!empty) {
                            os[i] = v;
                        }
                        else {
                            ++emptyCount;
                        }
                    }
                    else if (z.done && !delayError) {
                        final Throwable ex = z.error;
                        if (ex != null) {
                            this.cancelled = true;
                            this.cancel();
                            a.onError(ex);
                            return;
                        }
                    }
                    ++i;
                }
                if (emptyCount != 0) {
                    missing = this.addAndGet(-missing);
                    if (missing == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    R v2;
                    try {
                        v2 = Objects.requireNonNull((R)this.zipper.apply(os.clone()), "The zipper returned a null value");
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        this.cancel();
                        a.onError(ex2);
                        return;
                    }
                    a.onNext(v2);
                    Arrays.fill(os, null);
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Observer<? super R> a, final boolean delayError, final ZipObserver<?, ?> source) {
            if (this.cancelled) {
                this.cancel();
                return true;
            }
            if (d) {
                if (delayError) {
                    if (empty) {
                        final Throwable e = source.error;
                        this.cancelled = true;
                        this.cancel();
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        return true;
                    }
                }
                else {
                    final Throwable e = source.error;
                    if (e != null) {
                        this.cancelled = true;
                        this.cancel();
                        a.onError(e);
                        return true;
                    }
                    if (empty) {
                        this.cancelled = true;
                        this.cancel();
                        a.onComplete();
                        return true;
                    }
                }
            }
            return false;
        }
    }
    
    static final class ZipObserver<T, R> implements Observer<T>
    {
        final ZipCoordinator<T, R> parent;
        final SpscLinkedArrayQueue<T> queue;
        volatile boolean done;
        Throwable error;
        final AtomicReference<Disposable> upstream;
        
        ZipObserver(final ZipCoordinator<T, R> parent, final int bufferSize) {
            this.upstream = new AtomicReference<Disposable>();
            this.parent = parent;
            this.queue = new SpscLinkedArrayQueue<T>(bufferSize);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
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
        
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
        }
    }
}
