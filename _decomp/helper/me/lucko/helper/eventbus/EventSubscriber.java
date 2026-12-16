// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.eventbus;

import java.lang.reflect.Type;

@FunctionalInterface
public interface EventSubscriber<E>
{
    void invoke(final E event) throws Throwable;
    
    default int postOrder() {
        return 0;
    }
    
    default boolean consumeCancelledEvents() {
        return true;
    }
    
    default Type genericType() {
        return null;
    }
}
