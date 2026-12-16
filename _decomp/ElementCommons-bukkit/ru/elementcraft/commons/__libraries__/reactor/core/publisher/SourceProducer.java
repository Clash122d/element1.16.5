// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

interface SourceProducer<O> extends Scannable, Publisher<O>
{
    @Nullable
    default Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return null;
        }
        if (key == Attr.ACTUAL) {
            return null;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    default String stepName() {
        return "source(" + this.getClass().getSimpleName() + ")";
    }
}
