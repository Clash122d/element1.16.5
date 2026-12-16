// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableOperator;

public final class FlowableLift<R, T> extends AbstractFlowableWithUpstream<T, R>
{
    final FlowableOperator<? extends R, ? super T> operator;
    
    public FlowableLift(final Flowable<T> source, final FlowableOperator<? extends R, ? super T> operator) {
        super(source);
        this.operator = operator;
    }
    
    public void subscribeActual(final Subscriber<? super R> s) {
        try {
            final Subscriber<? super T> st = this.operator.apply(s);
            if (st == null) {
                throw new NullPointerException("Operator " + this.operator + " returned a null Subscriber");
            }
            this.source.subscribe((Subscriber<? super R>)st);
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
    }
}
