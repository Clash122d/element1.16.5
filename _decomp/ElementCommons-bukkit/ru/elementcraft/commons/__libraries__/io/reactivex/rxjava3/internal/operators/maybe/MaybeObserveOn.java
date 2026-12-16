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

public final class MaybeObserveOn<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Scheduler scheduler;
    
    public MaybeObserveOn(final MaybeSource<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new ObserveOnMaybeObserver<Object>((MaybeObserver<? super T>)observer, this.scheduler));
    }
    
    static final class ObserveOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 8571289934935992137L;
        final MaybeObserver<? super T> downstream;
        final Scheduler scheduler;
        T value;
        Throwable error;
        
        ObserveOnMaybeObserver(final MaybeObserver<? super T> actual, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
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
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }
        
        @Override
        public void onError(final Throwable e) {
            this.error = e;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }
        
        @Override
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }
        
        @Override
        public void run() {
            final Throwable ex = this.error;
            if (ex != null) {
                this.error = null;
                this.downstream.onError(ex);
            }
            else {
                final T v = this.value;
                if (v != null) {
                    this.value = null;
                    this.downstream.onSuccess(v);
                }
                else {
                    this.downstream.onComplete();
                }
            }
        }
    }
}
