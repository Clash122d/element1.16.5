// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeOperator;

public final class MaybeLift<T, R> extends AbstractMaybeWithUpstream<T, R>
{
    final MaybeOperator<? extends R, ? super T> operator;
    
    public MaybeLift(final MaybeSource<T> source, final MaybeOperator<? extends R, ? super T> operator) {
        super(source);
        this.operator = operator;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super R> observer) {
        MaybeObserver<? super T> lifted;
        try {
            lifted = Objects.requireNonNull(this.operator.apply(observer), "The operator returned a null MaybeObserver");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        this.source.subscribe(lifted);
    }
}
