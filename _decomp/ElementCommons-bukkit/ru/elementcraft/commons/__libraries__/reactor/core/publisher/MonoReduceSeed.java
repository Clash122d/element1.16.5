// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoReduceSeed<T, R> extends MonoFromFluxOperator<T, R> implements Fuseable
{
    final Supplier<R> initialSupplier;
    final BiFunction<R, ? super T, R> accumulator;
    
    MonoReduceSeed(final Flux<? extends T> source, final Supplier<R> initialSupplier, final BiFunction<R, ? super T, R> accumulator) {
        super(source);
        this.initialSupplier = Objects.requireNonNull(initialSupplier, "initialSupplier");
        this.accumulator = Objects.requireNonNull(accumulator, "accumulator");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final R initialValue = Objects.requireNonNull(this.initialSupplier.get(), "The initial value supplied is null");
        return new ReduceSeedSubscriber<Object, Object>(actual, this.accumulator, initialValue);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ReduceSeedSubscriber<T, R> extends Operators.BaseFluxToMonoOperator<T, R>
    {
        final BiFunction<R, ? super T, R> accumulator;
        R seed;
        boolean done;
        
        ReduceSeedSubscriber(final CoreSubscriber<? super R> actual, final BiFunction<R, ? super T, R> accumulator, final R seed) {
            super(actual);
            this.accumulator = accumulator;
            this.seed = seed;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return !this.done && this.seed == null;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final R seed;
            synchronized (this) {
                seed = this.seed;
                this.seed = null;
            }
            if (seed == null) {
                return;
            }
            Operators.onDiscard(seed, this.actual.currentContext());
        }
        
        @Override
        public void onNext(final T t) {
            try {
                synchronized (this) {
                    final R v = this.seed;
                    if (v != null) {
                        final R accumulated = Objects.requireNonNull(this.accumulator.apply(v, t), "The accumulator returned a null value");
                        this.seed = accumulated;
                        return;
                    }
                }
                Operators.onDiscard(t, this.actual.currentContext());
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final R seed;
            synchronized (this) {
                seed = this.seed;
                this.seed = null;
            }
            if (seed == null) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            Operators.onDiscard(seed, this.actual.currentContext());
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.completePossiblyEmpty();
        }
        
        @Override
        R accumulatedValue() {
            final R seed;
            synchronized (this) {
                seed = this.seed;
                this.seed = null;
            }
            return seed;
        }
    }
}
