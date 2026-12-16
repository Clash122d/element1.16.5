// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.conversion;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public abstract class CurrencyConverter
{
    protected final RosePlugin rosePlugin;
    protected final Plugin plugin;
    
    public CurrencyConverter(final RosePlugin rosePlugin, final String pluginName) {
        this.rosePlugin = rosePlugin;
        this.plugin = Bukkit.getPluginManager().getPlugin(pluginName);
    }
    
    public boolean canConvert() {
        return this.plugin != null && this.plugin.isEnabled();
    }
    
    public abstract void convert();
}
