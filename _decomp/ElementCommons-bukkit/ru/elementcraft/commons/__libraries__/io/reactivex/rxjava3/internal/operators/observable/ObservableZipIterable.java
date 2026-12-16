// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableZipIterable<T, U, V> extends Observable<V>
{
    final Observable<? extends T> source;
    final Iterable<U> other;
    final BiFunction<? super T, ? super U, ? extends V> zipper;
    
    public ObservableZipIterable(final Observable<? extends T> source, final Iterable<U> other, final BiFunction<? super T, ? super U, ? extends V> zipper) {
        this.source = source;
        this.other = other;
        this.zipper = zipper;
    }
    
    public void subscribeActual(final Observer<? super V> t) {
        Iterator<U> it;
        try {
            it = Objects.requireNonNull(this.other.iterator(), "The iterator returned by other is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, t);
            return;
        }
        boolean b;
        try {
            b = it.hasNext();
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            EmptyDisposable.error(e2, t);
            return;
        }
        if (!b) {
            EmptyDisposable.complete(t);
            return;
        }
        this.source.subscribe(new ZipIterableObserver<Object, Object, Object>(t, it, this.zipper));
    }
    
    static final class ZipIterableObserver<T, U, V> implements Observer<T>, Disposable
    {
        final Observer<? super V> downstream;
        final Iterator<U> iterator;
        final BiFunction<? super T, ? super U, ? extends V> zipper;
        Disposable upstream;
        boolean done;
        
        ZipIterableObserver(final Observer<? super V> actual, final Iterator<U> iterator, final BiFunction<? super T, ? super U, ? extends V> zipper) {
            this.downstream = actual;
            this.iterator = iterator;
            this.zipper = zipper;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            U u;
            try {
                u = Objects.requireNonNull(this.iterator.next(), "The iterator returned a null value");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.fail(e);
                return;
            }
            V v;
            try {
                v = Objects.requireNonNull((V)this.zipper.apply((Object)t, (Object)u), "The zipper function returned a null value");
            }
            catch (final Throwable e2) {
                Exceptions.throwIfFatal(e2);
                this.fail(e2);
                return;
            }
            this.downstream.onNext(v);
            boolean b;
            try {
                b = this.iterator.hasNext();
            }
            catch (final Throwable e3) {
                Exceptions.throwIfFatal(e3);
                this.fail(e3);
                return;
            }
            if (!b) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onComplete();
            }
        }
        
        void fail(final Throwable e) {
            this.done = true;
            this.upstream.dispose();
            this.downstream.onError(e);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }
    }
}
