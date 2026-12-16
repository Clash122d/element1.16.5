// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee;

import java.util.logging.Level;
import com.sekwah.advancedportals.core.util.InfoLogger;

public class BungeeInfoLogger extends InfoLogger
{
    private final AdvancedPortalsBungeePlugin plugin;
    
    public BungeeInfoLogger(final AdvancedPortalsBungeePlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void warning(final String s) {
        this.plugin.getLogger().warning(s);
    }
    
    @Override
    public void info(final String s) {
        this.plugin.getLogger().info(s);
    }
    
    @Override
    public void error(final Exception e) {
        this.plugin.getLogger().log(Level.SEVERE, e.getMessage(), e);
    }
}
