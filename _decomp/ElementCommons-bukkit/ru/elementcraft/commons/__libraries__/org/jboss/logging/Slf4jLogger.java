// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.text.MessageFormat;

final class Slf4jLogger extends Logger
{
    private static final long serialVersionUID = 8685757928087758380L;
    private final org.slf4j.Logger logger;
    
    Slf4jLogger(final String name, final org.slf4j.Logger logger) {
        super(name);
        this.logger = logger;
    }
    
    @Override
    public boolean isEnabled(final Level level) {
        if (level == Level.TRACE) {
            return this.logger.isTraceEnabled();
        }
        if (level == Level.DEBUG) {
            return this.logger.isDebugEnabled();
        }
        return this.infoOrHigherEnabled(level);
    }
    
    private boolean infoOrHigherEnabled(final Level level) {
        if (level == Level.INFO) {
            return this.logger.isInfoEnabled();
        }
        if (level == Level.WARN) {
            return this.logger.isWarnEnabled();
        }
        return (level != Level.ERROR && level != Level.FATAL) || this.logger.isErrorEnabled();
    }
    
    @Override
    protected void doLog(final Level level, final String loggerClassName, final Object message, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            try {
                final String text = (parameters == null || parameters.length == 0) ? String.valueOf(message) : MessageFormat.format(String.valueOf(message), parameters);
                if (level == Level.INFO) {
                    this.logger.info(text, thrown);
                }
                else if (level == Level.WARN) {
                    this.logger.warn(text, thrown);
                }
                else if (level == Level.ERROR || level == Level.FATAL) {
                    this.logger.error(text, thrown);
                }
                else if (level == Level.DEBUG) {
                    this.logger.debug(text, thrown);
                }
                else if (level == Level.TRACE) {
                    this.logger.debug(text, thrown);
                }
            }
            catch (final Throwable t) {}
        }
    }
    
    @Override
    protected void doLogf(final Level level, final String loggerClassName, final String format, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            try {
                final String text = (parameters == null) ? String.format(format, new Object[0]) : String.format(format, parameters);
                if (level == Level.INFO) {
                    this.logger.info(text, thrown);
                }
                else if (level == Level.WARN) {
                    this.logger.warn(text, thrown);
                }
                else if (level == Level.ERROR || level == Level.FATAL) {
                    this.logger.error(text, thrown);
                }
                else if (level == Level.DEBUG) {
                    this.logger.debug(text, thrown);
                }
                else if (level == Level.TRACE) {
                    this.logger.debug(text, thrown);
                }
            }
            catch (final Throwable t) {}
        }
    }
}
