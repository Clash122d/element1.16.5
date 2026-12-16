// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import java.util.logging.Logger;

public class JavaUtilLogBackend implements LogBackend
{
    private final Logger logger;
    
    public JavaUtilLogBackend(final String className) {
        this.logger = Logger.getLogger(className);
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        return this.logger.isLoggable(this.levelToJavaLevel(level));
    }
    
    @Override
    public void log(final Level level, final String msg) {
        this.logger.log(this.levelToJavaLevel(level), msg);
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable throwable) {
        this.logger.log(this.levelToJavaLevel(level), msg, throwable);
    }
    
    private java.util.logging.Level levelToJavaLevel(final Level level) {
        switch (level) {
            case TRACE: {
                return java.util.logging.Level.FINER;
            }
            case DEBUG: {
                return java.util.logging.Level.FINE;
            }
            case WARNING: {
                return java.util.logging.Level.WARNING;
            }
            case ERROR: {
                return java.util.logging.Level.SEVERE;
            }
            case FATAL: {
                return java.util.logging.Level.SEVERE;
            }
            default: {
                return java.util.logging.Level.INFO;
            }
        }
    }
    
    public static class JavaUtilLogBackendFactory implements LogBackendFactory
    {
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new JavaUtilLogBackend(classLabel);
        }
    }
}
