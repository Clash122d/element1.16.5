// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.log;

import java.util.logging.Level;
import java.util.logging.Logger;

public class JavaLoggerImpl implements SRPlatformLogger
{
    final SRConsole console;
    final Logger logger;
    
    @Override
    public void log(final SRLogLevel level, final String message) {
        switch (level) {
            case INFO: {
                this.console.sendMessage(message);
                break;
            }
            case WARNING: {
                this.logger.warning(message);
                break;
            }
            case SEVERE: {
                this.logger.severe(message);
                break;
            }
        }
    }
    
    @Override
    public void log(final SRLogLevel level, final String message, final Throwable throwable) {
        switch (level) {
            case INFO: {
                this.logger.log(Level.INFO, message, throwable);
                break;
            }
            case WARNING: {
                this.logger.log(Level.WARNING, message, throwable);
                break;
            }
            case SEVERE: {
                this.logger.log(Level.SEVERE, message, throwable);
                break;
            }
        }
    }
    
    public JavaLoggerImpl(final SRConsole console, final Logger logger) {
        this.console = console;
        this.logger = logger;
    }
}
