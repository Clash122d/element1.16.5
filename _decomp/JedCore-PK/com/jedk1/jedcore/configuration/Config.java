// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.configuration;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import com.jedk1.jedcore.JedCore;
import org.bukkit.configuration.file.FileConfiguration;

public class Config
{
    public FileConfiguration config;
    JedCore plugin;
    private File file;
    
    public Config(final File file) {
        this.plugin = JedCore.plugin;
        this.file = new File(String.valueOf(this.plugin.getDataFolder()) + File.separator + String.valueOf(file));
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
        this.reloadConfig();
    }
    
    public void createConfig() {
        if (!this.file.getParentFile().exists()) {
            try {
                this.file.getParentFile().mkdir();
                this.plugin.getLogger().info("Generating new directory for " + this.file.getName());
            }
            catch (final Exception e) {
                this.plugin.getLogger().info("Failed to generate directory!");
                e.printStackTrace();
            }
        }
        if (!this.file.exists()) {
            try {
                this.file.createNewFile();
                this.plugin.getLogger().info("Generating new " + this.file.getName());
            }
            catch (final Exception e) {
                this.plugin.getLogger().info("Failed to generate " + this.file.getName());
                e.printStackTrace();
            }
        }
    }
    
    public FileConfiguration getConfig() {
        return this.config;
    }
    
    public void reloadConfig() {
        this.createConfig();
        try {
            this.config.load(this.file);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void saveConfig() {
        try {
            this.config.options().copyDefaults(true);
            this.config.save(this.file);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
