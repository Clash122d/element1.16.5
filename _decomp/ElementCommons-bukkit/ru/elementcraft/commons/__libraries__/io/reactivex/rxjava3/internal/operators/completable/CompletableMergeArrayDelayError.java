// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableMergeArrayDelayError extends Completable
{
    final CompletableSource[] sources;
    
    public CompletableMergeArrayDelayError(final CompletableSource[] sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final CompositeDisposable set = new CompositeDisposable();
        final AtomicInteger wip = new AtomicInteger(this.sources.length + 1);
        final AtomicThrowable errors = new AtomicThrowable();
        set.add(new TryTerminateAndReportDisposable(errors));
        observer.onSubscribe(set);
        for (final CompletableSource c : this.sources) {
            if (set.isDisposed()) {
                return;
            }
            if (c == null) {
                final Throwable ex = new NullPointerException("A completable source is null");
                errors.tryAddThrowableOrReport(ex);
                wip.decrementAndGet();
            }
            else {
                c.subscribe(new MergeInnerCompletableObserver(observer, set, errors, wip));
            }
        }
        if (wip.decrementAndGet() == 0) {
            errors.tryTerminateConsumer(observer);
        }
    }
    
    static final class TryTerminateAndReportDisposable implements Disposable
    {
        final AtomicThrowable errors;
        
        TryTerminateAndReportDisposable(final AtomicThrowable errors) {
            this.errors = errors;
        }
        
        @Override
        public void dispose() {
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public boolean isDisposed() {
            return this.errors.isTerminated();
        }
    }
    
    static final class MergeInnerCompletableObserver implements CompletableObserver
    {
        final CompletableObserver downstream;
        final CompositeDisposable set;
        final AtomicThrowable errors;
        final AtomicInteger wip;
        
        MergeInnerCompletableObserver(final CompletableObserver observer, final CompositeDisposable set, final AtomicThrowable error, final AtomicInteger wip) {
            this.downstream = observer;
            this.set = set;
            this.errors = error;
            this.wip = wip;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.tryTerminate();
            }
        }
        
        @Override
        public void onComplete() {
            this.tryTerminate();
        }
        
        void tryTerminate() {
            if (this.wip.decrementAndGet() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        }
    }
}
