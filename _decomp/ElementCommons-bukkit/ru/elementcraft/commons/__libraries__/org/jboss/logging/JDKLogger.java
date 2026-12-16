// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.util.logging.Level;
import java.util.ResourceBundle;
import java.util.MissingResourceException;
import java.util.logging.LogRecord;

final class JDKLogger extends Logger
{
    private static final long serialVersionUID = 2563174097983721393L;
    private final transient java.util.logging.Logger logger;
    
    public JDKLogger(final String name) {
        super(name);
        this.logger = java.util.logging.Logger.getLogger(name);
    }
    
    @Override
    protected void doLog(final Level level, final String loggerClassName, final Object message, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            try {
                final JBossLogRecord rec = new JBossLogRecord(translate(level), String.valueOf(message), loggerClassName);
                if (thrown != null) {
                    rec.setThrown(thrown);
                }
                rec.setLoggerName(this.getName());
                rec.setParameters(parameters);
                rec.setResourceBundleName(this.logger.getResourceBundleName());
                rec.setResourceBundle(this.logger.getResourceBundle());
                this.logger.log(rec);
            }
            catch (final Throwable t) {}
        }
    }
    
    @Override
    protected void doLogf(final Level level, final String loggerClassName, String format, final Object[] parameters, final Throwable thrown) {
        if (this.isEnabled(level)) {
            try {
                final ResourceBundle resourceBundle = this.logger.getResourceBundle();
                if (resourceBundle != null) {
                    try {
                        format = resourceBundle.getString(format);
                    }
                    catch (final MissingResourceException ex) {}
                }
                final String msg = (parameters == null) ? String.format(format, new Object[0]) : String.format(format, parameters);
                final JBossLogRecord rec = new JBossLogRecord(translate(level), msg, loggerClassName);
                if (thrown != null) {
                    rec.setThrown(thrown);
                }
                rec.setLoggerName(this.getName());
                rec.setResourceBundleName(this.logger.getResourceBundleName());
                rec.setResourceBundle(null);
                rec.setParameters(null);
                this.logger.log(rec);
            }
            catch (final Throwable t) {}
        }
    }
    
    private static java.util.logging.Level translate(final Level level) {
        if (level == Level.TRACE) {
            return JDKLevel.TRACE;
        }
        if (level == Level.DEBUG) {
            return JDKLevel.DEBUG;
        }
        return infoOrHigher(level);
    }
    
    private static java.util.logging.Level infoOrHigher(final Level level) {
        if (level == Level.INFO) {
            return JDKLevel.INFO;
        }
        if (level == Level.WARN) {
            return JDKLevel.WARN;
        }
        if (level == Level.ERROR) {
            return JDKLevel.ERROR;
        }
        if (level == Level.FATAL) {
            return JDKLevel.FATAL;
        }
        return JDKLevel.ALL;
    }
    
    @Override
    public boolean isEnabled(final Level level) {
        return this.logger.isLoggable(translate(level));
    }
}
