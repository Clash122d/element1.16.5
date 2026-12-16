// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import java.util.logging.LogRecord;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginLogger;

public abstract class LoggerProvider extends PluginLogger
{
    public LoggerProvider(final Plugin plugin) {
        super(plugin);
    }
    
    protected abstract void doTheLog(final Level level, final String message, final Throwable throwable);
    
    protected abstract void doTheLog(final Level level, final String message);
    
    public void log(final Level level, final String msg) {
        this.doTheLog(level, msg);
    }
    
    public void log(final Level level, final String msg, final Throwable thrown) {
        this.doTheLog(level, msg, thrown);
    }
    
    public void log(final LogRecord logRecord) {
        this.doTheLog(logRecord.getLevel(), logRecord.getMessage(), logRecord.getThrown());
    }
    
    public void warning(final String message) {
        this.doTheLog(Level.WARNING, message);
    }
    
    public void info(final String message) {
        this.doTheLog(Level.INFO, message);
    }
    
    public void severe(final String message) {
        this.doTheLog(Level.SEVERE, message);
    }
}
