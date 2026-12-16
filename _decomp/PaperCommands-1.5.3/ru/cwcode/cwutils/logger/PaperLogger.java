// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.logger;

import org.bukkit.plugin.java.JavaPlugin;

public class PaperLogger implements Logger
{
    private final java.util.logging.Logger logger;
    
    public PaperLogger(final JavaPlugin plugin) {
        this.logger = plugin.getLogger();
    }
    
    @Override
    public void info(final String message) {
        this.logger.info(message);
    }
    
    @Override
    public void warn(final String message) {
        this.logger.warning(message);
    }
    
    @Override
    public void error(final String message) {
        this.warn(message);
    }
}
