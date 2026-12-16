// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

public interface Cancellable extends Event
{
    default boolean isCancelled() {
        return false;
    }
    
    void setCancelled(final boolean p0);
}
