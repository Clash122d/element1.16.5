// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableTimeout extends Completable
{
    final CompletableSource source;
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final CompletableSource other;
    
    public CompletableTimeout(final CompletableSource source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final CompletableSource other) {
        this.source = source;
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.other = other;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final CompositeDisposable set = new CompositeDisposable();
        observer.onSubscribe(set);
        final AtomicBoolean once = new AtomicBoolean();
        final Disposable timer = this.scheduler.scheduleDirect(new DisposeTask(once, set, observer), this.timeout, this.unit);
        set.add(timer);
        this.source.subscribe(new TimeOutObserver(set, once, observer));
    }
    
    static final class TimeOutObserver implements CompletableObserver
    {
        private final CompositeDisposable set;
        private final AtomicBoolean once;
        private final CompletableObserver downstream;
        
        TimeOutObserver(final CompositeDisposable set, final AtomicBoolean once, final CompletableObserver observer) {
            this.set = set;
            this.once = once;
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.once.compareAndSet(false, true)) {
                this.set.dispose();
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.once.compareAndSet(false, true)) {
                this.set.dispose();
                this.downstream.onComplete();
            }
        }
    }
    
    final class DisposeTask implements Runnable
    {
        private final AtomicBoolean once;
        final CompositeDisposable set;
        final CompletableObserver downstream;
        
        DisposeTask(final AtomicBoolean once, final CompositeDisposable set, final CompletableObserver observer) {
            this.once = once;
            this.set = set;
            this.downstream = observer;
        }
        
        @Override
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.set.clear();
                if (CompletableTimeout.this.other == null) {
                    this.downstream.onError(new TimeoutException(ExceptionHelper.timeoutMessage(CompletableTimeout.this.timeout, CompletableTimeout.this.unit)));
                }
                else {
                    CompletableTimeout.this.other.subscribe(new DisposeObserver());
                }
            }
        }
        
        final class DisposeObserver implements CompletableObserver
        {
            @Override
            public void onSubscribe(final Disposable d) {
                DisposeTask.this.set.add(d);
            }
            
            @Override
            public void onError(final Throwable e) {
                DisposeTask.this.set.dispose();
                DisposeTask.this.downstream.onError(e);
            }
            
            @Override
            public void onComplete() {
                DisposeTask.this.set.dispose();
                DisposeTask.this.downstream.onComplete();
            }
        }
    }
}
