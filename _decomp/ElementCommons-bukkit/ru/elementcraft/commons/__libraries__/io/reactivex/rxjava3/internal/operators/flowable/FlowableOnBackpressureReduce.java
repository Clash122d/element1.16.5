// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class FlowableOnBackpressureReduce<T> extends AbstractFlowableWithUpstream<T, T>
{
    final BiFunction<T, T, T> reducer;
    
    public FlowableOnBackpressureReduce(@NonNull final Flowable<T> source, @NonNull final BiFunction<T, T, T> reducer) {
        super(source);
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super T> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new BackpressureReduceSubscriber((Subscriber<? super Object>)s, (BiFunction<Object, Object, Object>)this.reducer));
    }
    
    static final class BackpressureReduceSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T>
    {
        private static final long serialVersionUID = 821363947659780367L;
        final BiFunction<T, T, T> reducer;
        
        BackpressureReduceSubscriber(@NonNull final Subscriber<? super T> downstream, @NonNull final BiFunction<T, T, T> reducer) {
            super(downstream);
            this.reducer = reducer;
        }
        
        @Override
        public void onNext(final T t) {
            T v = (T)this.current.get();
            if (v != null) {
                v = (T)this.current.getAndSet(null);
            }
            if (v == null) {
                this.current.lazySet((R)t);
            }
            else {
                try {
                    this.current.lazySet(Objects.requireNonNull((R)this.reducer.apply(v, t), "The reducer returned a null value"));
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.onError(ex);
                    return;
                }
            }
            this.drain();
        }
    }
}
