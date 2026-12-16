// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelReduceSeed<T, R> extends ParallelFlux<R> implements Scannable, Fuseable
{
    final ParallelFlux<? extends T> source;
    final Supplier<R> initialSupplier;
    final BiFunction<R, ? super T, R> reducer;
    
    ParallelReduceSeed(final ParallelFlux<? extends T> source, final Supplier<R> initialSupplier, final BiFunction<R, ? super T, R> reducer) {
        this.source = ParallelFlux.from(source);
        this.initialSupplier = initialSupplier;
        this.reducer = reducer;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super R>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<T>[] parents = new CoreSubscriber[n];
        for (int i = 0; i < n; ++i) {
            R initialValue;
            try {
                initialValue = Objects.requireNonNull(this.initialSupplier.get(), "The initialSupplier returned a null value");
            }
            catch (final Throwable ex) {
                this.reportError(subscribers, Operators.onOperatorError(ex, subscribers[i].currentContext()));
                return;
            }
            parents[i] = new ParallelReduceSeedSubscriber<T, Object>(subscribers[i], initialValue, this.reducer);
        }
        this.source.subscribe(parents);
    }
    
    void reportError(final Subscriber<?>[] subscribers, final Throwable ex) {
        for (final Subscriber<?> s : subscribers) {
            Operators.error(s, ex);
        }
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    static final class ParallelReduceSeedSubscriber<T, R> extends Operators.BaseFluxToMonoOperator<T, R>
    {
        final BiFunction<R, ? super T, R> reducer;
        R accumulator;
        boolean done;
        
        ParallelReduceSeedSubscriber(final CoreSubscriber<? super R> subscriber, final R initialValue, final BiFunction<R, ? super T, R> reducer) {
            super(subscriber);
            this.accumulator = initialValue;
            this.reducer = reducer;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                R v;
                try {
                    if (this.accumulator == null) {
                        return;
                    }
                    v = Objects.requireNonNull(this.reducer.apply(this.accumulator, t), "The reducer returned a null value");
                }
                catch (final Throwable ex) {
                    this.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
                    return;
                }
                this.accumulator = v;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final R a;
            synchronized (this) {
                a = this.accumulator;
                if (a != null) {
                    this.accumulator = null;
                }
            }
            if (a == null) {
                return;
            }
            Operators.onDiscard(a, this.currentContext());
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
            final R a;
            synchronized (this) {
                a = this.accumulator;
                if (a != null) {
                    this.accumulator = null;
                }
            }
            return a;
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final R a;
            synchronized (this) {
                a = this.accumulator;
                if (a != null) {
                    this.accumulator = null;
                }
            }
            if (a == null) {
                return;
            }
            Operators.onDiscard(a, this.currentContext());
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            if (key == Attr.CANCELLED) {
                return !this.done && this.accumulator == null;
            }
            return super.scanUnsafe(key);
        }
    }
}
