// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;

public interface MonoSink<T>
{
    void success();
    
    void success(@Nullable final T p0);
    
    void error(final Throwable p0);
    
    @Deprecated
    Context currentContext();
    
    default ContextView contextView() {
        return this.currentContext();
    }
    
    MonoSink<T> onRequest(final LongConsumer p0);
    
    MonoSink<T> onCancel(final Disposable p0);
    
    MonoSink<T> onDispose(final Disposable p0);
}
