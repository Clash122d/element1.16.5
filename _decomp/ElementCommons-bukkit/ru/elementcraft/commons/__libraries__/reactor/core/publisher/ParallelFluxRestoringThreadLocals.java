// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

class ParallelFluxRestoringThreadLocals<T> extends ParallelFlux<T> implements Scannable
{
    private final ParallelFlux<? extends T> source;
    
    ParallelFluxRestoringThreadLocals(final ParallelFlux<? extends T> source) {
        this.source = source;
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        final CoreSubscriber<? super T>[] actualSubscribers = Operators.restoreContextOnSubscribers(this.source, (CoreSubscriber<? super Object>[])subscribers);
        this.source.subscribe(actualSubscribers);
    }
    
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
}
