// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class MonoExpand<T> extends FluxFromMonoOperator<T, T>
{
    final boolean breadthFirst;
    final Function<? super T, ? extends Publisher<? extends T>> expander;
    final int capacityHint;
    
    MonoExpand(final Mono<T> source, final Function<? super T, ? extends Publisher<? extends T>> expander, final boolean breadthFirst, final int capacityHint) {
        super(source);
        this.expander = expander;
        this.breadthFirst = breadthFirst;
        this.capacityHint = capacityHint;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> s) {
        if (this.breadthFirst) {
            final FluxExpand.ExpandBreathSubscriber<T> parent = new FluxExpand.ExpandBreathSubscriber<T>(s, this.expander, this.capacityHint);
            parent.queue.offer((Publisher<? extends T>)this.source);
            s.onSubscribe(parent);
            parent.drainQueue();
        }
        else {
            final FluxExpand.ExpandDepthSubscription<T> parent2 = new FluxExpand.ExpandDepthSubscription<T>(s, this.expander, this.capacityHint);
            parent2.source = (CorePublisher<? extends T>)this.source;
            s.onSubscribe(parent2);
        }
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
