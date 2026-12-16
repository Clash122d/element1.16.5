// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;

public final class UnicastSubject<T> extends Subject<T>
{
    final SpscLinkedArrayQueue<T> queue;
    final AtomicReference<Observer<? super T>> downstream;
    final AtomicReference<Runnable> onTerminate;
    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    Throwable error;
    final AtomicBoolean once;
    final BasicIntQueueDisposable<T> wip;
    boolean enableOperatorFusion;
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> create() {
        return new UnicastSubject<T>(Observable.bufferSize(), null, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> create(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new UnicastSubject<T>(capacityHint, null, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> create(final int capacityHint, @NonNull final Runnable onTerminate) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        Objects.requireNonNull(onTerminate, "onTerminate");
        return new UnicastSubject<T>(capacityHint, onTerminate, true);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> create(final int capacityHint, @NonNull final Runnable onTerminate, final boolean delayError) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        Objects.requireNonNull(onTerminate, "onTerminate");
        return new UnicastSubject<T>(capacityHint, onTerminate, delayError);
    }
    
    @CheckReturnValue
    @NonNull
    public static <T> UnicastSubject<T> create(final boolean delayError) {
        return new UnicastSubject<T>(Observable.bufferSize(), null, delayError);
    }
    
    UnicastSubject(final int capacityHint, final Runnable onTerminate, final boolean delayError) {
        this.queue = new SpscLinkedArrayQueue<T>(capacityHint);
        this.onTerminate = new AtomicReference<Runnable>(onTerminate);
        this.delayError = delayError;
        this.downstream = new AtomicReference<Observer<? super T>>();
        this.once = new AtomicBoolean();
        this.wip = new UnicastQueueDisposable();
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        if (!this.once.get() && this.once.compareAndSet(false, true)) {
            observer.onSubscribe(this.wip);
            this.downstream.lazySet(observer);
            if (this.disposed) {
                this.downstream.lazySet(null);
                return;
            }
            this.drain();
        }
        else {
            EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), observer);
        }
    }
    
    void doTerminate() {
        final Runnable r = this.onTerminate.get();
        if (r != null && this.onTerminate.compareAndSet(r, null)) {
            r.run();
        }
    }
    
    @Override
    public void onSubscribe(final Disposable d) {
        if (this.done || this.disposed) {
            d.dispose();
        }
    }
    
    @Override
    public void onNext(final T t) {
        ExceptionHelper.nullCheck(t, "onNext called with a null value.");
        if (this.done || this.disposed) {
            return;
        }
        this.queue.offer(t);
        this.drain();
    }
    
    @Override
    public void onError(final Throwable t) {
        ExceptionHelper.nullCheck(t, "onError called with a null Throwable.");
        if (this.done || this.disposed) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.error = t;
        this.done = true;
        this.doTerminate();
        this.drain();
    }
    
    @Override
    public void onComplete() {
        if (this.done || this.disposed) {
            return;
        }
        this.done = true;
        this.doTerminate();
        this.drain();
    }
    
    void drainNormal(final Observer<? super T> a) {
        int missed = 1;
        final SimpleQueue<T> q = this.queue;
        final boolean failFast = !this.delayError;
        boolean canBeError = true;
        while (!this.disposed) {
            final boolean d = this.done;
            final T v = this.queue.poll();
            final boolean empty = v == null;
            if (d) {
                if (failFast && canBeError) {
                    if (this.failedFast(q, a)) {
                        return;
                    }
                    canBeError = false;
                }
                if (empty) {
                    this.errorOrComplete(a);
                    return;
                }
            }
            if (empty) {
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
                continue;
            }
            else {
                a.onNext(v);
            }
        }
        this.downstream.lazySet(null);
        q.clear();
    }
    
    void drainFused(final Observer<? super T> a) {
        int missed = 1;
        final SpscLinkedArrayQueue<T> q = this.queue;
        final boolean failFast = !this.delayError;
        while (!this.disposed) {
            final boolean d = this.done;
            if (failFast && d && this.failedFast(q, a)) {
                return;
            }
            a.onNext(null);
            if (d) {
                this.errorOrComplete(a);
                return;
            }
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
        this.downstream.lazySet(null);
    }
    
    void errorOrComplete(final Observer<? super T> a) {
        this.downstream.lazySet(null);
        final Throwable ex = this.error;
        if (ex != null) {
            a.onError(ex);
        }
        else {
            a.onComplete();
        }
    }
    
    boolean failedFast(final SimpleQueue<T> q, final Observer<? super T> a) {
        final Throwable ex = this.error;
        if (ex != null) {
            this.downstream.lazySet(null);
            q.clear();
            a.onError(ex);
            return true;
        }
        return false;
    }
    
    void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        Observer<? super T> a = this.downstream.get();
        int missed = 1;
        while (a == null) {
            missed = this.wip.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
            a = this.downstream.get();
        }
        if (this.enableOperatorFusion) {
            this.drainFused(a);
        }
        else {
            this.drainNormal(a);
        }
    }
    
    @CheckReturnValue
    @Override
    public boolean hasObservers() {
        return this.downstream.get() != null;
    }
    
    @CheckReturnValue
    @Nullable
    @Override
    public Throwable getThrowable() {
        if (this.done) {
            return this.error;
        }
        return null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasThrowable() {
        return this.done && this.error != null;
    }
    
    @CheckReturnValue
    @Override
    public boolean hasComplete() {
        return this.done && this.error == null;
    }
    
    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T>
    {
        private static final long serialVersionUID = 7926949470189395511L;
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                UnicastSubject.this.enableOperatorFusion = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            return UnicastSubject.this.queue.poll();
        }
        
        @Override
        public boolean isEmpty() {
            return UnicastSubject.this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            UnicastSubject.this.queue.clear();
        }
        
        @Override
        public void dispose() {
            if (!UnicastSubject.this.disposed) {
                UnicastSubject.this.disposed = true;
                UnicastSubject.this.doTerminate();
                UnicastSubject.this.downstream.lazySet(null);
                if (UnicastSubject.this.wip.getAndIncrement() == 0) {
                    UnicastSubject.this.downstream.lazySet(null);
                    if (!UnicastSubject.this.enableOperatorFusion) {
                        UnicastSubject.this.queue.clear();
                    }
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return UnicastSubject.this.disposed;
        }
    }
}
