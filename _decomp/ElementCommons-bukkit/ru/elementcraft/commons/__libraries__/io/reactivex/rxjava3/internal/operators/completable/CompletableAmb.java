// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableAmb extends Completable
{
    private final CompletableSource[] sources;
    private final Iterable<? extends CompletableSource> sourcesIterable;
    
    public CompletableAmb(final CompletableSource[] sources, final Iterable<? extends CompletableSource> sourcesIterable) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        CompletableSource[] sources = this.sources;
        int count = 0;
        Label_0128: {
            if (sources == null) {
                sources = new CompletableSource[8];
                try {
                    for (final CompletableSource element : this.sourcesIterable) {
                        if (element == null) {
                            EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                            return;
                        }
                        if (count == sources.length) {
                            final CompletableSource[] b = new CompletableSource[count + (count >> 2)];
                            System.arraycopy(sources, 0, b, 0, count);
                            sources = b;
                        }
                        sources[count++] = element;
                    }
                    break Label_0128;
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    EmptyDisposable.error(e, observer);
                    return;
                }
            }
            count = sources.length;
        }
        final CompositeDisposable set = new CompositeDisposable();
        observer.onSubscribe(set);
        final AtomicBoolean once = new AtomicBoolean();
        for (final CompletableSource c : sources) {
            if (set.isDisposed()) {
                return;
            }
            if (c == null) {
                final NullPointerException npe = new NullPointerException("One of the sources is null");
                if (once.compareAndSet(false, true)) {
                    set.dispose();
                    observer.onError(npe);
                }
                else {
                    RxJavaPlugins.onError(npe);
                }
                return;
            }
            c.subscribe(new Amb(once, set, observer));
        }
        if (count == 0) {
            observer.onComplete();
        }
    }
    
    static final class Amb implements CompletableObserver
    {
        final AtomicBoolean once;
        final CompositeDisposable set;
        final CompletableObserver downstream;
        Disposable upstream;
        
        Amb(final AtomicBoolean once, final CompositeDisposable set, final CompletableObserver observer) {
            this.once = once;
            this.set = set;
            this.downstream = observer;
        }
        
        @Override
        public void onComplete() {
            if (this.once.compareAndSet(false, true)) {
                this.set.delete(this.upstream);
                this.set.dispose();
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.once.compareAndSet(false, true)) {
                this.set.delete(this.upstream);
                this.set.dispose();
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.upstream = d;
            this.set.add(d);
        }
    }
}
