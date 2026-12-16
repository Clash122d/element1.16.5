// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoReduce<T> extends MonoFromFluxOperator<T, T> implements Fuseable
{
    final BiFunction<T, T, T> aggregator;
    
    MonoReduce(final Flux<? extends T> source, final BiFunction<T, T, T> aggregator) {
        super(source);
        this.aggregator = Objects.requireNonNull(aggregator, "aggregator");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new ReduceSubscriber<Object>(actual, this.aggregator);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ReduceSubscriber<T> implements InnerOperator<T, T>, Fuseable, QueueSubscription<T>
    {
        static final Object CANCELLED;
        final BiFunction<T, T, T> aggregator;
        final CoreSubscriber<? super T> actual;
        T aggregate;
        Subscription s;
        boolean done;
        
        ReduceSubscriber(final CoreSubscriber<? super T> actual, final BiFunction<T, T, T> aggregator) {
            this.actual = actual;
            this.aggregator = aggregator;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return !this.done && this.aggregate == ReduceSubscriber.CANCELLED;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 0;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final T r = this.aggregate;
            if (r == ReduceSubscriber.CANCELLED) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (r == null) {
                synchronized (this) {
                    if (this.aggregate == null) {
                        this.aggregate = t;
                        return;
                    }
                }
                Operators.onDiscard(t, this.actual.currentContext());
            }
            else {
                try {
                    synchronized (this) {
                        if (this.aggregate != ReduceSubscriber.CANCELLED) {
                            this.aggregate = Objects.requireNonNull(this.aggregator.apply(r, t), "The aggregator returned a null value");
                            return;
                        }
                    }
                    Operators.onDiscard(t, this.actual.currentContext());
                }
                catch (final Throwable ex) {
                    this.done = true;
                    final Context ctx = this.actual.currentContext();
                    synchronized (this) {
                        this.aggregate = null;
                    }
                    Operators.onDiscard(t, ctx);
                    Operators.onDiscard(r, ctx);
                    this.actual.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final T r;
            synchronized (this) {
                r = this.aggregate;
                this.aggregate = null;
            }
            if (r == ReduceSubscriber.CANCELLED) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            if (r != null) {
                Operators.onDiscard(r, this.actual.currentContext());
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final T r;
            synchronized (this) {
                r = this.aggregate;
                this.aggregate = null;
            }
            if (r == ReduceSubscriber.CANCELLED) {
                return;
            }
            if (r == null) {
                this.actual.onComplete();
            }
            else {
                this.actual.onNext(r);
                this.actual.onComplete();
            }
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final T r;
            synchronized (this) {
                r = this.aggregate;
                this.aggregate = (T)ReduceSubscriber.CANCELLED;
            }
            if (r == null || r == ReduceSubscriber.CANCELLED) {
                return;
            }
            Operators.onDiscard(r, this.actual.currentContext());
        }
        
        @Override
        public void request(final long n) {
            this.s.request(Long.MAX_VALUE);
        }
        
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        static {
            CANCELLED = new Object();
        }
    }
}
