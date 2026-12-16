// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

interface InnerOperator<I, O> extends InnerConsumer<I>, InnerProducer<O>
{
    default Context currentContext() {
        return this.actual().currentContext();
    }
}
