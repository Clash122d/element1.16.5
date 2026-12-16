// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.logger;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class CommonsLoggingLogBackend implements LogBackend
{
    private final Log log;
    
    public CommonsLoggingLogBackend(final String className) {
        this.log = LogFactory.getLog(className);
    }
    
    @Override
    public boolean isLevelEnabled(final Level level) {
        switch (level) {
            case TRACE: {
                return this.log.isTraceEnabled();
            }
            case DEBUG: {
                return this.log.isDebugEnabled();
            }
            case WARNING: {
                return this.log.isWarnEnabled();
            }
            case ERROR: {
                return this.log.isErrorEnabled();
            }
            case FATAL: {
                return this.log.isFatalEnabled();
            }
            default: {
                return this.log.isInfoEnabled();
            }
        }
    }
    
    @Override
    public void log(final Level level, final String msg) {
        switch (level) {
            case TRACE: {
                this.log.trace(msg);
                break;
            }
            case DEBUG: {
                this.log.debug(msg);
                break;
            }
            case WARNING: {
                this.log.warn(msg);
                break;
            }
            case ERROR: {
                this.log.error(msg);
                break;
            }
            case FATAL: {
                this.log.fatal(msg);
                break;
            }
            default: {
                this.log.info(msg);
                break;
            }
        }
    }
    
    @Override
    public void log(final Level level, final String msg, final Throwable t) {
        switch (level) {
            case TRACE: {
                this.log.trace(msg, t);
                break;
            }
            case DEBUG: {
                this.log.debug(msg, t);
                break;
            }
            case WARNING: {
                this.log.warn(msg, t);
                break;
            }
            case ERROR: {
                this.log.error(msg, t);
                break;
            }
            case FATAL: {
                this.log.fatal(msg, t);
                break;
            }
            default: {
                this.log.info(msg, t);
                break;
            }
        }
    }
    
    public static class CommonsLoggingLogBackendFactory implements LogBackendFactory
    {
        @Override
        public LogBackend createLogBackend(final String classLabel) {
            return new CommonsLoggingLogBackend(classLabel);
        }
    }
}
