// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.function.Function;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoStreamCollector<T, A, R> extends MonoFromFluxOperator<T, R> implements Fuseable
{
    final Collector<? super T, A, ? extends R> collector;
    
    MonoStreamCollector(final Flux<? extends T> source, final Collector<? super T, A, ? extends R> collector) {
        super(source);
        this.collector = Objects.requireNonNull(collector, "collector");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final A container = this.collector.supplier().get();
        final BiConsumer<? super A, ? super T> accumulator = this.collector.accumulator();
        final Function<? super A, ? extends R> finisher = this.collector.finisher();
        return (CoreSubscriber<? super T>)new StreamCollectorSubscriber((CoreSubscriber<? super Object>)actual, container, (BiConsumer<? super Object, ? super Object>)accumulator, (Function<? super Object, ?>)finisher);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class StreamCollectorSubscriber<T, A, R> extends Operators.BaseFluxToMonoOperator<T, R>
    {
        final BiConsumer<? super A, ? super T> accumulator;
        final Function<? super A, ? extends R> finisher;
        A container;
        boolean done;
        
        StreamCollectorSubscriber(final CoreSubscriber<? super R> actual, final A container, final BiConsumer<? super A, ? super T> accumulator, final Function<? super A, ? extends R> finisher) {
            super(actual);
            this.container = container;
            this.accumulator = accumulator;
            this.finisher = finisher;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            return super.scanUnsafe(key);
        }
        
        void discardIntermediateContainer(final A a) {
            final Context ctx = this.actual.currentContext();
            if (a instanceof Collection) {
                Operators.onDiscardMultiple((Collection<?>)a, ctx);
            }
            else {
                Operators.onDiscard(a, ctx);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            try {
                synchronized (this) {
                    final A container = this.container;
                    if (container != null) {
                        this.accumulator.accept((Object)container, (Object)t);
                        return;
                    }
                }
                Operators.onDiscard(t, this.actual.currentContext());
            }
            catch (final Throwable ex) {
                final Context ctx = this.actual.currentContext();
                Operators.onDiscard(t, ctx);
                this.onError(Operators.onOperatorError(this.s, ex, t, ctx));
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final A c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            if (c == null) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.discardIntermediateContainer(c);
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
        public void cancel() {
            super.cancel();
            final A c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            if (c != null) {
                this.discardIntermediateContainer(c);
            }
        }
        
        @Override
        R accumulatedValue() {
            final A c;
            synchronized (this) {
                c = this.container;
                this.container = null;
            }
            if (c == null) {
                return null;
            }
            R r;
            try {
                r = (R)this.finisher.apply(c);
            }
            catch (final Throwable ex) {
                this.discardIntermediateContainer(c);
                this.actual.onError(Operators.onOperatorError(ex, this.actual.currentContext()));
                return null;
            }
            if (r == null) {
                this.actual.onError(Operators.onOperatorError(new NullPointerException("Collector returned null"), this.actual.currentContext()));
            }
            return r;
        }
    }
}
