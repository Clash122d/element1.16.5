// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class MonoSourceFlux<I> extends MonoFromFluxOperator<I, I>
{
    MonoSourceFlux(final Flux<? extends I> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super I> subscribeOrReturn(final CoreSubscriber<? super I> actual) {
        return actual;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(key);
        }
        return super.scanUnsafe(key);
    }
}
