// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.sync;

import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.LuckPermsEvent;

public interface PostNetworkSyncEvent extends LuckPermsEvent
{
    @Param(0)
    UUID getSyncId();
    
    @Param(1)
    SyncType getType();
    
    @Param(2)
    boolean didSyncOccur();
    
    @Param(3)
    UUID getSpecificUserUniqueId();
}
