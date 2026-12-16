// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

interface CoreContext extends Context
{
    default boolean isEmpty() {
        return false;
    }
    
    default Context putAll(final ContextView other) {
        if (other.isEmpty()) {
            return this;
        }
        if (other instanceof CoreContext) {
            final CoreContext coreContext = (CoreContext)other;
            return coreContext.putAllInto(this);
        }
        final ContextN newContext = new ContextN(this.size() + other.size());
        this.unsafePutAllInto(newContext);
        other.stream().sequential().forEach(newContext);
        if (newContext.size() <= 5) {
            return Context.of((Map<?, ?>)newContext);
        }
        return newContext;
    }
    
    Context putAllInto(final Context p0);
    
    void unsafePutAllInto(final ContextN p0);
}
