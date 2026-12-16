// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log;

public class Slf4JLogger implements Logger
{
    private final org.slf4j.Logger logger;
    
    public Slf4JLogger(final org.slf4j.Logger logger) {
        this.logger = logger;
    }
    
    @Override
    public String getName() {
        return this.logger.getName();
    }
    
    @Override
    public boolean isTraceEnabled() {
        return this.logger.isTraceEnabled();
    }
    
    @Override
    public void trace(final String msg) {
        this.logger.trace(msg);
    }
    
    @Override
    public void trace(final String format, final Object... arguments) {
        this.logger.trace(format, arguments);
    }
    
    @Override
    public void trace(final String msg, final Throwable t) {
        this.logger.trace(msg, t);
    }
    
    @Override
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }
    
    @Override
    public void debug(final String msg) {
        this.logger.debug(msg);
    }
    
    @Override
    public void debug(final String format, final Object... arguments) {
        this.logger.debug(format, arguments);
    }
    
    @Override
    public void debug(final String msg, final Throwable t) {
        this.logger.debug(msg, t);
    }
    
    @Override
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }
    
    @Override
    public void info(final String msg) {
        this.logger.info(msg);
    }
    
    @Override
    public void info(final String format, final Object... arguments) {
        this.logger.info(format, arguments);
    }
    
    @Override
    public void info(final String msg, final Throwable t) {
        this.logger.info(msg, t);
    }
    
    @Override
    public boolean isWarnEnabled() {
        return this.logger.isWarnEnabled();
    }
    
    @Override
    public void warn(final String msg) {
        this.logger.warn(msg);
    }
    
    @Override
    public void warn(final String format, final Object... arguments) {
        this.logger.warn(format, arguments);
    }
    
    @Override
    public void warn(final String msg, final Throwable t) {
        this.logger.warn(msg, t);
    }
    
    @Override
    public boolean isErrorEnabled() {
        return this.logger.isErrorEnabled();
    }
    
    @Override
    public void error(final String msg) {
        this.logger.error(msg);
    }
    
    @Override
    public void error(final String format, final Object... arguments) {
        this.logger.error(format, arguments);
    }
    
    @Override
    public void error(final String msg, final Throwable t) {
        this.logger.error(msg, t);
    }
}
