// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleAmb<T> extends Single<T>
{
    private final SingleSource<? extends T>[] sources;
    private final Iterable<? extends SingleSource<? extends T>> sourcesIterable;
    
    public SingleAmb(final SingleSource<? extends T>[] sources, final Iterable<? extends SingleSource<? extends T>> sourcesIterable) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        SingleSource<? extends T>[] sources = this.sources;
        int count = 0;
        Label_0128: {
            if (sources == null) {
                sources = new SingleSource[8];
                try {
                    for (final SingleSource<? extends T> element : this.sourcesIterable) {
                        if (element == null) {
                            EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                            return;
                        }
                        if (count == sources.length) {
                            final SingleSource<? extends T>[] b = new SingleSource[count + (count >> 2)];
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
        final AtomicBoolean winner = new AtomicBoolean();
        final CompositeDisposable set = new CompositeDisposable();
        observer.onSubscribe(set);
        for (final SingleSource<? extends T> s1 : sources) {
            if (set.isDisposed()) {
                return;
            }
            if (s1 == null) {
                set.dispose();
                final Throwable e2 = new NullPointerException("One of the sources is null");
                if (winner.compareAndSet(false, true)) {
                    observer.onError(e2);
                }
                else {
                    RxJavaPlugins.onError(e2);
                }
                return;
            }
            s1.subscribe(new AmbSingleObserver<Object>(observer, set, winner));
        }
    }
    
    static final class AmbSingleObserver<T> implements SingleObserver<T>
    {
        final CompositeDisposable set;
        final SingleObserver<? super T> downstream;
        final AtomicBoolean winner;
        Disposable upstream;
        
        AmbSingleObserver(final SingleObserver<? super T> observer, final CompositeDisposable set, final AtomicBoolean winner) {
            this.downstream = observer;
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
    }
}
