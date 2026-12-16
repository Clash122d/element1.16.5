// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class ParallelArraySource<T> extends ParallelFlux<T> implements SourceProducer<T>
{
    final Publisher<T>[] sources;
    
    ParallelArraySource(final Publisher<T>[] sources) {
        if (sources == null || sources.length == 0) {
            throw new IllegalArgumentException("Zero publishers not supported");
        }
        this.sources = sources;
    }
    
    @Override
    public int parallelism() {
        return this.sources.length;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        for (int n = subscribers.length, i = 0; i < n; ++i) {
            Flux.from((Publisher<?>)this.sources[i]).subscribe((CoreSubscriber<? super Object>)subscribers[i]);
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
