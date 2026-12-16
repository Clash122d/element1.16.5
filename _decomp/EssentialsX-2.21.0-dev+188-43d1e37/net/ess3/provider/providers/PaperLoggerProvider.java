// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.ess3.provider.LoggerProvider;

public class PaperLoggerProvider extends LoggerProvider
{
    private final ComponentLogger logger;
    
    public PaperLoggerProvider(final Plugin plugin) {
        super(plugin);
        this.logger = plugin.getComponentLogger();
    }
    
    @Override
    protected void doTheLog(final Level level, final String message, final Throwable throwable) {
        if (message == null) {
            return;
        }
        final Component component = (Component)LegacyComponentSerializer.legacySection().deserialize(message);
        if (level == Level.SEVERE) {
            this.logger.error(component, throwable);
        }
        else if (level == Level.WARNING) {
            this.logger.warn(component, throwable);
        }
        else if (level == Level.INFO) {
            this.logger.info(component, throwable);
        }
        else {
            if (level != Level.FINE) {
                throw new IllegalArgumentException("Unknown level: " + level);
            }
            this.logger.trace(component, throwable);
        }
    }
    
    @Override
    protected void doTheLog(final Level level, final String message) {
        if (message == null) {
            return;
        }
        final Component component = (Component)LegacyComponentSerializer.legacySection().deserialize(message);
        if (level == Level.SEVERE) {
            this.logger.error(component);
        }
        else if (level == Level.WARNING) {
            this.logger.warn(component);
        }
        else if (level == Level.INFO) {
            this.logger.info(component);
        }
        else {
            if (level != Level.FINE) {
                throw new IllegalArgumentException("Unknown level: " + level);
            }
            this.logger.trace(component);
        }
    }
}
