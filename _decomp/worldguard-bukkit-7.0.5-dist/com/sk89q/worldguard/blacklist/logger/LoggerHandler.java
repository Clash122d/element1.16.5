// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.logger;

import com.sk89q.worldguard.blacklist.event.BlacklistEvent;

public interface LoggerHandler
{
    void logEvent(final BlacklistEvent p0, final String p1);
    
    void close();
}
