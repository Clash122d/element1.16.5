// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleObserveOn<T> extends Single<T>
{
    final SingleSource<T> source;
    final Scheduler scheduler;
    
    public SingleObserveOn(final SingleSource<T> source, final Scheduler scheduler) {
        this.source = source;
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new ObserveOnSingleObserver<Object>(observer, this.scheduler));
    }
    
    static final class ObserveOnSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 3528003840217436037L;
        final SingleObserver<? super T> downstream;
        final Scheduler scheduler;
        T value;
        Throwable error;
        
        ObserveOnSingleObserver(final SingleObserver<? super T> actual, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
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
            final Disposable d = this.scheduler.scheduleDirect(this);
            DisposableHelper.replace(this, d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.error = e;
            final Disposable d = this.scheduler.scheduleDirect(this);
            DisposableHelper.replace(this, d);
        }
        
        @Override
        public void run() {
            final Throwable ex = this.error;
            if (ex != null) {
                this.downstream.onError(ex);
            }
            else {
                this.downstream.onSuccess(this.value);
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
    }
}
