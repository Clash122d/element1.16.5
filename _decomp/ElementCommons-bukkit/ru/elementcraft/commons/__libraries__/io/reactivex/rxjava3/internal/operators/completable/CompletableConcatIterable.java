// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableConcatIterable extends Completable
{
    final Iterable<? extends CompletableSource> sources;
    
    public CompletableConcatIterable(final Iterable<? extends CompletableSource> sources) {
        this.sources = sources;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        Iterator<? extends CompletableSource> it;
        try {
            it = Objects.requireNonNull(this.sources.iterator(), "The iterator returned is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, observer);
            return;
        }
        final ConcatInnerObserver inner = new ConcatInnerObserver(observer, it);
        observer.onSubscribe(inner.sd);
        inner.next();
    }
    
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver
    {
        private static final long serialVersionUID = -7965400327305809232L;
        final CompletableObserver downstream;
        final Iterator<? extends CompletableSource> sources;
        final SequentialDisposable sd;
        
        ConcatInnerObserver(final CompletableObserver actual, final Iterator<? extends CompletableSource> sources) {
            this.downstream = actual;
            this.sources = sources;
            this.sd = new SequentialDisposable();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.sd.replace(d);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.next();
        }
        
        void next() {
            if (this.sd.isDisposed()) {
                return;
            }
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Iterator<? extends CompletableSource> a = this.sources;
            while (!this.sd.isDisposed()) {
                boolean b;
                try {
                    b = a.hasNext();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.downstream.onError(ex);
                    return;
                }
                if (!b) {
                    this.downstream.onComplete();
                    return;
                }
                CompletableSource c;
                try {
                    c = Objects.requireNonNull((CompletableSource)a.next(), "The CompletableSource returned is null");
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    this.downstream.onError(ex2);
                    return;
                }
                c.subscribe(this);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }
}
