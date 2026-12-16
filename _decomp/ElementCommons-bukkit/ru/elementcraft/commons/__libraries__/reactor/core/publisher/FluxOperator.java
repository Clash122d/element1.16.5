// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

public abstract class FluxOperator<I, O> extends Flux<O> implements Scannable
{
    protected final Flux<? extends I> source;
    
    protected FluxOperator(final Flux<? extends I> source) {
        this.source = Objects.requireNonNull(source);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return false;
        }
        return null;
    }
}
