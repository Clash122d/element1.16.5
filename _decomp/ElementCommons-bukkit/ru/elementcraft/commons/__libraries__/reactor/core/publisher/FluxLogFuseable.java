// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxLogFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable
{
    final SignalPeek<T> log;
    
    FluxLogFuseable(final Flux<? extends T> source, final SignalPeek<T> log) {
        super(source);
        this.log = log;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new FluxPeekFuseable.PeekFuseableConditionalSubscriber<Object>((ConditionalSubscriber)actual, this.log);
        }
        return new FluxPeekFuseable.PeekFuseableSubscriber<Object>(actual, this.log);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
