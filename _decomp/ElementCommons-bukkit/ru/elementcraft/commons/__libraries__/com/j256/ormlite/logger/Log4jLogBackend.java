// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import org.apache.log4j.Priority;
import org.apache.log4j.Logger;

public class Log4jLogBackend implements LogBackend
{
    private final Logger logger;
    
    public Log4jLogBackend(final String className) {
        this.logger = Logger.getLogger(className);
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        return this.logger.isEnabledFor((Priority)this.levelToLog4jLevel(level));
    }
    
    @Override
    public void log(final Level level, final String msg) {
        this.logger.log((Priority)this.levelToLog4jLevel(level), (Object)msg);
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable t) {
        this.logger.log((Priority)this.levelToLog4jLevel(level), (Object)msg, t);
    }
    
    private org.apache.log4j.Level levelToLog4jLevel(final Level level) {
        switch (level) {
            case TRACE: {
                return org.apache.log4j.Level.TRACE;
            }
            case DEBUG: {
                return org.apache.log4j.Level.DEBUG;
            }
            case WARNING: {
                return org.apache.log4j.Level.WARN;
            }
            case ERROR: {
                return org.apache.log4j.Level.ERROR;
            }
            case FATAL: {
                return org.apache.log4j.Level.FATAL;
            }
            default: {
                return org.apache.log4j.Level.INFO;
            }
        }
    }
    
    public static class Log4jLogBackendFactory implements LogBackendFactory
    {
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new Log4jLogBackend(classLabel);
        }
    }
}
