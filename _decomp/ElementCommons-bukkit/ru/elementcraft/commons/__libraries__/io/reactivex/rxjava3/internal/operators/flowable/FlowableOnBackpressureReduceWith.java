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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class FlowableOnBackpressureReduceWith<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final BiFunction<R, ? super T, R> reducer;
    final Supplier<R> supplier;
    
    public FlowableOnBackpressureReduceWith(@NonNull final Flowable<T> source, @NonNull final Supplier<R> supplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
        super(source);
        this.reducer = reducer;
        this.supplier = supplier;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Subscriber<? super R> s) {
        this.source.subscribe(new BackpressureReduceWithSubscriber<Object, Object>(s, this.supplier, this.reducer));
    }
    
    static final class BackpressureReduceWithSubscriber<T, R> extends AbstractBackpressureThrottlingSubscriber<T, R>
    {
        private static final long serialVersionUID = 8255923705960622424L;
        final BiFunction<R, ? super T, R> reducer;
        final Supplier<R> supplier;
        
        BackpressureReduceWithSubscriber(@NonNull final Subscriber<? super R> downstream, @NonNull final Supplier<R> supplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
            super(downstream);
            this.reducer = reducer;
            this.supplier = supplier;
        }
        
        @Override
        public void onNext(final T t) {
            R v = this.current.get();
            if (v != null) {
                v = this.current.getAndSet(null);
            }
            try {
                if (v == null) {
                    this.current.lazySet(Objects.requireNonNull(this.reducer.apply(Objects.requireNonNull(this.supplier.get(), "The supplier returned a null value"), t), "The reducer returned a null value"));
                }
                else {
                    this.current.lazySet(Objects.requireNonNull(this.reducer.apply(v, t), "The reducer returned a null value"));
                }
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            this.drain();
        }
    }
}
