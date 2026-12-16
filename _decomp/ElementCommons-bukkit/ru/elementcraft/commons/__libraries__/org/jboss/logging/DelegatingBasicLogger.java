// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.io.Serializable;

public class DelegatingBasicLogger implements BasicLogger, Serializable
{
    private static final long serialVersionUID = -5774903162389601853L;
    private static final String FQCN;
    protected final Logger log;
    
    public DelegatingBasicLogger(final Logger log) {
        this.log = log;
    }
    
    @Override
    public boolean isTraceEnabled() {
        return this.log.isTraceEnabled();
    }
    
    @Override
    public void trace(final Object message) {
        this.log.trace(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void trace(final Object message, final Throwable t) {
        this.log.trace(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void trace(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.trace(loggerFqcn, message, t);
    }
    
    @Override
    public void trace(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.trace(loggerFqcn, message, params, t);
    }
    
    @Override
    public void tracev(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, params);
    }
    
    @Override
    public void tracev(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1);
    }
    
    @Override
    public void tracev(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1, param2);
    }
    
    @Override
    public void tracev(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1, param2, param3);
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, params);
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1);
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1, param2);
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1, param2, param3);
    }
    
    @Override
    public void tracef(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, params);
    }
    
    @Override
    public void tracef(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1);
    }
    
    @Override
    public void tracef(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1, param2);
    }
    
    @Override
    public void tracef(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, null, format, param1, param2, param3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, params);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1, param2);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.TRACE, t, format, param1, param2, param3);
    }
    
    @Override
    public void tracef(final String format, final int arg) {
        this.log.tracef(format, arg);
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2) {
        this.log.tracef(format, arg1, arg2);
    }
    
    @Override
    public void tracef(final String format, final int arg1, final Object arg2) {
        this.log.tracef(format, arg1, arg2);
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2, final int arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2, final Object arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final String format, final int arg1, final Object arg2, final Object arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg) {
        this.log.tracef(t, format, arg);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2) {
        this.log.tracef(t, format, arg1, arg2);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final Object arg2) {
        this.log.tracef(t, format, arg1, arg2);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2, final int arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2, final Object arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final Object arg2, final Object arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final String format, final long arg) {
        this.log.tracef(format, arg);
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2) {
        this.log.tracef(format, arg1, arg2);
    }
    
    @Override
    public void tracef(final String format, final long arg1, final Object arg2) {
        this.log.tracef(format, arg1, arg2);
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2, final long arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2, final Object arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final String format, final long arg1, final Object arg2, final Object arg3) {
        this.log.tracef(format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg) {
        this.log.tracef(t, format, arg);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2) {
        this.log.tracef(t, format, arg1, arg2);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final Object arg2) {
        this.log.tracef(t, format, arg1, arg2);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2, final long arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2, final Object arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final Object arg2, final Object arg3) {
        this.log.tracef(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public boolean isDebugEnabled() {
        return this.log.isDebugEnabled();
    }
    
    @Override
    public void debug(final Object message) {
        this.log.debug(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void debug(final Object message, final Throwable t) {
        this.log.debug(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void debug(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.debug(loggerFqcn, message, t);
    }
    
    @Override
    public void debug(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.debug(loggerFqcn, message, params, t);
    }
    
    @Override
    public void debugv(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, params);
    }
    
    @Override
    public void debugv(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1);
    }
    
    @Override
    public void debugv(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1, param2);
    }
    
    @Override
    public void debugv(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1, param2, param3);
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, params);
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1);
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1, param2);
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1, param2, param3);
    }
    
    @Override
    public void debugf(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, params);
    }
    
    @Override
    public void debugf(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1);
    }
    
    @Override
    public void debugf(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1, param2);
    }
    
    @Override
    public void debugf(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, null, format, param1, param2, param3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, params);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1, param2);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.DEBUG, t, format, param1, param2, param3);
    }
    
    @Override
    public void debugf(final String format, final int arg) {
        this.log.debugf(format, arg);
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2) {
        this.log.debugf(format, arg1, arg2);
    }
    
    @Override
    public void debugf(final String format, final int arg1, final Object arg2) {
        this.log.debugf(format, arg1, arg2);
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2, final int arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2, final Object arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final String format, final int arg1, final Object arg2, final Object arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg) {
        this.log.debugf(t, format, arg);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2) {
        this.log.debugf(t, format, arg1, arg2);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final Object arg2) {
        this.log.debugf(t, format, arg1, arg2);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2, final int arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2, final Object arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final Object arg2, final Object arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final String format, final long arg) {
        this.log.debugf(format, arg);
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2) {
        this.log.debugf(format, arg1, arg2);
    }
    
    @Override
    public void debugf(final String format, final long arg1, final Object arg2) {
        this.log.debugf(format, arg1, arg2);
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2, final long arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2, final Object arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final String format, final long arg1, final Object arg2, final Object arg3) {
        this.log.debugf(format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg) {
        this.log.debugf(t, format, arg);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2) {
        this.log.debugf(t, format, arg1, arg2);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final Object arg2) {
        this.log.debugf(t, format, arg1, arg2);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2, final long arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2, final Object arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final Object arg2, final Object arg3) {
        this.log.debugf(t, format, arg1, arg2, arg3);
    }
    
    @Override
    public boolean isInfoEnabled() {
        return this.log.isInfoEnabled();
    }
    
    @Override
    public void info(final Object message) {
        this.log.info(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void info(final Object message, final Throwable t) {
        this.log.info(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void info(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.info(loggerFqcn, message, t);
    }
    
    @Override
    public void info(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.info(loggerFqcn, message, params, t);
    }
    
    @Override
    public void infov(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, params);
    }
    
    @Override
    public void infov(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1);
    }
    
    @Override
    public void infov(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1, param2);
    }
    
    @Override
    public void infov(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1, param2, param3);
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, params);
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1);
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1, param2);
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1, param2, param3);
    }
    
    @Override
    public void infof(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, params);
    }
    
    @Override
    public void infof(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1);
    }
    
    @Override
    public void infof(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1, param2);
    }
    
    @Override
    public void infof(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, null, format, param1, param2, param3);
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, params);
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1);
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1, param2);
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.INFO, t, format, param1, param2, param3);
    }
    
    @Override
    public void warn(final Object message) {
        this.log.warn(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void warn(final Object message, final Throwable t) {
        this.log.warn(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void warn(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.warn(loggerFqcn, message, t);
    }
    
    @Override
    public void warn(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.warn(loggerFqcn, message, params, t);
    }
    
    @Override
    public void warnv(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, params);
    }
    
    @Override
    public void warnv(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1);
    }
    
    @Override
    public void warnv(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1, param2);
    }
    
    @Override
    public void warnv(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1, param2, param3);
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, params);
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1);
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1, param2);
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1, param2, param3);
    }
    
    @Override
    public void warnf(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, params);
    }
    
    @Override
    public void warnf(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1);
    }
    
    @Override
    public void warnf(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1, param2);
    }
    
    @Override
    public void warnf(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, null, format, param1, param2, param3);
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, params);
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1);
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1, param2);
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.WARN, t, format, param1, param2, param3);
    }
    
    @Override
    public void error(final Object message) {
        this.log.error(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void error(final Object message, final Throwable t) {
        this.log.error(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void error(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.error(loggerFqcn, message, t);
    }
    
    @Override
    public void error(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.error(loggerFqcn, message, params, t);
    }
    
    @Override
    public void errorv(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, params);
    }
    
    @Override
    public void errorv(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1);
    }
    
    @Override
    public void errorv(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1, param2);
    }
    
    @Override
    public void errorv(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1, param2, param3);
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, params);
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1);
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1, param2);
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1, param2, param3);
    }
    
    @Override
    public void errorf(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, params);
    }
    
    @Override
    public void errorf(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1);
    }
    
    @Override
    public void errorf(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1, param2);
    }
    
    @Override
    public void errorf(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, null, format, param1, param2, param3);
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, params);
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1);
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1, param2);
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.ERROR, t, format, param1, param2, param3);
    }
    
    @Override
    public void fatal(final Object message) {
        this.log.fatal(DelegatingBasicLogger.FQCN, message, null);
    }
    
    @Override
    public void fatal(final Object message, final Throwable t) {
        this.log.fatal(DelegatingBasicLogger.FQCN, message, t);
    }
    
    @Override
    public void fatal(final String loggerFqcn, final Object message, final Throwable t) {
        this.log.fatal(loggerFqcn, message, t);
    }
    
    @Override
    public void fatal(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.log.fatal(loggerFqcn, message, params, t);
    }
    
    @Override
    public void fatalv(final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, params);
    }
    
    @Override
    public void fatalv(final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1);
    }
    
    @Override
    public void fatalv(final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1, param2);
    }
    
    @Override
    public void fatalv(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1, param2, param3);
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, params);
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1);
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1, param2);
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1, param2, param3);
    }
    
    @Override
    public void fatalf(final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, params);
    }
    
    @Override
    public void fatalf(final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1);
    }
    
    @Override
    public void fatalf(final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1, param2);
    }
    
    @Override
    public void fatalf(final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, null, format, param1, param2, param3);
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, params);
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1);
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1, param2);
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, Logger.Level.FATAL, t, format, param1, param2, param3);
    }
    
    @Override
    public void log(final Logger.Level level, final Object message) {
        this.log.log(DelegatingBasicLogger.FQCN, level, message, null, null);
    }
    
    @Override
    public void log(final Logger.Level level, final Object message, final Throwable t) {
        this.log.log(DelegatingBasicLogger.FQCN, level, message, null, t);
    }
    
    @Override
    public void log(final Logger.Level level, final String loggerFqcn, final Object message, final Throwable t) {
        this.log.log(level, loggerFqcn, message, t);
    }
    
    @Override
    public void log(final String loggerFqcn, final Logger.Level level, final Object message, final Object[] params, final Throwable t) {
        this.log.log(loggerFqcn, level, message, params, t);
    }
    
    @Override
    public void logv(final Logger.Level level, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, null, format, params);
    }
    
    @Override
    public void logv(final Logger.Level level, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, null, format, param1);
    }
    
    @Override
    public void logv(final Logger.Level level, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, null, format, param1, param2);
    }
    
    @Override
    public void logv(final Logger.Level level, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, null, format, param1, param2, param3);
    }
    
    @Override
    public void logv(final Logger.Level level, final Throwable t, final String format, final Object... params) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, t, format, params);
    }
    
    @Override
    public void logv(final Logger.Level level, final Throwable t, final String format, final Object param1) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, t, format, param1);
    }
    
    @Override
    public void logv(final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, t, format, param1, param2);
    }
    
    @Override
    public void logv(final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(DelegatingBasicLogger.FQCN, level, t, format, param1, param2, param3);
    }
    
    @Override
    public void logv(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object... params) {
        this.log.logv(loggerFqcn, level, t, format, params);
    }
    
    @Override
    public void logv(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1) {
        this.log.logv(loggerFqcn, level, t, format, param1);
    }
    
    @Override
    public void logv(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logv(loggerFqcn, level, t, format, param1, param2);
    }
    
    @Override
    public void logv(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logv(loggerFqcn, level, t, format, param1, param2, param3);
    }
    
    @Override
    public void logf(final Logger.Level level, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, null, format, params);
    }
    
    @Override
    public void logf(final Logger.Level level, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, null, format, param1);
    }
    
    @Override
    public void logf(final Logger.Level level, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, null, format, param1, param2);
    }
    
    @Override
    public void logf(final Logger.Level level, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, null, format, param1, param2, param3);
    }
    
    @Override
    public void logf(final Logger.Level level, final Throwable t, final String format, final Object... params) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, t, format, params);
    }
    
    @Override
    public void logf(final Logger.Level level, final Throwable t, final String format, final Object param1) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, t, format, param1);
    }
    
    @Override
    public void logf(final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, t, format, param1, param2);
    }
    
    @Override
    public void logf(final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(DelegatingBasicLogger.FQCN, level, t, format, param1, param2, param3);
    }
    
    @Override
    public void logf(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1) {
        this.log.logf(loggerFqcn, level, t, format, param1);
    }
    
    @Override
    public void logf(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        this.log.logf(loggerFqcn, level, t, format, param1, param2);
    }
    
    @Override
    public void logf(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        this.log.logf(loggerFqcn, level, t, format, param1, param2, param3);
    }
    
    @Override
    public void logf(final String loggerFqcn, final Logger.Level level, final Throwable t, final String format, final Object... params) {
        this.log.logf(loggerFqcn, level, t, format, params);
    }
    
    @Override
    public boolean isEnabled(final Logger.Level level) {
        return this.log.isEnabled(level);
    }
    
    static {
        FQCN = DelegatingBasicLogger.class.getName();
    }
}
