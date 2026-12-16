// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.log;

import net.luckperms.api.actionlog.Action;
import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.LuckPermsEvent;

public interface LogReceiveEvent extends LuckPermsEvent
{
    @Param(0)
    UUID getLogId();
    
    @Param(1)
    Action getEntry();
}
