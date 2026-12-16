// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.logging;

import java.util.Objects;
import clib.net.byteflux.libby.logging.adapters.LogAdapter;

public class Logger
{
    private final LogAdapter adapter;
    private LogLevel level;
    
    public Logger(final LogAdapter adapter) {
        this.level = LogLevel.INFO;
        this.adapter = Objects.requireNonNull(adapter, "adapter");
    }
    
    public LogLevel getLevel() {
        return this.level;
    }
    
    public void setLevel(final LogLevel level) {
        this.level = Objects.requireNonNull(level, "level");
    }
    
    private boolean canLog(final LogLevel level) {
        return Objects.requireNonNull(level, "level").compareTo(this.level) >= 0;
    }
    
    public void log(final LogLevel level, final String message) {
        if (this.canLog(level)) {
            this.adapter.log(level, message);
        }
    }
    
    public void log(final LogLevel level, final String message, final Throwable throwable) {
        if (this.canLog(level)) {
            this.adapter.log(level, message, throwable);
        }
    }
    
    public void debug(final String message) {
        this.log(LogLevel.DEBUG, message);
    }
    
    public void debug(final String message, final Throwable throwable) {
        this.log(LogLevel.DEBUG, message, throwable);
    }
    
    public void info(final String message) {
        this.log(LogLevel.INFO, message);
    }
    
    public void info(final String message, final Throwable throwable) {
        this.log(LogLevel.INFO, message, throwable);
    }
    
    public void warn(final String message) {
        this.log(LogLevel.WARN, message);
    }
    
    public void warn(final String message, final Throwable throwable) {
        this.log(LogLevel.WARN, message, throwable);
    }
    
    public void error(final String message) {
        this.log(LogLevel.ERROR, message);
    }
    
    public void error(final String message, final Throwable throwable) {
        this.log(LogLevel.ERROR, message, throwable);
    }
}
