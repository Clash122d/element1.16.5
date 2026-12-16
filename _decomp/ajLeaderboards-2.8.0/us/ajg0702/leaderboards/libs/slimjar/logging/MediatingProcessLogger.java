// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.logging;

import java.util.Iterator;
import java.util.Collection;

public final class MediatingProcessLogger implements ProcessLogger
{
    private final Collection<ProcessLogger> loggers;
    
    public MediatingProcessLogger(final Collection<ProcessLogger> loggers) {
        this.loggers = loggers;
    }
    
    @Override
    public void log(final String message, final Object... args) {
        for (final ProcessLogger logger : this.loggers) {
            logger.log(message, args);
        }
    }
    
    @Override
    public void debug(final String message, final Object... args) {
        for (final ProcessLogger logger : this.loggers) {
            logger.debug(message, args);
        }
    }
    
    public void addLogger(final ProcessLogger logger) {
        this.loggers.add(logger);
    }
    
    public void removeLogger(final ProcessLogger logger) {
        this.loggers.remove(logger);
    }
    
    public void clearLoggers() {
        this.loggers.clear();
    }
}
