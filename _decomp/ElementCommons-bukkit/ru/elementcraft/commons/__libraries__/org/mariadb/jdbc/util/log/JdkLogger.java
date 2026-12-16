// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log;

import java.util.regex.Matcher;
import java.util.logging.Level;

public class JdkLogger implements Logger
{
    private final java.util.logging.Logger logger;
    
    public JdkLogger(final java.util.logging.Logger logger) {
        this.logger = logger;
    }
    
    @Override
    public String getName() {
        return this.logger.getName();
    }
    
    @Override
    public boolean isTraceEnabled() {
        return this.logger.isLoggable(Level.FINEST);
    }
    
    @Override
    public void trace(final String msg) {
        this.logger.log(Level.FINEST, msg);
    }
    
    @Override
    public void trace(final String format, final Object... arguments) {
        this.logger.log(Level.FINEST, this.format(format, arguments));
    }
    
    @Override
    public void trace(final String msg, final Throwable t) {
        this.logger.log(Level.FINEST, msg, t);
    }
    
    @Override
    public boolean isDebugEnabled() {
        return this.logger.isLoggable(Level.FINE);
    }
    
    @Override
    public void debug(final String msg) {
        this.logger.log(Level.FINE, msg);
    }
    
    @Override
    public void debug(final String format, final Object... arguments) {
        this.logger.log(Level.FINE, this.format(format, arguments));
    }
    
    @Override
    public void debug(final String msg, final Throwable t) {
        this.logger.log(Level.FINE, msg, t);
    }
    
    @Override
    public boolean isInfoEnabled() {
        return this.logger.isLoggable(Level.INFO);
    }
    
    @Override
    public void info(final String msg) {
        this.logger.log(Level.INFO, msg);
    }
    
    @Override
    public void info(final String format, final Object... arguments) {
        this.logger.log(Level.INFO, this.format(format, arguments));
    }
    
    @Override
    public void info(final String msg, final Throwable t) {
        this.logger.log(Level.INFO, msg, t);
    }
    
    @Override
    public boolean isWarnEnabled() {
        return this.logger.isLoggable(Level.WARNING);
    }
    
    @Override
    public void warn(final String msg) {
        this.logger.log(Level.WARNING, msg);
    }
    
    @Override
    public void warn(final String format, final Object... arguments) {
        this.logger.log(Level.WARNING, this.format(format, arguments));
    }
    
    @Override
    public void warn(final String msg, final Throwable t) {
        this.logger.log(Level.WARNING, msg, t);
    }
    
    @Override
    public boolean isErrorEnabled() {
        return this.logger.isLoggable(Level.SEVERE);
    }
    
    @Override
    public void error(final String msg) {
        this.logger.log(Level.SEVERE, msg);
    }
    
    @Override
    public void error(final String format, final Object... arguments) {
        this.logger.log(Level.SEVERE, this.format(format, arguments));
    }
    
    @Override
    public void error(final String msg, final Throwable t) {
        this.logger.log(Level.SEVERE, msg, t);
    }
    
    final String format(final String from, final Object... arguments) {
        if (from != null) {
            String computed = from;
            for (final Object argument : arguments) {
                computed = computed.replaceFirst("\\{}", Matcher.quoteReplacement(String.valueOf(argument)));
            }
            return computed;
        }
        return null;
    }
}
