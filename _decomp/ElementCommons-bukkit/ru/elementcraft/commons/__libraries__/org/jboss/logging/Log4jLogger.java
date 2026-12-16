// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.text.MessageFormat;
import org.apache.log4j.Level;
import org.apache.log4j.Priority;

final class Log4jLogger extends Logger
{
    private static final long serialVersionUID = -5446154366955151335L;
    private final org.apache.log4j.Logger logger;
    
    Log4jLogger(final String name) {
        super(name);
        this.logger = org.apache.log4j.Logger.getLogger(name);
    }
    
    @Override
    public boolean isEnabled(final Level level) {
        final org.apache.log4j.Level l = translate(level);
        return this.logger.isEnabledFor((Priority)l) && l.isGreaterOrEqual((Priority)this.logger.getEffectiveLevel());
    }
    
    @Override
    protected void doLog(final Level level, final String loggerClassName, final Object message, final Object[] parameters, final Throwable thrown) {
        final org.apache.log4j.Level translatedLevel = translate(level);
        if (this.logger.isEnabledFor((Priority)translatedLevel)) {
            try {
                this.logger.log(loggerClassName, (Priority)translatedLevel, (parameters == null || parameters.length == 0) ? message : MessageFormat.format(String.valueOf(message), parameters), thrown);
            }
            catch (final Throwable t) {}
        }
    }
    
    @Override
    protected void doLogf(final Level level, final String loggerClassName, final String format, final Object[] parameters, final Throwable thrown) {
        final org.apache.log4j.Level translatedLevel = translate(level);
        if (this.logger.isEnabledFor((Priority)translatedLevel)) {
            try {
                this.logger.log(loggerClassName, (Priority)translatedLevel, (Object)((parameters == null) ? String.format(format, new Object[0]) : String.format(format, parameters)), thrown);
            }
            catch (final Throwable t) {}
        }
    }
    
    private static org.apache.log4j.Level translate(final Level level) {
        if (level == Level.TRACE) {
            return org.apache.log4j.Level.TRACE;
        }
        if (level == Level.DEBUG) {
            return org.apache.log4j.Level.DEBUG;
        }
        return infoOrHigher(level);
    }
    
    private static org.apache.log4j.Level infoOrHigher(final Level level) {
        if (level == Level.INFO) {
            return org.apache.log4j.Level.INFO;
        }
        if (level == Level.WARN) {
            return org.apache.log4j.Level.WARN;
        }
        if (level == Level.ERROR) {
            return org.apache.log4j.Level.ERROR;
        }
        if (level == Level.FATAL) {
            return org.apache.log4j.Level.FATAL;
        }
        return org.apache.log4j.Level.ALL;
    }
}
