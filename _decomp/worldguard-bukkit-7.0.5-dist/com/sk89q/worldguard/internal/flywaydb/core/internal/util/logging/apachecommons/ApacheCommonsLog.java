// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.apachecommons;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class ApacheCommonsLog implements Log
{
    private final org.apache.commons.logging.Log logger;
    
    public ApacheCommonsLog(final org.apache.commons.logging.Log logger) {
        this.logger = logger;
    }
    
    @Override
    public void debug(final String message) {
        this.logger.debug((Object)message);
    }
    
    @Override
    public void info(final String message) {
        this.logger.info((Object)message);
    }
    
    @Override
    public void warn(final String message) {
        this.logger.warn((Object)message);
    }
    
    @Override
    public void error(final String message) {
        this.logger.error((Object)message);
    }
    
    @Override
    public void error(final String message, final Exception e) {
        this.logger.error((Object)message, (Throwable)e);
    }
}
