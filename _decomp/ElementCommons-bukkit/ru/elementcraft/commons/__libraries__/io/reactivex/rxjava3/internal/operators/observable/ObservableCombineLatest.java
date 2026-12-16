// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableCombineLatest<T, R> extends Observable<R>
{
    final ObservableSource<? extends T>[] sources;
    final Iterable<? extends ObservableSource<? extends T>> sourcesIterable;
    final Function<? super Object[], ? extends R> combiner;
    final int bufferSize;
    final boolean delayError;
    
    public ObservableCombineLatest(final ObservableSource<? extends T>[] sources, final Iterable<? extends ObservableSource<? extends T>> sourcesIterable, final Function<? super Object[], ? extends R> combiner, final int bufferSize, final boolean delayError) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
        this.combiner = combiner;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super R> observer) {
        ObservableSource<? extends T>[] sources = this.sources;
        int count = 0;
        Label_0117: {
            if (sources == null) {
                sources = new ObservableSource[8];
                try {
                    for (final ObservableSource<? extends T> p : this.sourcesIterable) {
                        if (count == sources.length) {
                            final ObservableSource<? extends T>[] b = new ObservableSource[count + (count >> 2)];
                            System.arraycopy(sources, 0, b, 0, count);
                            sources = b;
                        }
                        sources[count++] = Objects.requireNonNull(p, "The Iterator returned a null ObservableSource");
                    }
                    break Label_0117;
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    EmptyDisposable.error(ex, observer);
                    return;
                }
            }
            count = sources.length;
        }
        if (count == 0) {
            EmptyDisposable.complete(observer);
            return;
        }
        final LatestCoordinator<T, R> lc = new LatestCoordinator<T, R>(observer, this.combiner, count, this.bufferSize, this.delayError);
        lc.subscribe(sources);
    }
    
    static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable
    {
        private static final long serialVersionUID = 8567835998786448817L;
        final Observer<? super R> downstream;
        final Function<? super Object[], ? extends R> combiner;
        final CombinerObserver<T, R>[] observers;
        Object[] latest;
        final SpscLinkedArrayQueue<Object[]> queue;
        final boolean delayError;
        volatile boolean cancelled;
        volatile boolean done;
        final AtomicThrowable errors;
        int active;
        int complete;
        
        LatestCoordinator(final Observer<? super R> actual, final Function<? super Object[], ? extends R> combiner, final int count, final int bufferSize, final boolean delayError) {
            this.errors = new AtomicThrowable();
            this.downstream = actual;
            this.combiner = combiner;
            this.delayError = delayError;
            this.latest = new Object[count];
            final CombinerObserver<T, R>[] as = new CombinerObserver[count];
            for (int i = 0; i < count; ++i) {
                as[i] = new CombinerObserver<T, R>(this, i);
            }
            this.observers = as;
            this.queue = new SpscLinkedArrayQueue<Object[]>(bufferSize);
        }
        
        public void subscribe(final ObservableSource<? extends T>[] sources) {
            final Observer<T>[] as = this.observers;
            final int len = as.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < len; ++i) {
                if (this.done || this.cancelled) {
                    return;
                }
                sources[i].subscribe(as[i]);
            }
        }
        
        @Override
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelSources();
                this.drain();
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void cancelSources() {
            for (final CombinerObserver<T, R> observer : this.observers) {
                observer.dispose();
            }
        }
        
        void clear(final SpscLinkedArrayQueue<?> q) {
            synchronized (this) {
                this.latest = null;
            }
            q.clear();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final SpscLinkedArrayQueue<Object[]> q = this.queue;
            final Observer<? super R> a = this.downstream;
            final boolean delayError = this.delayError;
            int missed = 1;
            while (!this.cancelled) {
                if (!delayError && this.errors.get() != null) {
                    this.cancelSources();
                    this.clear(q);
                    this.errors.tryTerminateConsumer(a);
                    return;
                }
                final boolean d = this.done;
                final Object[] s = q.poll();
                final boolean empty = s == null;
                if (d && empty) {
                    this.clear(q);
                    this.errors.tryTerminateConsumer(a);
                    return;
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    R v;
                    try {
                        v = Objects.requireNonNull((R)this.combiner.apply(s), "The combiner returned a null value");
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.errors.tryAddThrowableOrReport(ex);
                        this.cancelSources();
                        this.clear(q);
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    a.onNext(v);
                }
            }
            this.clear(q);
            this.errors.tryTerminateAndReport();
        }
        
        void innerNext(final int index, final T item) {
            boolean shouldDrain = false;
            synchronized (this) {
                final Object[] latest = this.latest;
                if (latest == null) {
                    return;
                }
                final Object o = latest[index];
                int a = this.active;
                if (o == null) {
                    this.active = ++a;
                }
                latest[index] = item;
                if (a == latest.length) {
                    this.queue.offer(latest.clone());
                    shouldDrain = true;
                }
            }
            if (shouldDrain) {
                this.drain();
            }
        }
        
        void innerError(final int index, final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                boolean cancelOthers = true;
                if (this.delayError) {
                    synchronized (this) {
                        final Object[] latest = this.latest;
                        if (latest == null) {
                            return;
                        }
                        cancelOthers = (latest[index] == null);
                        if (cancelOthers || ++this.complete == latest.length) {
                            this.done = true;
                        }
                    }
                }
                if (cancelOthers) {
                    this.cancelSources();
                }
                this.drain();
            }
        }
        
        void innerComplete(final int index) {
            boolean cancelOthers = false;
            synchronized (this) {
                final Object[] latest = this.latest;
                if (latest == null) {
                    return;
                }
                cancelOthers = (latest[index] == null);
                if (cancelOthers || ++this.complete == latest.length) {
                    this.done = true;
                }
            }
            if (cancelOthers) {
                this.cancelSources();
            }
            this.drain();
        }
    }
    
    static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T>
    {
        private static final long serialVersionUID = -4823716997131257941L;
        final LatestCoordinator<T, R> parent;
        final int index;
        
        CombinerObserver(final LatestCoordinator<T, R> parent, final int index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final T t) {
            this.parent.innerNext(this.index, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this.index, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
}
