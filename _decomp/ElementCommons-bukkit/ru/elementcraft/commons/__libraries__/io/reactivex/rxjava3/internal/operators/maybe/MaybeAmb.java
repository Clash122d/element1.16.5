// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeAmb<T> extends Maybe<T>
{
    private final MaybeSource<? extends T>[] sources;
    private final Iterable<? extends MaybeSource<? extends T>> sourcesIterable;
    
    public MaybeAmb(final MaybeSource<? extends T>[] sources, final Iterable<? extends MaybeSource<? extends T>> sourcesIterable) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        MaybeSource<? extends T>[] sources = this.sources;
        int count = 0;
        Label_0128: {
            if (sources == null) {
                sources = new MaybeSource[8];
                try {
                    for (final MaybeSource<? extends T> element : this.sourcesIterable) {
                        if (element == null) {
                            EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                            return;
                        }
                        if (count == sources.length) {
                            final MaybeSource<? extends T>[] b = new MaybeSource[count + (count >> 2)];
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
        final AtomicBoolean winner = new AtomicBoolean();
        for (final MaybeSource<? extends T> s : sources) {
            if (set.isDisposed()) {
                return;
            }
            if (s == null) {
                set.dispose();
                final NullPointerException ex = new NullPointerException("One of the MaybeSources is null");
                if (winner.compareAndSet(false, true)) {
                    observer.onError(ex);
                }
                else {
                    RxJavaPlugins.onError(ex);
                }
                return;
            }
            s.subscribe(new AmbMaybeObserver<Object>(observer, set, winner));
        }
        if (count == 0) {
            observer.onComplete();
        }
    }
    
    static final class AmbMaybeObserver<T> implements MaybeObserver<T>
    {
        final MaybeObserver<? super T> downstream;
        final AtomicBoolean winner;
        final CompositeDisposable set;
        Disposable upstream;
        
        AmbMaybeObserver(final MaybeObserver<? super T> downstream, final CompositeDisposable set, final AtomicBoolean winner) {
            this.downstream = downstream;
            this.set = set;
            this.winner = winner;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.upstream = d;
            this.set.add(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            if (this.winner.compareAndSet(false, true)) {
                this.set.delete(this.upstream);
                this.set.dispose();
                this.downstream.onSuccess(value);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.winner.compareAndSet(false, true)) {
                this.set.delete(this.upstream);
                this.set.dispose();
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.winner.compareAndSet(false, true)) {
                this.set.delete(this.upstream);
                this.set.dispose();
                this.downstream.onComplete();
            }
        }
    }
}
