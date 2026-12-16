// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.type;

import net.luckperms.api.event.util.Param;
import java.util.concurrent.atomic.AtomicBoolean;

public interface Cancellable
{
    @Param(-1)
    AtomicBoolean cancellationState();
    
    default boolean isCancelled() {
        return this.cancellationState().get();
    }
    
    default boolean isNotCancelled() {
        return !this.isCancelled();
    }
    
    default boolean setCancelled(final boolean cancelled) {
        return this.cancellationState().getAndSet(cancelled);
    }
}
