// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoFlattenIterable<T, R> extends FluxFromMonoOperator<T, R> implements Fuseable
{
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    final Supplier<Queue<T>> queueSupplier;
    
    MonoFlattenIterable(final Mono<? extends T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.prefetch = prefetch;
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) throws Exception {
        if (!(this.source instanceof Callable)) {
            return new FluxFlattenIterable.FlattenIterableSubscriber<Object, Object>(actual, this.mapper, this.prefetch, (Supplier<Queue<? super T>>)this.queueSupplier);
        }
        final T v = ((Callable)this.source).call();
        if (v == null) {
            Operators.complete(actual);
            return null;
        }
        final Iterable<? extends R> iter = (Iterable<? extends R>)this.mapper.apply(v);
        final Spliterator<? extends R> sp = iter.spliterator();
        final boolean itFinite = FluxIterable.checkFinite((Spliterator<?>)sp);
        FluxIterable.subscribe((CoreSubscriber<? super Object>)actual, (Spliterator<?>)sp, itFinite);
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
