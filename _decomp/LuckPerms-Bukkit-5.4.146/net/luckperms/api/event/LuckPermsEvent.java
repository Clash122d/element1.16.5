// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event;

import net.luckperms.api.LuckPerms;

public interface LuckPermsEvent
{
    LuckPerms getLuckPerms();
    
    Class<? extends LuckPermsEvent> getEventType();
}
