// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4j2LogBackend implements LogBackend
{
    private final Logger logger;
    
    public Log4j2LogBackend(final String className) {
        this.logger = LogManager.getLogger(className);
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
                return this.logger.isFatalEnabled();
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
                this.logger.fatal(msg);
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
                this.logger.fatal(msg, t);
                break;
            }
            default: {
                this.logger.info(msg, t);
                break;
            }
        }
    }
    
    public static class Log4j2LogBackendFactory implements LogBackendFactory
    {
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new Log4j2LogBackend(classLabel);
        }
    }
}
