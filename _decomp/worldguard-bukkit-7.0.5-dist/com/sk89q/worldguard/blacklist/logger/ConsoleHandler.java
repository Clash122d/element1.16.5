// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.logger;

import java.util.logging.Level;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import java.util.logging.Logger;

public class ConsoleHandler implements LoggerHandler
{
    private String worldName;
    private final Logger logger;
    
    public ConsoleHandler(final String worldName, final Logger logger) {
        this.worldName = worldName;
        this.logger = logger;
    }
    
    @Override
    public void logEvent(final BlacklistEvent event, final String comment) {
        this.logger.log(Level.INFO, "[" + this.worldName + "] " + event.getLoggerMessage() + ((comment != null) ? (" (" + comment + ")") : ""));
    }
    
    @Override
    public void close() {
    }
}
