// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player;

import net.luckperms.api.model.user.User;
import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.util.Result;
import net.luckperms.api.event.LuckPermsEvent;

public interface PlayerLoginProcessEvent extends LuckPermsEvent, Result
{
    @Param(0)
    UUID getUniqueId();
    
    @Param(1)
    String getUsername();
    
    default boolean wasSuccessful() {
        return this.getUser() != null;
    }
    
    @Param(2)
    User getUser();
}
