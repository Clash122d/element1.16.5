// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Collection;

public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractObservableWithUpstream<T, U>
{
    final Supplier<U> bufferSupplier;
    final ObservableSource<? extends Open> bufferOpen;
    final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose;
    
    public ObservableBufferBoundary(final ObservableSource<T> source, final ObservableSource<? extends Open> bufferOpen, final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose, final Supplier<U> bufferSupplier) {
        super(source);
        this.bufferOpen = bufferOpen;
        this.bufferClose = bufferClose;
        this.bufferSupplier = bufferSupplier;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super U> t) {
        final BufferBoundaryObserver<T, U, Open, Close> parent = new BufferBoundaryObserver<T, U, Open, Close>(t, this.bufferOpen, this.bufferClose, this.bufferSupplier);
        t.onSubscribe(parent);
        this.source.subscribe((Observer<? super T>)parent);
    }
    
    static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -8466418554264089604L;
        final Observer<? super C> downstream;
        final Supplier<C> bufferSupplier;
        final ObservableSource<? extends Open> bufferOpen;
        final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose;
        final CompositeDisposable observers;
        final AtomicReference<Disposable> upstream;
        final AtomicThrowable errors;
        volatile boolean done;
        final SpscLinkedArrayQueue<C> queue;
        volatile boolean cancelled;
        long index;
        Map<Long, C> buffers;
        
        BufferBoundaryObserver(final Observer<? super C> actual, final ObservableSource<? extends Open> bufferOpen, final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose, final Supplier<C> bufferSupplier) {
            this.downstream = actual;
            this.bufferSupplier = bufferSupplier;
            this.bufferOpen = bufferOpen;
            this.bufferClose = bufferClose;
            this.queue = new SpscLinkedArrayQueue<C>(Observable.bufferSize());
            this.observers = new CompositeDisposable();
            this.upstream = new AtomicReference<Disposable>();
            this.buffers = new LinkedHashMap<Long, C>();
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this.upstream, d)) {
                final BufferOpenObserver<Open> open = new BufferOpenObserver<Open>(this);
                this.observers.add(open);
                this.bufferOpen.subscribe(open);
            }
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                for (final C b : bufs.values()) {
                    b.add(t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.observers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.observers.dispose();
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                for (final C b : bufs.values()) {
                    this.queue.offer(b);
                }
                this.buffers = null;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void dispose() {
            if (DisposableHelper.dispose(this.upstream)) {
                this.cancelled = true;
                this.observers.dispose();
                synchronized (this) {
                    this.buffers = null;
                }
                if (this.getAndIncrement() != 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
        
        void open(final Open token) {
            C buf;
            ObservableSource<? extends Close> p;
            try {
                buf = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null Collection");
                p = Objects.requireNonNull((ObservableSource<? extends Close>)this.bufferClose.apply(token), "The bufferClose returned a null ObservableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                DisposableHelper.dispose(this.upstream);
                this.onError(ex);
                return;
            }
            final long idx = this.index++;
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                bufs.put(idx, buf);
            }
            final BufferCloseObserver<T, C> bc = new BufferCloseObserver<T, C>(this, idx);
            this.observers.add(bc);
            p.subscribe(bc);
        }
        
        void openComplete(final BufferOpenObserver<Open> os) {
            this.observers.delete(os);
            if (this.observers.size() == 0) {
                DisposableHelper.dispose(this.upstream);
                this.done = true;
                this.drain();
            }
        }
        
        void close(final BufferCloseObserver<T, C> closer, final long idx) {
            this.observers.delete(closer);
            boolean makeDone = false;
            if (this.observers.size() == 0) {
                makeDone = true;
                DisposableHelper.dispose(this.upstream);
            }
            synchronized (this) {
                final Map<Long, C> bufs = this.buffers;
                if (bufs == null) {
                    return;
                }
                this.queue.offer(this.buffers.remove(idx));
            }
            if (makeDone) {
                this.done = true;
            }
            this.drain();
        }
        
        void boundaryError(final Disposable observer, final Throwable ex) {
            DisposableHelper.dispose(this.upstream);
            this.observers.delete(observer);
            this.onError(ex);
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super C> a = this.downstream;
            final SpscLinkedArrayQueue<C> q = this.queue;
            while (!this.cancelled) {
                final boolean d = this.done;
                if (d && this.errors.get() != null) {
                    q.clear();
                    this.errors.tryTerminateConsumer(a);
                    return;
                }
                final C v = q.poll();
                final boolean empty = v == null;
                if (d && empty) {
                    a.onComplete();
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
                    a.onNext(v);
                }
            }
            q.clear();
        }
        
        static final class BufferOpenObserver<Open> extends AtomicReference<Disposable> implements Observer<Open>, Disposable
        {
            private static final long serialVersionUID = -8498650778633225126L;
            final BufferBoundaryObserver<?, ?, Open, ?> parent;
            
            BufferOpenObserver(final BufferBoundaryObserver<?, ?, Open, ?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onNext(final Open t) {
                this.parent.open(t);
            }
            
            @Override
            public void onError(final Throwable t) {
                this.lazySet(DisposableHelper.DISPOSED);
                this.parent.boundaryError(this, t);
            }
            
            @Override
            public void onComplete() {
                this.lazySet(DisposableHelper.DISPOSED);
                this.parent.openComplete(this);
            }
            
            @Override
            public void dispose() {
                DisposableHelper.dispose(this);
            }
            
            @Override
            public boolean isDisposed() {
                return this.get() == DisposableHelper.DISPOSED;
            }
        }
    }
    
    static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<Disposable> implements Observer<Object>, Disposable
    {
        private static final long serialVersionUID = -8498650778633225126L;
        final BufferBoundaryObserver<T, C, ?, ?> parent;
        final long index;
        
        BufferCloseObserver(final BufferBoundaryObserver<T, C, ?, ?> parent, final long index) {
            this.parent = parent;
            this.index = index;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final Object t) {
            final Disposable upstream = this.get();
            if (upstream != DisposableHelper.DISPOSED) {
                this.lazySet(DisposableHelper.DISPOSED);
                upstream.dispose();
                this.parent.close(this, this.index);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get() != DisposableHelper.DISPOSED) {
                this.lazySet(DisposableHelper.DISPOSED);
                this.parent.boundaryError(this, t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.get() != DisposableHelper.DISPOSED) {
                this.lazySet(DisposableHelper.DISPOSED);
                this.parent.close(this, this.index);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }
    }
}
