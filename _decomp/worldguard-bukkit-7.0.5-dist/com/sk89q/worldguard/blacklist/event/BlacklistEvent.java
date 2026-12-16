// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.event;

import com.sk89q.worldguard.blacklist.target.Target;
import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldguard.LocalPlayer;

public interface BlacklistEvent
{
    @Nullable
    LocalPlayer getPlayer();
    
    String getCauseName();
    
    BlockVector3 getPosition();
    
    BlockVector3 getLoggedPosition();
    
    Target getTarget();
    
    String getDescription();
    
    String getLoggerMessage();
    
    EventType getEventType();
}
