// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableMergeIterable extends Completable
{
    final Iterable<? extends CompletableSource> sources;
    
    public CompletableMergeIterable(final Iterable<? extends CompletableSource> sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        final CompositeDisposable set = new CompositeDisposable();
        final AtomicInteger wip = new AtomicInteger(1);
        final MergeCompletableObserver shared = new MergeCompletableObserver(observer, set, wip);
        observer.onSubscribe(shared);
        Iterator<? extends CompletableSource> iterator;
        try {
            iterator = Objects.requireNonNull(this.sources.iterator(), "The source iterator returned is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            observer.onError(e);
            return;
        }
        while (!set.isDisposed()) {
            boolean b;
            try {
                b = iterator.hasNext();
            }
            catch (final Throwable e2) {
                Exceptions.throwIfFatal(e2);
                set.dispose();
                shared.onError(e2);
                return;
            }
            if (!b) {
                shared.onComplete();
                return;
            }
            if (set.isDisposed()) {
                return;
            }
            CompletableSource c;
            try {
                c = Objects.requireNonNull((CompletableSource)iterator.next(), "The iterator returned a null CompletableSource");
            }
            catch (final Throwable e3) {
                Exceptions.throwIfFatal(e3);
                set.dispose();
                shared.onError(e3);
                return;
            }
            if (set.isDisposed()) {
                return;
            }
            wip.getAndIncrement();
            c.subscribe(shared);
        }
    }
    
    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver, Disposable
    {
        private static final long serialVersionUID = -7730517613164279224L;
        final CompositeDisposable set;
        final CompletableObserver downstream;
        final AtomicInteger wip;
        
        MergeCompletableObserver(final CompletableObserver actual, final CompositeDisposable set, final AtomicInteger wip) {
            this.downstream = actual;
            this.set = set;
            this.wip = wip;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.set.dispose();
            if (this.compareAndSet(false, true)) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void dispose() {
            this.set.dispose();
            this.set(true);
        }
        
        @Override
        public boolean isDisposed() {
            return this.set.isDisposed();
        }
    }
}
