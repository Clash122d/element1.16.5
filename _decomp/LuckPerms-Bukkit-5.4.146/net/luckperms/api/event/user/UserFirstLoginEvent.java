// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.user;

import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.LuckPermsEvent;

public interface UserFirstLoginEvent extends LuckPermsEvent
{
    @Param(0)
    UUID getUniqueId();
    
    @Param(1)
    String getUsername();
}
