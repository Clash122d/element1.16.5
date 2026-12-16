// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.logger;

import net.skinsrestorer.shared.log.SRLogLevel;
import org.slf4j.Logger;
import net.skinsrestorer.shared.log.SRPlatformLogger;

public class Slf4jLoggerImpl implements SRPlatformLogger
{
    final Logger logger;
    
    @Override
    public void log(final SRLogLevel level, final String message) {
        switch (level) {
            case INFO: {
                this.logger.info(message);
                break;
            }
            case WARNING: {
                this.logger.warn(message);
                break;
            }
            case SEVERE: {
                this.logger.error(message);
                break;
            }
        }
    }
    
    @Override
    public void log(final SRLogLevel level, final String message, final Throwable throwable) {
        switch (level) {
            case INFO: {
                this.logger.info(message, throwable);
                break;
            }
            case WARNING: {
                this.logger.warn(message, throwable);
                break;
            }
            case SEVERE: {
                this.logger.error(message, throwable);
                break;
            }
        }
    }
    
    public Slf4jLoggerImpl(final Logger logger) {
        this.logger = logger;
    }
}
