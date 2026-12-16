// 
// Decompiled by Procyon v0.6.0
// 

package com.feildmaster.lib.configuration;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class PluginWrapper extends JavaPlugin
{
    private EnhancedConfiguration config;
    
    public EnhancedConfiguration getConfig() {
        if (this.config == null) {
            this.config = new EnhancedConfiguration((Plugin)this);
        }
        return this.config;
    }
    
    public void reloadConfig() {
        this.getConfig().load();
    }
    
    public void saveConfig() {
        this.getConfig().save();
    }
    
    public void saveDefaultConfig() {
        this.getConfig().saveDefaults();
    }
}
