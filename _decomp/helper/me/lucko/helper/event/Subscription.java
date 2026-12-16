// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event;

import java.util.Collection;
import me.lucko.helper.terminable.Terminable;

public interface Subscription extends Terminable
{
    boolean isActive();
    
    long getCallCounter();
    
    boolean unregister();
    
    default void close() {
        this.unregister();
    }
    
    @Deprecated
    Collection<Object> getFunctions();
}
