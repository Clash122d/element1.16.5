// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

public interface FluxSink<T>
{
    FluxSink<T> next(final T p0);
    
    void complete();
    
    void error(final Throwable p0);
    
    @Deprecated
    Context currentContext();
    
    default ContextView contextView() {
        return this.currentContext();
    }
    
    long requestedFromDownstream();
    
    boolean isCancelled();
    
    FluxSink<T> onRequest(final LongConsumer p0);
    
    FluxSink<T> onCancel(final Disposable p0);
    
    FluxSink<T> onDispose(final Disposable p0);
    
    public enum OverflowStrategy
    {
        IGNORE, 
        ERROR, 
        DROP, 
        LATEST, 
        BUFFER;
    }
}
