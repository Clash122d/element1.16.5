// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.ess3.provider.LoggerProvider;

public class BaseLoggerProvider extends LoggerProvider
{
    private final Logger logger;
    
    public BaseLoggerProvider(final Plugin plugin, final Logger logger) {
        super(plugin);
        this.logger = logger;
    }
    
    @Override
    protected void doTheLog(final Level level, final String message, final Throwable throwable) {
        this.logger.log(level, message, throwable);
    }
    
    @Override
    protected void doTheLog(final Level level, final String message) {
        this.logger.log(level, message);
    }
}
