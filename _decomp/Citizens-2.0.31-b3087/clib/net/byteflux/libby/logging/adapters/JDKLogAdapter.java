// 
// Decompiled by Procyon v0.6.0
// 

package clib.net.byteflux.libby.logging.adapters;

import java.util.logging.Level;
import clib.net.byteflux.libby.logging.LogLevel;
import java.util.Objects;
import java.util.logging.Logger;

public class JDKLogAdapter implements LogAdapter
{
    private final Logger logger;
    
    public JDKLogAdapter(final Logger logger) {
        this.logger = Objects.requireNonNull(logger, "logger");
    }
    
    @Override
    public void log(final LogLevel level, final String message) {
        switch (Objects.requireNonNull(level, "level")) {
            case DEBUG: {
                this.logger.log(Level.FINE, message);
                break;
            }
            case INFO: {
                this.logger.log(Level.INFO, message);
                break;
            }
            case WARN: {
                this.logger.log(Level.WARNING, message);
                break;
            }
            case ERROR: {
                this.logger.log(Level.SEVERE, message);
                break;
            }
        }
    }
    
    @Override
    public void log(final LogLevel level, final String message, final Throwable throwable) {
        switch (Objects.requireNonNull(level, "level")) {
            case DEBUG: {
                this.logger.log(Level.FINE, message, throwable);
                break;
            }
            case INFO: {
                this.logger.log(Level.INFO, message, throwable);
                break;
            }
            case WARN: {
                this.logger.log(Level.WARNING, message, throwable);
                break;
            }
            case ERROR: {
                this.logger.log(Level.SEVERE, message, throwable);
                break;
            }
        }
    }
}
