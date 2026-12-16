// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableOnErrorReturn<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends T> valueSupplier;
    
    public FlowableOnErrorReturn(final Flowable<T> source, final Function<? super Throwable, ? extends T> valueSupplier) {
        super(source);
        this.valueSupplier = valueSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new OnErrorReturnSubscriber((Subscriber<? super Object>)s, this.valueSupplier));
    }
    
    static final class OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T>
    {
        private static final long serialVersionUID = -3740826063558713822L;
        final Function<? super Throwable, ? extends T> valueSupplier;
        
        OnErrorReturnSubscriber(final Subscriber<? super T> actual, final Function<? super Throwable, ? extends T> valueSupplier) {
            super(actual);
            this.valueSupplier = valueSupplier;
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext((Object)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            T v;
            try {
                v = Objects.requireNonNull((T)this.valueSupplier.apply(t), "The valueSupplier returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.downstream.onError(new CompositeException(new Throwable[] { t, ex }));
                return;
            }
            this.complete(v);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
