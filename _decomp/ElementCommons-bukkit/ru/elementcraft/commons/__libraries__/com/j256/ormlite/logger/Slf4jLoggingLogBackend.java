// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import org.slf4j.LoggerFactory;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

public class Slf4jLoggingLogBackend implements LogBackend
{
    private final Logger logger;
    
    public Slf4jLoggingLogBackend(final Logger logger) {
        this.logger = logger;
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        switch (level) {
            case TRACE: {
                return this.logger.isTraceEnabled();
            }
            case DEBUG: {
                return this.logger.isDebugEnabled();
            }
            case WARNING: {
                return this.logger.isWarnEnabled();
            }
            case ERROR: {
                return this.logger.isErrorEnabled();
            }
            case FATAL: {
                return this.logger.isErrorEnabled();
            }
            default: {
                return this.logger.isInfoEnabled();
            }
        }
    }
    
    @Override
    public void log(final Level level, final String msg) {
        switch (level) {
            case TRACE: {
                this.logger.trace(msg);
                break;
            }
            case DEBUG: {
                this.logger.debug(msg);
                break;
            }
            case WARNING: {
                this.logger.warn(msg);
                break;
            }
            case ERROR: {
                this.logger.error(msg);
                break;
            }
            case FATAL: {
                this.logger.error(msg);
                break;
            }
            default: {
                this.logger.info(msg);
                break;
            }
        }
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable t) {
        switch (level) {
            case TRACE: {
                this.logger.trace(msg, t);
                break;
            }
            case DEBUG: {
                this.logger.debug(msg, t);
                break;
            }
            case WARNING: {
                this.logger.warn(msg, t);
                break;
            }
            case ERROR: {
                this.logger.error(msg, t);
                break;
            }
            case FATAL: {
                this.logger.error(msg, t);
                break;
            }
            default: {
                this.logger.info(msg, t);
                break;
            }
        }
    }
    
    public static class Slf4jLoggingLogBackendFactory implements LogBackendFactory
    {
        private final ILoggerFactory factory;
        
        public Slf4jLoggingLogBackendFactory() {
            this.factory = LoggerFactory.getILoggerFactory();
        }
        
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new Slf4jLoggingLogBackend(this.factory.getLogger(classLabel));
        }
    }
}
