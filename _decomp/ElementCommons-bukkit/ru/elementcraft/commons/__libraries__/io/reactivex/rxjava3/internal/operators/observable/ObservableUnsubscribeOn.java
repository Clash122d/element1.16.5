// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class ObservableUnsubscribeOn<T> extends AbstractObservableWithUpstream<T, T>
{
    final Scheduler scheduler;
    
    public ObservableUnsubscribeOn(final ObservableSource<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new UnsubscribeObserver<Object>((Observer<? super T>)t, this.scheduler));
    }
    
    static final class UnsubscribeObserver<T> extends AtomicBoolean implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = 1015244841293359600L;
        final Observer<? super T> downstream;
        final Scheduler scheduler;
        Disposable upstream;
        
        UnsubscribeObserver(final Observer<? super T> actual, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.get()) {
                this.downstream.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get()) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.get()) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void dispose() {
            if (this.compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new DisposeTask());
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.get();
        }
        
        final class DisposeTask implements Runnable
        {
            @Override
            public void run() {
                UnsubscribeObserver.this.upstream.dispose();
            }
        }
    }
}
