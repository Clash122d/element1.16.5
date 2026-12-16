// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableEmitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableOnSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableCreate<T> extends Observable<T>
{
    final ObservableOnSubscribe<T> source;
    
    public ObservableCreate(final ObservableOnSubscribe<T> source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        final CreateEmitter<T> parent = new CreateEmitter<T>(observer);
        observer.onSubscribe(parent);
        try {
            this.source.subscribe(parent);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            parent.onError(ex);
        }
    }
    
    static final class CreateEmitter<T> extends AtomicReference<Disposable> implements ObservableEmitter<T>, Disposable
    {
        private static final long serialVersionUID = -3434801548987643227L;
        final Observer<? super T> observer;
        
        CreateEmitter(final Observer<? super T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void onNext(final T t) {
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            if (!this.isDisposed()) {
                this.observer.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.tryOnError(t)) {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public boolean tryOnError(Throwable t) {
            if (t == null) {
                t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
            }
            if (!this.isDisposed()) {
                try {
                    this.observer.onError(t);
                }
                finally {
                    this.dispose();
                }
                return true;
            }
            return false;
        }
        
        @Override
        public void onComplete() {
            if (!this.isDisposed()) {
                try {
                    this.observer.onComplete();
                }
                finally {
                    this.dispose();
                }
            }
        }
        
        @Override
        public void setDisposable(final Disposable d) {
            DisposableHelper.set(this, d);
        }
        
        @Override
        public void setCancellable(final Cancellable c) {
            this.setDisposable(new CancellableDisposable(c));
        }
        
        @Override
        public ObservableEmitter<T> serialize() {
            return new SerializedEmitter<T>(this);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public String toString() {
            return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
        }
    }
    
    static final class SerializedEmitter<T> extends AtomicInteger implements ObservableEmitter<T>
    {
        private static final long serialVersionUID = 4883307006032401862L;
        final ObservableEmitter<T> emitter;
        final AtomicThrowable errors;
        final SpscLinkedArrayQueue<T> queue;
        volatile boolean done;
        
        SerializedEmitter(final ObservableEmitter<T> emitter) {
            this.emitter = emitter;
            this.errors = new AtomicThrowable();
            this.queue = new SpscLinkedArrayQueue<T>(16);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                this.emitter.onNext(t);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimpleQueue<T> q = this.queue;
                synchronized (q) {
                    q.offer(t);
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.tryOnError(t)) {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public boolean tryOnError(Throwable t) {
            if (this.done || this.emitter.isDisposed()) {
                return false;
            }
            if (t == null) {
                t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
            }
            if (this.errors.tryAddThrowable(t)) {
                this.done = true;
                this.drain();
                return true;
            }
            return false;
        }
        
        @Override
        public void onComplete() {
            if (this.done || this.emitter.isDisposed()) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final ObservableEmitter<T> e = this.emitter;
            final SpscLinkedArrayQueue<T> q = this.queue;
            final AtomicThrowable errors = this.errors;
            int missed = 1;
            while (!e.isDisposed()) {
                if (errors.get() != null) {
                    q.clear();
                    errors.tryTerminateConsumer(e);
                    return;
                }
                final boolean d = this.done;
                final T v = q.poll();
                final boolean empty = v == null;
                if (d && empty) {
                    e.onComplete();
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
                    e.onNext(v);
                }
            }
            q.clear();
        }
        
        @Override
        public void setDisposable(final Disposable d) {
            this.emitter.setDisposable(d);
        }
        
        @Override
        public void setCancellable(final Cancellable c) {
            this.emitter.setCancellable(c);
        }
        
        @Override
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }
        
        @Override
        public ObservableEmitter<T> serialize() {
            return this;
        }
        
        @Override
        public String toString() {
            return this.emitter.toString();
        }
    }
}
