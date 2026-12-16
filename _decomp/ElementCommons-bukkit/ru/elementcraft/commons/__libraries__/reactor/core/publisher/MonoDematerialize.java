// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class MonoDematerialize<T> extends InternalMonoOperator<Signal<T>, T>
{
    MonoDematerialize(final Mono<Signal<T>> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super Signal<T>> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super Signal<T>>)new FluxDematerialize.DematerializeSubscriber((CoreSubscriber<? super Object>)actual, true);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
