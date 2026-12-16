// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class FlowableReduceWithSingle<T, R> extends Single<R>
{
    final Publisher<T> source;
    final Supplier<R> seedSupplier;
    final BiFunction<R, ? super T, R> reducer;
    
    public FlowableReduceWithSingle(final Publisher<T> source, final Supplier<R> seedSupplier, final BiFunction<R, ? super T, R> reducer) {
        this.source = source;
        this.seedSupplier = seedSupplier;
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> observer) {
        R seed;
        try {
            seed = Objects.requireNonNull(this.seedSupplier.get(), "The seedSupplier returned a null value");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        this.source.subscribe(new FlowableReduceSeedSingle.ReduceSeedObserver<Object, Object>(observer, this.reducer, seed));
    }
}
