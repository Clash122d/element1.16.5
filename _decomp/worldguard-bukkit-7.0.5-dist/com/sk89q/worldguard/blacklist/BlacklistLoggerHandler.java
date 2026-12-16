// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist;

import java.util.Iterator;
import com.sk89q.worldguard.blacklist.event.BlacklistEvent;
import java.util.HashSet;
import java.util.Set;
import com.sk89q.worldguard.blacklist.logger.LoggerHandler;

public class BlacklistLoggerHandler implements LoggerHandler
{
    private Set<LoggerHandler> handlers;
    
    public BlacklistLoggerHandler() {
        this.handlers = new HashSet<LoggerHandler>();
    }
    
    public void addHandler(final LoggerHandler handler) {
        this.handlers.add(handler);
    }
    
    public void removeHandler(final LoggerHandler handler) {
        this.handlers.remove(handler);
    }
    
    public void clearHandlers() {
        this.handlers.clear();
    }
    
    @Override
    public void logEvent(final BlacklistEvent event, final String comment) {
        for (final LoggerHandler handler : this.handlers) {
            handler.logEvent(event, comment);
        }
    }
    
    @Override
    public void close() {
        for (final LoggerHandler handler : this.handlers) {
            handler.close();
        }
    }
}
