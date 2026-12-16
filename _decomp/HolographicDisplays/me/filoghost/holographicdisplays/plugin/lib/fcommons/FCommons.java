// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import org.bukkit.plugin.Plugin;

public class FCommons
{
    private static Plugin pluginInstance;
    
    public static void setPluginInstance(final Plugin pluginInstance) {
        FCommons.pluginInstance = pluginInstance;
    }
    
    public static Plugin getPluginInstance() {
        if (FCommons.pluginInstance == null) {
            throw new IllegalStateException("no plugin instance has been set");
        }
        return FCommons.pluginInstance;
    }
}
