// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final boolean delayErrors;
    
    public ObservableFlatMapMaybe(final ObservableSource<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayError) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayError;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        this.source.subscribe(new FlatMapMaybeObserver<Object, Object>(observer, this.mapper, this.delayErrors));
    }
    
    static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 8600231336733376951L;
        final Observer<? super R> downstream;
        final boolean delayErrors;
        final CompositeDisposable set;
        final AtomicInteger active;
        final AtomicThrowable errors;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final AtomicReference<SpscLinkedArrayQueue<R>> queue;
        Disposable upstream;
        volatile boolean cancelled;
        
        FlatMapMaybeObserver(final Observer<? super R> actual, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
            this.downstream = actual;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.set = new CompositeDisposable();
            this.errors = new AtomicThrowable();
            this.active = new AtomicInteger(1);
            this.queue = new AtomicReference<SpscLinkedArrayQueue<R>>();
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
            MaybeSource<? extends R> ms;
            try {
                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(t), "The mapper returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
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
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void innerSuccess(final InnerObserver inner, final R value) {
            this.set.delete(inner);
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                this.downstream.onNext(value);
                final boolean d = this.active.decrementAndGet() == 0;
                final SpscLinkedArrayQueue<R> q = this.queue.get();
                if (d && (q == null || q.isEmpty())) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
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
            current = new SpscLinkedArrayQueue<R>(Observable.bufferSize());
            if (this.queue.compareAndSet(null, current)) {
                return current;
            }
            return this.queue.get();
        }
        
        void innerError(final InnerObserver inner, final Throwable e) {
            this.set.delete(inner);
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.set.dispose();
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
                if (d && (q == null || q.isEmpty())) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
                this.drainLoop();
            }
            else {
                this.active.decrementAndGet();
                this.drain();
            }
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
            final Observer<? super R> a = this.downstream;
            final AtomicInteger n = this.active;
            final AtomicReference<SpscLinkedArrayQueue<R>> qr = this.queue;
            while (!this.cancelled) {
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
            this.clear();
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
                FlatMapMaybeObserver.this.innerSuccess(this, value);
            }
            
            @Override
            public void onError(final Throwable e) {
                FlatMapMaybeObserver.this.innerError(this, e);
            }
            
            @Override
            public void onComplete() {
                FlatMapMaybeObserver.this.innerComplete(this);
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
