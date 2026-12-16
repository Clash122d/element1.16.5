// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import java.util.Objects;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeZipIterable<T, R> extends Maybe<R>
{
    final Iterable<? extends MaybeSource<? extends T>> sources;
    final Function<? super Object[], ? extends R> zipper;
    
    public MaybeZipIterable(final Iterable<? extends MaybeSource<? extends T>> sources, final Function<? super Object[], ? extends R> zipper) {
        this.sources = sources;
        this.zipper = zipper;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        MaybeSource<? extends T>[] a = new MaybeSource[8];
        int n = 0;
        try {
            for (final MaybeSource<? extends T> source : this.sources) {
                if (source == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), observer);
                    return;
                }
                if (n == a.length) {
                    a = Arrays.copyOf(a, n + (n >> 2));
                }
                a[n++] = source;
            }
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        if (n == 0) {
            EmptyDisposable.complete(observer);
            return;
        }
        if (n == 1) {
            a[0].subscribe(new MaybeMap.MapMaybeObserver<Object, Object>(observer, new SingletonArrayFunc()));
            return;
        }
        final MaybeZipArray.ZipCoordinator<T, R> parent = new MaybeZipArray.ZipCoordinator<T, R>(observer, n, this.zipper);
        observer.onSubscribe(parent);
        for (int i = 0; i < n; ++i) {
            if (parent.isDisposed()) {
                return;
            }
            a[i].subscribe(parent.observers[i]);
        }
    }
    
    final class SingletonArrayFunc implements Function<T, R>
    {
        @Override
        public R apply(final T t) throws Throwable {
            return Objects.requireNonNull((R)MaybeZipIterable.this.zipper.apply(new Object[] { t }), "The zipper returned a null value");
        }
    }
}
