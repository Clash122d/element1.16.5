// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

public abstract class MonoOperator<I, O> extends Mono<O> implements Scannable
{
    protected final Mono<? extends I> source;
    
    protected MonoOperator(final Mono<? extends I> source) {
        this.source = Objects.requireNonNull(source);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PREFETCH) {
            return Integer.MAX_VALUE;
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
