// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.log;

import net.luckperms.api.platform.PlatformEntity;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.actionlog.Action;
import net.luckperms.api.event.type.Cancellable;
import net.luckperms.api.event.LuckPermsEvent;

public interface LogNotifyEvent extends LuckPermsEvent, Cancellable
{
    @Param(0)
    Action getEntry();
    
    @Param(1)
    Origin getOrigin();
    
    @Param(2)
    PlatformEntity getNotifiable();
    
    public enum Origin
    {
        LOCAL, 
        LOCAL_API, 
        REMOTE;
    }
}
