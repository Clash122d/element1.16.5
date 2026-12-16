// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.messaging;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.LuckPermsEvent;

public interface CustomMessageReceiveEvent extends LuckPermsEvent
{
    @Param(0)
    String getChannelId();
    
    @Param(1)
    String getPayload();
}
