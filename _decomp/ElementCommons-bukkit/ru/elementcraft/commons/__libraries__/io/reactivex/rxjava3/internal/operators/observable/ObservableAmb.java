// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableAmb<T> extends Observable<T>
{
    final ObservableSource<? extends T>[] sources;
    final Iterable<? extends ObservableSource<? extends T>> sourcesIterable;
    
    public ObservableAmb(final ObservableSource<? extends T>[] sources, final Iterable<? extends ObservableSource<? extends T>> sourcesIterable) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        ObservableSource<? extends T>[] sources = this.sources;
        int count = 0;
        Label_0128: {
            if (sources == null) {
                sources = new ObservableSource[8];
                try {
                    for (final ObservableSource<? extends T> p : this.sourcesIterable) {
                        if (p == null) {
                            EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                            return;
                        }
                        if (count == sources.length) {
                            final ObservableSource<? extends T>[] b = new ObservableSource[count + (count >> 2)];
                            System.arraycopy(sources, 0, b, 0, count);
                            sources = b;
                        }
                        sources[count++] = p;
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
        if (count == 0) {
            EmptyDisposable.complete(observer);
            return;
        }
        if (count == 1) {
            sources[0].subscribe(observer);
            return;
        }
        final AmbCoordinator<T> ac = new AmbCoordinator<T>(observer, count);
        ac.subscribe(sources);
    }
    
    static final class AmbCoordinator<T> implements Disposable
    {
        final Observer<? super T> downstream;
        final AmbInnerObserver<T>[] observers;
        final AtomicInteger winner;
        
        AmbCoordinator(final Observer<? super T> actual, final int count) {
            this.winner = new AtomicInteger();
            this.downstream = actual;
            this.observers = new AmbInnerObserver[count];
        }
        
        public void subscribe(final ObservableSource<? extends T>[] sources) {
            final AmbInnerObserver<T>[] as = this.observers;
            final int len = as.length;
            for (int i = 0; i < len; ++i) {
                as[i] = new AmbInnerObserver<T>(this, i + 1, this.downstream);
            }
            this.winner.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i = 0; i < len; ++i) {
                if (this.winner.get() != 0) {
                    return;
                }
                sources[i].subscribe(as[i]);
            }
        }
        
        public boolean win(final int index) {
            final int w = this.winner.get();
            if (w == 0 && this.winner.compareAndSet(0, index)) {
                final AmbInnerObserver<T>[] a = this.observers;
                for (int n = a.length, i = 0; i < n; ++i) {
                    if (i + 1 != index) {
                        a[i].dispose();
                    }
                }
                return true;
            }
            return false;
        }
        
        @Override
        public void dispose() {
            if (this.winner.get() != -1) {
                this.winner.lazySet(-1);
                for (final AmbInnerObserver<T> a : this.observers) {
                    a.dispose();
                }
            }
        }
        
        @Override
        public boolean isDisposed() {
            return this.winner.get() == -1;
        }
    }
    
    static final class AmbInnerObserver<T> extends AtomicReference<Disposable> implements Observer<T>
    {
        private static final long serialVersionUID = -1185974347409665484L;
        final AmbCoordinator<T> parent;
        final int index;
        final Observer<? super T> downstream;
        boolean won;
        
        AmbInnerObserver(final AmbCoordinator<T> parent, final int index, final Observer<? super T> downstream) {
            this.parent = parent;
            this.index = index;
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.won) {
                this.downstream.onNext(t);
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onNext(t);
            }
            else {
                this.get().dispose();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.won) {
                this.downstream.onError(t);
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            }
            else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onComplete();
            }
        }
        
        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }
}
