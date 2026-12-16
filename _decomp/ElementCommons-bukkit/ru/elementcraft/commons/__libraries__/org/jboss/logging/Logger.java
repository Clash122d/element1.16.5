// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Locale;
import java.io.Serializable;

public abstract class Logger implements Serializable, BasicLogger
{
    private static final long serialVersionUID = 4232175575988879434L;
    private static final String FQCN;
    private final String name;
    
    protected Logger(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    protected abstract void doLog(final Level p0, final String p1, final Object p2, final Object[] p3, final Throwable p4);
    
    protected abstract void doLogf(final Level p0, final String p1, final String p2, final Object[] p3, final Throwable p4);
    
    @Override
    public boolean isTraceEnabled() {
        return this.isEnabled(Level.TRACE);
    }
    
    @Override
    public void trace(final Object message) {
        this.doLog(Level.TRACE, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void trace(final Object message, final Throwable t) {
        this.doLog(Level.TRACE, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void trace(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.TRACE, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void trace(final Object message, final Object[] params) {
        this.doLog(Level.TRACE, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void trace(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.TRACE, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void trace(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.TRACE, loggerFqcn, message, params, t);
    }
    
    @Override
    public void tracev(final String format, final Object... params) {
        this.doLog(Level.TRACE, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void tracev(final String format, final Object param1) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void tracev(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void tracev(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.TRACE, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void tracev(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLog(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void tracef(final String format, final Object... params) {
        this.doLogf(Level.TRACE, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void tracef(final String format, final Object param1) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.TRACE, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg1, final Object arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2, final int arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg1, final int arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final int arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final Object arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2, final int arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final int arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final int arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg1, final Object arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2, final long arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg1, final long arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final String format, final long arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final Object arg2) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2, final long arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final long arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void tracef(final Throwable t, final String format, final long arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.TRACE)) {
            this.doLogf(Level.TRACE, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public boolean isDebugEnabled() {
        return this.isEnabled(Level.DEBUG);
    }
    
    @Override
    public void debug(final Object message) {
        this.doLog(Level.DEBUG, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void debug(final Object message, final Throwable t) {
        this.doLog(Level.DEBUG, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void debug(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.DEBUG, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void debug(final Object message, final Object[] params) {
        this.doLog(Level.DEBUG, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void debug(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.DEBUG, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void debug(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.DEBUG, loggerFqcn, message, params, t);
    }
    
    @Override
    public void debugv(final String format, final Object... params) {
        this.doLog(Level.DEBUG, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void debugv(final String format, final Object param1) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void debugv(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void debugv(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.DEBUG, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void debugv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLog(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void debugf(final String format, final Object... params) {
        this.doLogf(Level.DEBUG, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void debugf(final String format, final Object param1) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.DEBUG, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg1, final Object arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2, final int arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg1, final int arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final int arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final Object arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2, final int arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final int arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final int arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg1, final Object arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2, final long arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg1, final long arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final String format, final long arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, null);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final Object arg2) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2, final long arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final long arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public void debugf(final Throwable t, final String format, final long arg1, final Object arg2, final Object arg3) {
        if (this.isEnabled(Level.DEBUG)) {
            this.doLogf(Level.DEBUG, Logger.FQCN, format, new Object[] { arg1, arg2, arg3 }, t);
        }
    }
    
    @Override
    public boolean isInfoEnabled() {
        return this.isEnabled(Level.INFO);
    }
    
    @Override
    public void info(final Object message) {
        this.doLog(Level.INFO, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void info(final Object message, final Throwable t) {
        this.doLog(Level.INFO, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void info(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.INFO, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void info(final Object message, final Object[] params) {
        this.doLog(Level.INFO, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void info(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.INFO, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void info(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.INFO, loggerFqcn, message, params, t);
    }
    
    @Override
    public void infov(final String format, final Object... params) {
        this.doLog(Level.INFO, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void infov(final String format, final Object param1) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void infov(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void infov(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.INFO, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void infov(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.INFO)) {
            this.doLog(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void infof(final String format, final Object... params) {
        this.doLogf(Level.INFO, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void infof(final String format, final Object param1) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void infof(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void infof(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.INFO, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void infof(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.INFO)) {
            this.doLogf(Level.INFO, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void warn(final Object message) {
        this.doLog(Level.WARN, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void warn(final Object message, final Throwable t) {
        this.doLog(Level.WARN, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void warn(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.WARN, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void warn(final Object message, final Object[] params) {
        this.doLog(Level.WARN, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void warn(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.WARN, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void warn(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.WARN, loggerFqcn, message, params, t);
    }
    
    @Override
    public void warnv(final String format, final Object... params) {
        this.doLog(Level.WARN, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void warnv(final String format, final Object param1) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void warnv(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void warnv(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.WARN, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void warnv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.WARN)) {
            this.doLog(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void warnf(final String format, final Object... params) {
        this.doLogf(Level.WARN, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void warnf(final String format, final Object param1) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void warnf(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void warnf(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.WARN, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void warnf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.WARN)) {
            this.doLogf(Level.WARN, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void error(final Object message) {
        this.doLog(Level.ERROR, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void error(final Object message, final Throwable t) {
        this.doLog(Level.ERROR, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void error(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.ERROR, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void error(final Object message, final Object[] params) {
        this.doLog(Level.ERROR, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void error(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.ERROR, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void error(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.ERROR, loggerFqcn, message, params, t);
    }
    
    @Override
    public void errorv(final String format, final Object... params) {
        this.doLog(Level.ERROR, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void errorv(final String format, final Object param1) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void errorv(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void errorv(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.ERROR, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void errorv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLog(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void errorf(final String format, final Object... params) {
        this.doLogf(Level.ERROR, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void errorf(final String format, final Object param1) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void errorf(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void errorf(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.ERROR, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void errorf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.ERROR)) {
            this.doLogf(Level.ERROR, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void fatal(final Object message) {
        this.doLog(Level.FATAL, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void fatal(final Object message, final Throwable t) {
        this.doLog(Level.FATAL, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void fatal(final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(Level.FATAL, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void fatal(final Object message, final Object[] params) {
        this.doLog(Level.FATAL, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void fatal(final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.FATAL, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void fatal(final String loggerFqcn, final Object message, final Object[] params, final Throwable t) {
        this.doLog(Level.FATAL, loggerFqcn, message, params, t);
    }
    
    @Override
    public void fatalv(final String format, final Object... params) {
        this.doLog(Level.FATAL, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void fatalv(final String format, final Object param1) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void fatalv(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void fatalv(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object... params) {
        this.doLog(Level.FATAL, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void fatalv(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLog(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void fatalf(final String format, final Object... params) {
        this.doLogf(Level.FATAL, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void fatalf(final String format, final Object param1) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void fatalf(final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void fatalf(final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object... params) {
        this.doLogf(Level.FATAL, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void fatalf(final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(Level.FATAL)) {
            this.doLogf(Level.FATAL, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void log(final Level level, final Object message) {
        this.doLog(level, Logger.FQCN, message, null, null);
    }
    
    @Override
    public void log(final Level level, final Object message, final Throwable t) {
        this.doLog(level, Logger.FQCN, message, null, t);
    }
    
    @Override
    public void log(final Level level, final String loggerFqcn, final Object message, final Throwable t) {
        this.doLog(level, loggerFqcn, message, null, t);
    }
    
    @Deprecated
    public void log(final Level level, final Object message, final Object[] params) {
        this.doLog(level, Logger.FQCN, message, params, null);
    }
    
    @Deprecated
    public void log(final Level level, final Object message, final Object[] params, final Throwable t) {
        this.doLog(level, Logger.FQCN, message, params, t);
    }
    
    @Override
    public void log(final String loggerFqcn, final Level level, final Object message, final Object[] params, final Throwable t) {
        this.doLog(level, loggerFqcn, message, params, t);
    }
    
    @Override
    public void logv(final Level level, final String format, final Object... params) {
        this.doLog(level, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void logv(final Level level, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void logv(final Level level, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void logv(final Level level, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void logv(final Level level, final Throwable t, final String format, final Object... params) {
        this.doLog(level, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void logv(final Level level, final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void logv(final Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void logv(final Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLog(level, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void logv(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object... params) {
        this.doLog(level, loggerFqcn, format, params, t);
    }
    
    @Override
    public void logv(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLog(level, loggerFqcn, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void logv(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLog(level, loggerFqcn, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void logv(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLog(level, loggerFqcn, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void logf(final Level level, final String format, final Object... params) {
        this.doLogf(level, Logger.FQCN, format, params, null);
    }
    
    @Override
    public void logf(final Level level, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1 }, null);
        }
    }
    
    @Override
    public void logf(final Level level, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1, param2 }, null);
        }
    }
    
    @Override
    public void logf(final Level level, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1, param2, param3 }, null);
        }
    }
    
    @Override
    public void logf(final Level level, final Throwable t, final String format, final Object... params) {
        this.doLogf(level, Logger.FQCN, format, params, t);
    }
    
    @Override
    public void logf(final Level level, final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void logf(final Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void logf(final Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLogf(level, Logger.FQCN, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void logf(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1) {
        if (this.isEnabled(level)) {
            this.doLogf(level, loggerFqcn, format, new Object[] { param1 }, t);
        }
    }
    
    @Override
    public void logf(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1, final Object param2) {
        if (this.isEnabled(level)) {
            this.doLogf(level, loggerFqcn, format, new Object[] { param1, param2 }, t);
        }
    }
    
    @Override
    public void logf(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object param1, final Object param2, final Object param3) {
        if (this.isEnabled(level)) {
            this.doLogf(level, loggerFqcn, format, new Object[] { param1, param2, param3 }, t);
        }
    }
    
    @Override
    public void logf(final String loggerFqcn, final Level level, final Throwable t, final String format, final Object... params) {
        this.doLogf(level, loggerFqcn, format, params, t);
    }
    
    protected final Object writeReplace() {
        return new SerializedLogger(this.name);
    }
    
    public static Logger getLogger(final String name) {
        return LoggerProviders.PROVIDER.getLogger(name);
    }
    
    public static Logger getLogger(final String name, final String suffix) {
        return getLogger((name == null || name.length() == 0) ? suffix : (name + "." + suffix));
    }
    
    public static Logger getLogger(final Class<?> clazz) {
        return getLogger(clazz.getName());
    }
    
    public static Logger getLogger(final Class<?> clazz, final String suffix) {
        return getLogger(clazz.getName(), suffix);
    }
    
    public static <T> T getMessageLogger(final Class<T> type, final String category) {
        return getMessageLogger(type, category, LoggingLocale.getLocale());
    }
    
    public static <T> T getMessageLogger(final Class<T> type, final String category, final Locale locale) {
        if (System.getSecurityManager() == null) {
            return (T)doGetMessageLogger((Class<Object>)type, category, locale);
        }
        return AccessController.doPrivileged((PrivilegedAction<T>)new PrivilegedAction<T>() {
            @Override
            public T run() {
                return (T)Logger.doGetMessageLogger((Class<Object>)type, category, locale);
            }
        });
    }
    
    private static <T> T doGetMessageLogger(final Class<T> type, final String category, final Locale locale) {
        final String language = locale.getLanguage();
        final String country = locale.getCountry();
        final String variant = locale.getVariant();
        Class<? extends T> loggerClass = null;
        final ClassLoader classLoader = type.getClassLoader();
        final String typeName = type.getName();
        if (variant != null && variant.length() > 0) {
            try {
                loggerClass = Class.forName(join(typeName, "$logger", language, country, variant), true, classLoader).asSubclass(type);
            }
            catch (final ClassNotFoundException ex) {}
        }
        if (loggerClass == null && country != null && country.length() > 0) {
            try {
                loggerClass = Class.forName(join(typeName, "$logger", language, country, null), true, classLoader).asSubclass(type);
            }
            catch (final ClassNotFoundException ex2) {}
        }
        if (loggerClass == null && language != null && language.length() > 0) {
            try {
                loggerClass = Class.forName(join(typeName, "$logger", language, null, null), true, classLoader).asSubclass(type);
            }
            catch (final ClassNotFoundException ex3) {}
        }
        if (loggerClass == null) {
            try {
                loggerClass = Class.forName(join(typeName, "$logger", null, null, null), true, classLoader).asSubclass(type);
            }
            catch (final ClassNotFoundException e) {
                throw new IllegalArgumentException("Invalid logger " + type + " (implementation not found in " + classLoader);
            }
        }
        Constructor<? extends T> constructor;
        try {
            constructor = loggerClass.getConstructor(Logger.class);
        }
        catch (final NoSuchMethodException e2) {
            throw new IllegalArgumentException("Logger implementation " + loggerClass + " has no matching constructor");
        }
        try {
            return (T)constructor.newInstance(getLogger(category));
        }
        catch (final InstantiationException e3) {
            throw new IllegalArgumentException("Logger implementation " + loggerClass + " could not be instantiated", (Throwable)e3);
        }
        catch (final IllegalAccessException e4) {
            throw new IllegalArgumentException("Logger implementation " + loggerClass + " could not be instantiated", (Throwable)e4);
        }
        catch (final InvocationTargetException e5) {
            throw new IllegalArgumentException("Logger implementation " + loggerClass + " could not be instantiated", e5.getCause());
        }
    }
    
    private static String join(final String interfaceName, final String a, final String b, final String c, final String d) {
        final StringBuilder build = new StringBuilder();
        build.append(interfaceName).append('_').append(a);
        if (b != null && b.length() > 0) {
            build.append('_');
            build.append(b);
        }
        if (c != null && c.length() > 0) {
            build.append('_');
            build.append(c);
        }
        if (d != null && d.length() > 0) {
            build.append('_');
            build.append(d);
        }
        return build.toString();
    }
    
    static {
        FQCN = Logger.class.getName();
    }
    
    public enum Level
    {
        FATAL, 
        ERROR, 
        WARN, 
        INFO, 
        DEBUG, 
        TRACE;
    }
}
