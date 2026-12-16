// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

final class ScalarXMapZHelper
{
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }
    
    static <T> boolean tryAsCompletable(final Object source, final Function<? super T, ? extends CompletableSource> mapper, final CompletableObserver observer) {
        if (source instanceof Supplier) {
            final Supplier<T> supplier = (Supplier<T>)source;
            CompletableSource cs = null;
            try {
                final T item = supplier.get();
                if (item != null) {
                    cs = Objects.requireNonNull((CompletableSource)mapper.apply(item), "The mapper returned a null CompletableSource");
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptyDisposable.error(ex, observer);
                return true;
            }
            if (cs == null) {
                EmptyDisposable.complete(observer);
            }
            else {
                cs.subscribe(observer);
            }
            return true;
        }
        return false;
    }
    
    static <T, R> boolean tryAsMaybe(final Object source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final Observer<? super R> observer) {
        if (source instanceof Supplier) {
            final Supplier<T> supplier = (Supplier<T>)source;
            MaybeSource<? extends R> cs = null;
            try {
                final T item = supplier.get();
                if (item != null) {
                    cs = Objects.requireNonNull((MaybeSource<? extends R>)mapper.apply(item), "The mapper returned a null MaybeSource");
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptyDisposable.error(ex, observer);
                return true;
            }
            if (cs == null) {
                EmptyDisposable.complete(observer);
            }
            else {
                cs.subscribe(MaybeToObservable.create(observer));
            }
            return true;
        }
        return false;
    }
    
    static <T, R> boolean tryAsSingle(final Object source, final Function<? super T, ? extends SingleSource<? extends R>> mapper, final Observer<? super R> observer) {
        if (source instanceof Supplier) {
            final Supplier<T> supplier = (Supplier<T>)source;
            SingleSource<? extends R> cs = null;
            try {
                final T item = supplier.get();
                if (item != null) {
                    cs = Objects.requireNonNull((SingleSource<? extends R>)mapper.apply(item), "The mapper returned a null SingleSource");
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptyDisposable.error(ex, observer);
                return true;
            }
            if (cs == null) {
                EmptyDisposable.complete(observer);
            }
            else {
                cs.subscribe(SingleToObservable.create(observer));
            }
            return true;
        }
        return false;
    }
}
