// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxDoFirstFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable
{
    final Runnable onFirst;
    
    FluxDoFirstFuseable(final Flux<? extends T> fuseableSource, final Runnable onFirst) {
        super(fuseableSource);
        this.onFirst = onFirst;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        this.onFirst.run();
        return actual;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
