// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log;

import java.util.regex.Matcher;
import java.io.PrintStream;

public class ConsoleLogger implements Logger
{
    private final String name;
    private final PrintStream err;
    private final PrintStream log;
    private final boolean logDebugLvl;
    
    public ConsoleLogger(final String name, final PrintStream log, final PrintStream err, final boolean logDebugLvl) {
        this.name = name;
        this.log = log;
        this.err = err;
        this.logDebugLvl = logDebugLvl;
    }
    
    ConsoleLogger(final String name, final boolean logDebugLvl) {
        this(name, System.out, System.err, logDebugLvl);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    final String format(final String from, final Object... arguments) {
        if (from != null) {
            String computed = from;
            for (final Object argument : arguments) {
                computed = computed.replaceFirst("\\{\\}", Matcher.quoteReplacement(String.valueOf(argument)));
            }
            return computed;
        }
        return null;
    }
    
    @Override
    public boolean isTraceEnabled() {
        return this.logDebugLvl;
    }
    
    @Override
    public synchronized void trace(final String msg) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), msg);
    }
    
    @Override
    public synchronized void trace(final String format, final Object... arguments) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
    }
    
    @Override
    public synchronized void trace(final String msg, final Throwable t) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[TRACE] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
        t.printStackTrace(this.log);
    }
    
    @Override
    public boolean isDebugEnabled() {
        return this.logDebugLvl;
    }
    
    @Override
    public synchronized void debug(final String msg) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), msg);
    }
    
    @Override
    public synchronized void debug(final String format, final Object... arguments) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
    }
    
    @Override
    public synchronized void debug(final String msg, final Throwable t) {
        if (!this.logDebugLvl) {
            return;
        }
        this.log.format("[DEBUG] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
        t.printStackTrace(this.log);
    }
    
    @Override
    public boolean isInfoEnabled() {
        return true;
    }
    
    @Override
    public synchronized void info(final String msg) {
        this.log.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), msg);
    }
    
    @Override
    public synchronized void info(final String format, final Object... arguments) {
        this.log.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
    }
    
    @Override
    public synchronized void info(final String msg, final Throwable t) {
        this.log.format("[ INFO] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
        t.printStackTrace(this.log);
    }
    
    @Override
    public boolean isWarnEnabled() {
        return true;
    }
    
    @Override
    public synchronized void warn(final String msg) {
        this.err.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), msg);
    }
    
    @Override
    public synchronized void warn(final String format, final Object... arguments) {
        this.err.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
    }
    
    @Override
    public synchronized void warn(final String msg, final Throwable t) {
        this.err.format("[ WARN] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
        t.printStackTrace(this.err);
    }
    
    @Override
    public boolean isErrorEnabled() {
        return true;
    }
    
    @Override
    public synchronized void error(final String msg) {
        this.err.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), msg);
    }
    
    @Override
    public synchronized void error(final String format, final Object... arguments) {
        this.err.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), this.format(format, arguments));
    }
    
    @Override
    public synchronized void error(final String msg, final Throwable t) {
        this.err.format("[ERROR] (%s) %s - %s\n", Thread.currentThread().getName(), msg, t);
        t.printStackTrace(this.err);
    }
}
