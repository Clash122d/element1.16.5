// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.log;

public class SRLogger
{
    private final SRPlatformLogger logger;
    private final boolean color;
    private boolean debug;
    
    public void debug(final String message) {
        this.debug(SRLogLevel.INFO, message);
    }
    
    public void debug(final String message, final Throwable thrown) {
        this.debug(SRLogLevel.WARNING, message, thrown);
    }
    
    public void debug(final Throwable thrown) {
        this.debug(SRLogLevel.WARNING, "Received error", thrown);
    }
    
    public void debug(final SRLogLevel level, final String message) {
        if (!this.debug) {
            return;
        }
        this.log(level, message);
    }
    
    public void debug(final SRLogLevel level, final String message, final Throwable thrown) {
        if (!this.debug) {
            return;
        }
        this.log(level, message, thrown);
    }
    
    public void info(final String message) {
        this.log(SRLogLevel.INFO, message);
    }
    
    public void info(final String message, final Throwable thrown) {
        this.log(SRLogLevel.INFO, message, thrown);
    }
    
    public void warning(final String message) {
        this.log(SRLogLevel.WARNING, message);
    }
    
    public void warning(final String message, final Throwable thrown) {
        this.log(SRLogLevel.WARNING, message, thrown);
    }
    
    public void severe(final String message) {
        this.log(SRLogLevel.SEVERE, message);
    }
    
    public void severe(final String message, final Throwable thrown) {
        this.log(SRLogLevel.SEVERE, message, thrown);
    }
    
    private void log(final SRLogLevel level, final String message) {
        this.logger.log(level, this.formatMessage(message));
    }
    
    private void log(final SRLogLevel level, final String message, final Throwable thrown) {
        this.logger.log(level, this.formatMessage(message), thrown);
    }
    
    private String formatMessage(String message) {
        message = (this.color ? ("§e[§2SkinsRestorer§e] §r" + (Object)message) : message);
        message = (Object)message + "§r";
        message = ANSIConverter.convertToAnsi(message);
        return message;
    }
    
    public SRLogger(final SRPlatformLogger logger, final boolean color) {
        this.debug = false;
        this.logger = logger;
        this.color = color;
    }
    
    public void setDebug(final boolean debug) {
        this.debug = debug;
    }
}
