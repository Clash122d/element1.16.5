// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T>
{
    final MaybeSource<? extends T> other;
    
    public ObservableMergeWithMaybe(final Observable<T> source, final MaybeSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final MergeWithObserver<T> parent = new MergeWithObserver<T>(observer);
        observer.onSubscribe(parent);
        this.source.subscribe((Observer<? super T>)parent);
        this.other.subscribe(parent.otherObserver);
    }
    
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -4592979584110982903L;
        final Observer<? super T> downstream;
        final AtomicReference<Disposable> mainDisposable;
        final OtherObserver<T> otherObserver;
        final AtomicThrowable errors;
        volatile SimplePlainQueue<T> queue;
        T singleItem;
        volatile boolean disposed;
        volatile boolean mainDone;
        volatile int otherState;
        static final int OTHER_STATE_HAS_VALUE = 1;
        static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
        
        MergeWithObserver(final Observer<? super T> downstream) {
            this.downstream = downstream;
            this.mainDisposable = new AtomicReference<Disposable>();
            this.otherObserver = new OtherObserver<T>(this);
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.mainDisposable, d);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.compareAndSet(0, 1)) {
                this.downstream.onNext(t);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimplePlainQueue<T> q = this.getOrCreateQueue();
                q.offer(t);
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
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.mainDisposable.get());
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            DisposableHelper.dispose(this.mainDisposable);
            DisposableHelper.dispose(this.otherObserver);
            this.errors.tryTerminateAndReport();
            if (this.getAndIncrement() == 0) {
                this.queue = null;
                this.singleItem = null;
            }
        }
        
        void otherSuccess(final T value) {
            if (this.compareAndSet(0, 1)) {
                this.downstream.onNext(value);
                this.otherState = 2;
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
                DisposableHelper.dispose(this.mainDisposable);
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
                q = new SpscLinkedArrayQueue<T>(Observable.bufferSize());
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
            final Observer<? super T> actual = this.downstream;
            int missed = 1;
            while (!this.disposed) {
                if (this.errors.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    this.errors.tryTerminateConsumer(actual);
                    return;
                }
                int os = this.otherState;
                if (os == 1) {
                    final T v = this.singleItem;
                    this.singleItem = null;
                    this.otherState = 2;
                    os = 2;
                    actual.onNext(v);
                }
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
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    actual.onNext(v2);
                }
            }
            this.singleItem = null;
            this.queue = null;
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
