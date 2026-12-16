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

public final class MaybeUnsubscribeOn<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Scheduler scheduler;
    
    public MaybeUnsubscribeOn(final MaybeSource<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new UnsubscribeOnMaybeObserver<Object>((MaybeObserver<? super T>)observer, this.scheduler));
    }
    
    static final class UnsubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable
    {
        private static final long serialVersionUID = 3256698449646456986L;
        final MaybeObserver<? super T> downstream;
        final Scheduler scheduler;
        Disposable ds;
        
        UnsubscribeOnMaybeObserver(final MaybeObserver<? super T> actual, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
        }
        
        @Override
        public void dispose() {
            final Disposable d = this.getAndSet(DisposableHelper.DISPOSED);
            if (d != DisposableHelper.DISPOSED) {
                this.ds = d;
                this.scheduler.scheduleDirect(this);
            }
        }
        
        @Override
        public void run() {
            this.ds.dispose();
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
            this.downstream.onSuccess(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
