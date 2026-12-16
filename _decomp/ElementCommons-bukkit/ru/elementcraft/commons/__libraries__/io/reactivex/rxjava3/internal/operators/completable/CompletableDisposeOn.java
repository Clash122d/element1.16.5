// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableDisposeOn extends Completable
{
    final CompletableSource source;
    final Scheduler scheduler;
    
    public CompletableDisposeOn(final CompletableSource source, final Scheduler scheduler) {
        this.source = source;
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new DisposeOnObserver(observer, this.scheduler));
    }
    
    static final class DisposeOnObserver implements CompletableObserver, Disposable, Runnable
    {
        final CompletableObserver downstream;
        final Scheduler scheduler;
        Disposable upstream;
        volatile boolean disposed;
        
        DisposeOnObserver(final CompletableObserver observer, final Scheduler scheduler) {
            this.downstream = observer;
            this.scheduler = scheduler;
        }
        
        @Override
        public void onComplete() {
            if (this.disposed) {
                return;
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.disposed) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.downstream.onError(e);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
            this.scheduler.scheduleDirect(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
        
        @Override
        public void run() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
    }
}
