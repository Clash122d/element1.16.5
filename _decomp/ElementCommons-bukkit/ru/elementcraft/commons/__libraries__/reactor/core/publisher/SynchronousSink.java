// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

public interface SynchronousSink<T>
{
    void complete();
    
    @Deprecated
    Context currentContext();
    
    default ContextView contextView() {
        return this.currentContext();
    }
    
    void error(final Throwable p0);
    
    void next(final T p0);
}
