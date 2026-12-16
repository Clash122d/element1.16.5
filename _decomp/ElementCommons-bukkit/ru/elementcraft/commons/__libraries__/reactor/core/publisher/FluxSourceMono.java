// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class FluxSourceMono<I> extends FluxFromMonoOperator<I, I>
{
    FluxSourceMono(final Mono<? extends I> source) {
        super(source);
    }
    
    @Override
    public String stepName() {
        if (this.source instanceof Scannable) {
            return "FluxFromMono(" + Scannable.from(this.source).stepName() + ")";
        }
        return "FluxFromMono(" + this.source.toString() + ")";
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
