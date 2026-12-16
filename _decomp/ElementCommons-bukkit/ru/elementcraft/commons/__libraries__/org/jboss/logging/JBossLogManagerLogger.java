// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.logging.Level;
import org.jboss.logmanager.ExtLogRecord;

final class JBossLogManagerLogger extends Logger
{
    private static final long serialVersionUID = 7429618317727584742L;
    private final org.jboss.logmanager.Logger logger;
    
    JBossLogManagerLogger(final String name, final org.jboss.logmanager.Logger logger) {
        super(name);
        this.logger = logger;
    }
    
    @Override
    public boolean isEnabled(final Level level) {
        return this.logger.isLoggable(translate(level));
    }
    
    @Override
    protected void doLog(final Level level, final String loggerClassName, final Object message, final Object[] parameters, final Throwable thrown) {
        final java.util.logging.Level translatedLevel = translate(level);
        if (this.logger.isLoggable(translatedLevel)) {
            if (parameters == null) {
                this.logger.log(loggerClassName, translatedLevel, String.valueOf(message), thrown);
            }
            else {
                this.logger.log(loggerClassName, translatedLevel, String.valueOf(message), ExtLogRecord.FormatStyle.MESSAGE_FORMAT, parameters, thrown);
            }
        }
    }
    
    @Override
    protected void doLogf(final Level level, final String loggerClassName, final String format, final Object[] parameters, final Throwable thrown) {
        if (parameters == null) {
            this.logger.log(loggerClassName, translate(level), format, thrown);
        }
        else {
            this.logger.log(loggerClassName, translate(level), format, ExtLogRecord.FormatStyle.PRINTF, parameters, thrown);
        }
    }
    
    private static java.util.logging.Level translate(final Level level) {
        if (level == Level.TRACE) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.TRACE;
        }
        if (level == Level.DEBUG) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.DEBUG;
        }
        return infoOrHigher(level);
    }
    
    private static java.util.logging.Level infoOrHigher(final Level level) {
        if (level == Level.INFO) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.INFO;
        }
        if (level == Level.WARN) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.WARN;
        }
        if (level == Level.ERROR) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.ERROR;
        }
        if (level == Level.FATAL) {
            return (java.util.logging.Level)org.jboss.logmanager.Level.FATAL;
        }
        return org.jboss.logmanager.Level.ALL;
    }
}
