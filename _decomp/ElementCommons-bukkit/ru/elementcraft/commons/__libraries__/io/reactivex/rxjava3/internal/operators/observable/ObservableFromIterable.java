// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicQueueDisposable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromIterable<T> extends Observable<T>
{
    final Iterable<? extends T> source;
    
    public ObservableFromIterable(final Iterable<? extends T> source) {
        this.source = source;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        Iterator<? extends T> it;
        try {
            it = this.source.iterator();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, observer);
            return;
        }
        boolean hasNext;
        try {
            hasNext = it.hasNext();
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            EmptyDisposable.error(e2, observer);
            return;
        }
        if (!hasNext) {
            EmptyDisposable.complete(observer);
            return;
        }
        final FromIterableDisposable<T> d = new FromIterableDisposable<T>(observer, it);
        observer.onSubscribe(d);
        if (!d.fusionMode) {
            d.run();
        }
    }
    
    static final class FromIterableDisposable<T> extends BasicQueueDisposable<T>
    {
        final Observer<? super T> downstream;
        final Iterator<? extends T> it;
        volatile boolean disposed;
        boolean fusionMode;
        boolean done;
        boolean checkNext;
        
        FromIterableDisposable(final Observer<? super T> actual, final Iterator<? extends T> it) {
            this.downstream = actual;
            this.it = it;
        }
        
        void run() {
            while (!this.isDisposed()) {
                T v;
                try {
                    v = Objects.requireNonNull((T)this.it.next(), "The iterator returned a null value");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.downstream.onError(e);
                    return;
                }
                this.downstream.onNext(v);
                if (this.isDisposed()) {
                    return;
                }
                boolean hasNext;
                try {
                    hasNext = this.it.hasNext();
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.downstream.onError(e);
                    return;
                }
                if (!hasNext) {
                    if (!this.isDisposed()) {
                        this.downstream.onComplete();
                    }
                }
            }
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.fusionMode = true;
                return 1;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.done) {
                return null;
            }
            if (this.checkNext) {
                if (!this.it.hasNext()) {
                    this.done = true;
                    return null;
                }
            }
            else {
                this.checkNext = true;
            }
            return Objects.requireNonNull((T)this.it.next(), "The iterator returned a null value");
        }
        
        @Override
        public boolean isEmpty() {
            return this.done;
        }
        
        @Override
        public void clear() {
            this.done = true;
        }
        
        @Override
        public void dispose() {
            this.disposed = true;
        }
        
        @Override
        public boolean isDisposed() {
            return this.disposed;
        }
    }
}
