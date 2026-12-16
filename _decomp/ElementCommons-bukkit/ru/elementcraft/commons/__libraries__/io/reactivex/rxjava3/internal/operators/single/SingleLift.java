// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleOperator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleLift<T, R> extends Single<R>
{
    final SingleSource<T> source;
    final SingleOperator<? extends R, ? super T> onLift;
    
    public SingleLift(final SingleSource<T> source, final SingleOperator<? extends R, ? super T> onLift) {
        this.source = source;
        this.onLift = onLift;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> observer) {
        SingleObserver<? super T> sr;
        try {
            sr = Objects.requireNonNull(this.onLift.apply(observer), "The onLift returned a null SingleObserver");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        this.source.subscribe(sr);
    }
}
