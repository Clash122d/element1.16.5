// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelMergeOrdered<T> extends Flux<T> implements Scannable
{
    final ParallelFlux<? extends T> source;
    final int prefetch;
    final Comparator<? super T> valueComparator;
    
    ParallelMergeOrdered(final ParallelFlux<? extends T> source, final int prefetch, final Comparator<? super T> valueComparator) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.source = ParallelFlux.from(source);
        this.prefetch = prefetch;
        this.valueComparator = valueComparator;
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.prefetch;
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
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final FluxMergeComparing.MergeOrderedMainProducer<T> main = new FluxMergeComparing.MergeOrderedMainProducer<T>(actual, this.valueComparator, this.prefetch, this.source.parallelism(), true, true);
        actual.onSubscribe(main);
        this.source.subscribe(main.subscribers);
    }
}
