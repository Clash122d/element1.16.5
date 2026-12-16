// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableTimeoutTimed<T> extends AbstractObservableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final ObservableSource<? extends T> other;
    
    public ObservableTimeoutTimed(final Observable<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final ObservableSource<? extends T> other) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        if (this.other == null) {
            final TimeoutObserver<T> parent = new TimeoutObserver<T>(observer, this.timeout, this.unit, this.scheduler.createWorker());
            observer.onSubscribe(parent);
            parent.startTimeout(0L);
            this.source.subscribe((Observer<? super T>)parent);
        }
        else {
            final TimeoutFallbackObserver<T> parent2 = new TimeoutFallbackObserver<T>(observer, this.timeout, this.unit, this.scheduler.createWorker(), this.other);
            observer.onSubscribe(parent2);
            parent2.startTimeout(0L);
            this.source.subscribe((Observer<? super T>)parent2);
        }
    }
    
    static final class TimeoutObserver<T> extends AtomicLong implements Observer<T>, Disposable, TimeoutSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Observer<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final SequentialDisposable task;
        final AtomicReference<Disposable> upstream;
        
        TimeoutObserver(final Observer<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker) {
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.get();
            if (idx == Long.MAX_VALUE || !this.compareAndSet(idx, idx + 1L)) {
                return;
            }
            this.task.get().dispose();
            this.downstream.onNext(t);
            this.startTimeout(idx + 1L);
        }
        
        void startTimeout(final long nextIndex) {
            this.task.replace(this.worker.schedule(new TimeoutTask(nextIndex, this), this.timeout, this.unit));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.worker.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.timeoutMessage(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            this.worker.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }
    }
    
    static final class TimeoutTask implements Runnable
    {
        final TimeoutSupport parent;
        final long idx;
        
        TimeoutTask(final long idx, final TimeoutSupport parent) {
            this.idx = idx;
            this.parent = parent;
        }
        
        @Override
        public void run() {
            this.parent.onTimeout(this.idx);
        }
    }
    
    static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, TimeoutSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Observer<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final SequentialDisposable task;
        final AtomicLong index;
        final AtomicReference<Disposable> upstream;
        ObservableSource<? extends T> fallback;
        
        TimeoutFallbackObserver(final Observer<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final ObservableSource<? extends T> fallback) {
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.fallback = fallback;
            this.task = new SequentialDisposable();
            this.index = new AtomicLong();
            this.upstream = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.upstream, d);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.index.get();
            if (idx == Long.MAX_VALUE || !this.index.compareAndSet(idx, idx + 1L)) {
                return;
            }
            this.task.get().dispose();
            this.downstream.onNext(t);
            this.startTimeout(idx + 1L);
        }
        
        void startTimeout(final long nextIndex) {
            this.task.replace(this.worker.schedule(new TimeoutTask(nextIndex, this), this.timeout, this.unit));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.worker.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.upstream);
                final ObservableSource<? extends T> f = this.fallback;
                this.fallback = null;
                f.subscribe(new FallbackObserver<Object>(this.downstream, this));
                this.worker.dispose();
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this);
            this.worker.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
    
    static final class FallbackObserver<T> implements Observer<T>
    {
        final Observer<? super T> downstream;
        final AtomicReference<Disposable> arbiter;
        
        FallbackObserver(final Observer<? super T> actual, final AtomicReference<Disposable> arbiter) {
            this.downstream = actual;
            this.arbiter = arbiter;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.replace(this.arbiter, d);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
    
    interface TimeoutSupport
    {
        void onTimeout(final long idx);
    }
}
