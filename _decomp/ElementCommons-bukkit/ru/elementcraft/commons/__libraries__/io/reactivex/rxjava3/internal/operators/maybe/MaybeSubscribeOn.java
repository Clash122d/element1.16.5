// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class MaybeSubscribeOn<T> extends AbstractMaybeWithUpstream<T, T>
{
    final Scheduler scheduler;
    
    public MaybeSubscribeOn(final MaybeSource<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final SubscribeOnMaybeObserver<T> parent = new SubscribeOnMaybeObserver<T>(observer);
        observer.onSubscribe(parent);
        parent.task.replace(this.scheduler.scheduleDirect(new SubscribeTask<Object>(parent, this.source)));
    }
    
    static final class SubscribeTask<T> implements Runnable
    {
        final MaybeObserver<? super T> observer;
        final MaybeSource<T> source;
        
        SubscribeTask(final MaybeObserver<? super T> observer, final MaybeSource<T> source) {
            this.observer = observer;
            this.source = source;
        }
        
        @Override
        public void run() {
            this.source.subscribe(this.observer);
        }
    }
    
    static final class SubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        final SequentialDisposable task;
        private static final long serialVersionUID = 8571289934935992137L;
        final MaybeObserver<? super T> downstream;
        
        SubscribeOnMaybeObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
            this.task = new SequentialDisposable();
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
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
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
