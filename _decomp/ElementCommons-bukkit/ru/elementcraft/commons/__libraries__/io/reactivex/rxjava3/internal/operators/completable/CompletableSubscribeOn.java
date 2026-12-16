// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableSubscribeOn extends Completable
{
    final CompletableSource source;
    final Scheduler scheduler;
    
    public CompletableSubscribeOn(final CompletableSource source, final Scheduler scheduler) {
        this.source = source;
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final SubscribeOnObserver parent = new SubscribeOnObserver(observer, this.source);
        observer.onSubscribe(parent);
        final Disposable f = this.scheduler.scheduleDirect(parent);
        parent.task.replace(f);
    }
    
    static final class SubscribeOnObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable
    {
        private static final long serialVersionUID = 7000911171163930287L;
        final CompletableObserver downstream;
        final SequentialDisposable task;
        final CompletableSource source;
        
        SubscribeOnObserver(final CompletableObserver actual, final CompletableSource source) {
            this.downstream = actual;
            this.source = source;
            this.task = new SequentialDisposable();
        }
        
        @Override
        public void run() {
            this.source.subscribe(this);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
    }
}
