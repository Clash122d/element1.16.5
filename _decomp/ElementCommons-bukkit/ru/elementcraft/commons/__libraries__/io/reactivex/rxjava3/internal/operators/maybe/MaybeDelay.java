// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class MaybeDelay<T> extends AbstractMaybeWithUpstream<T, T>
{
    final long delay;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean delayError;
    
    public MaybeDelay(final MaybeSource<T> source, final long delay, final TimeUnit unit, final Scheduler scheduler, final boolean delayError) {
        super(source);
        this.delay = delay;
        this.unit = unit;
        this.scheduler = scheduler;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new DelayMaybeObserver<Object>((MaybeObserver<? super T>)observer, this.delay, this.unit, this.scheduler, this.delayError));
    }
    
    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 5566860102500855068L;
        final MaybeObserver<? super T> downstream;
        final long delay;
        final TimeUnit unit;
        final Scheduler scheduler;
        final boolean delayError;
        T value;
        Throwable error;
        
        DelayMaybeObserver(final MaybeObserver<? super T> actual, final long delay, final TimeUnit unit, final Scheduler scheduler, final boolean delayError) {
            this.downstream = actual;
            this.delay = delay;
            this.unit = unit;
            this.scheduler = scheduler;
            this.delayError = delayError;
        }
        
        @Override
        public void run() {
            final Throwable ex = this.error;
            if (ex != null) {
                this.downstream.onError(ex);
            }
            else {
                final T v = this.value;
                if (v != null) {
                    this.downstream.onSuccess(v);
                }
                else {
                    this.downstream.onComplete();
                }
            }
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
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.setOnce(this, d)) {
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.value = value;
            this.schedule(this.delay);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.error = e;
            this.schedule(this.delayError ? this.delay : 0L);
        }
        
        @Override
        public void onComplete() {
            this.schedule(this.delay);
        }
        
        void schedule(final long delay) {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, delay, this.unit));
        }
    }
}
