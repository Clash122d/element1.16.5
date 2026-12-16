// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableOperator;

public final class ObservableLift<R, T> extends AbstractObservableWithUpstream<T, R>
{
    final ObservableOperator<? extends R, ? super T> operator;
    
    public ObservableLift(final ObservableSource<T> source, final ObservableOperator<? extends R, ? super T> operator) {
        super(source);
        this.operator = operator;
    }
    
    public void subscribeActual(final Observer<? super R> observer) {
        Observer<? super T> liftedObserver;
        try {
            liftedObserver = Objects.requireNonNull(this.operator.apply(observer), "Operator " + this.operator + " returned a null Observer");
        }
        catch (final NullPointerException e) {
            throw e;
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            RxJavaPlugins.onError(e2);
            final NullPointerException npe = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            npe.initCause(e2);
            throw npe;
        }
        this.source.subscribe((Observer<? super R>)liftedObserver);
    }
}
