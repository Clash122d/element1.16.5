// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleTimeout<T> extends Single<T>
{
    final SingleSource<T> source;
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final SingleSource<? extends T> other;
    
    public SingleTimeout(final SingleSource<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final SingleSource<? extends T> other) {
        this.source = source;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        final TimeoutMainObserver<T> parent = new TimeoutMainObserver<T>(observer, this.other, this.timeout, this.unit);
        observer.onSubscribe(parent);
        DisposableHelper.replace(parent.task, this.scheduler.scheduleDirect(parent, this.timeout, this.unit));
        this.source.subscribe(parent);
    }
    
    static final class TimeoutMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Runnable, Disposable
    {
        private static final long serialVersionUID = 37497744973048446L;
        final SingleObserver<? super T> downstream;
        final AtomicReference<Disposable> task;
        final TimeoutFallbackObserver<T> fallback;
        SingleSource<? extends T> other;
        final long timeout;
        final TimeUnit unit;
        
        TimeoutMainObserver(final SingleObserver<? super T> actual, final SingleSource<? extends T> other, final long timeout, final TimeUnit unit) {
            this.downstream = actual;
            this.other = other;
            this.timeout = timeout;
            this.unit = unit;
            this.task = new AtomicReference<Disposable>();
            if (other != null) {
                this.fallback = new TimeoutFallbackObserver<T>(actual);
            }
            else {
                this.fallback = null;
            }
        }
        
        @Override
        public void run() {
            if (DisposableHelper.dispose(this)) {
                final SingleSource<? extends T> other = this.other;
                if (other == null) {
                    this.downstream.onError(new TimeoutException(ExceptionHelper.timeoutMessage(this.timeout, this.unit)));
                }
                else {
                    this.other = null;
                    other.subscribe(this.fallback);
                }
            }
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T t) {
            final Disposable d = this.get();
            if (d != DisposableHelper.DISPOSED && this.compareAndSet(d, DisposableHelper.DISPOSED)) {
                DisposableHelper.dispose(this.task);
                this.downstream.onSuccess(t);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            final Disposable d = this.get();
            if (d != DisposableHelper.DISPOSED && this.compareAndSet(d, DisposableHelper.DISPOSED)) {
                DisposableHelper.dispose(this.task);
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.task);
            if (this.fallback != null) {
                DisposableHelper.dispose(this.fallback);
            }
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>
        {
            private static final long serialVersionUID = 2071387740092105509L;
            final SingleObserver<? super T> downstream;
            
            TimeoutFallbackObserver(final SingleObserver<? super T> downstream) {
                this.downstream = downstream;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final T t) {
                this.downstream.onSuccess(t);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.downstream.onError(e);
            }
        }
    }
}
