// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player.lookup;

import java.util.concurrent.atomic.AtomicBoolean;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.LuckPermsEvent;

public interface UsernameValidityCheckEvent extends LuckPermsEvent
{
    @Param(0)
    String getUsername();
    
    @Param(1)
    AtomicBoolean validityState();
    
    default boolean isValid() {
        return this.validityState().get();
    }
    
    default void setValid(final boolean valid) {
        this.validityState().set(valid);
    }
}
