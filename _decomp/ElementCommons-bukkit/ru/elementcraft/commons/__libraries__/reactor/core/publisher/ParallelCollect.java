// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelCollect<T, C> extends ParallelFlux<C> implements Scannable, Fuseable
{
    final ParallelFlux<? extends T> source;
    final Supplier<? extends C> initialCollection;
    final BiConsumer<? super C, ? super T> collector;
    
    ParallelCollect(final ParallelFlux<? extends T> source, final Supplier<? extends C> initialCollection, final BiConsumer<? super C, ? super T> collector) {
        this.source = ParallelFlux.from(source);
        this.initialCollection = initialCollection;
        this.collector = collector;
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
    public void subscribe(final CoreSubscriber<? super C>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<T>[] parents = new CoreSubscriber[n];
        for (int i = 0; i < n; ++i) {
            C initialValue;
            try {
                initialValue = Objects.requireNonNull((C)this.initialCollection.get(), "The initialSupplier returned a null value");
            }
            catch (final Throwable ex) {
                this.reportError(subscribers, Operators.onOperatorError(ex, subscribers[i].currentContext()));
                return;
            }
            parents[i] = new ParallelCollectSubscriber<T, Object>(subscribers[i], initialValue, this.collector);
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
    
    static final class ParallelCollectSubscriber<T, C> extends Operators.BaseFluxToMonoOperator<T, C>
    {
        final BiConsumer<? super C, ? super T> collector;
        C collection;
        boolean done;
        
        ParallelCollectSubscriber(final CoreSubscriber<? super C> subscriber, final C initialValue, final BiConsumer<? super C, ? super T> collector) {
            super(subscriber);
            this.collection = initialValue;
            this.collector = collector;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            try {
                synchronized (this) {
                    final C collection = this.collection;
                    if (collection != null) {
                        this.collector.accept((Object)collection, (Object)t);
                    }
                }
            }
            catch (final Throwable ex) {
                this.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final C c;
            synchronized (this) {
                c = this.collection;
                this.collection = null;
            }
            if (c == null) {
                return;
            }
            Operators.onDiscard(c, this.actual.currentContext());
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
            this.s.cancel();
            final C c;
            synchronized (this) {
                c = this.collection;
                this.collection = null;
            }
            if (c != null) {
                Operators.onDiscard(c, this.actual.currentContext());
            }
        }
        
        @Override
        C accumulatedValue() {
            final C c;
            synchronized (this) {
                c = this.collection;
                this.collection = null;
            }
            return c;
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
                return this.collection == null && !this.done;
            }
            return super.scanUnsafe(key);
        }
    }
}
