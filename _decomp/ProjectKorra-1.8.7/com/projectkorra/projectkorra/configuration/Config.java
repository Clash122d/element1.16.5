// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.configuration;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import com.projectkorra.projectkorra.ProjectKorra;

public class Config
{
    private final ProjectKorra plugin;
    private final File file;
    private final FileConfiguration config;
    
    public Config(final File file) {
        this.plugin = ProjectKorra.plugin;
        this.file = new File(String.valueOf(this.plugin.getDataFolder()) + File.separator + String.valueOf(file));
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
        this.reload();
    }
    
    public void create() {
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
    
    public FileConfiguration get() {
        return this.config;
    }
    
    public void reload() {
        this.create();
        try {
            this.config.load(this.file);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void save() {
        try {
            this.config.options().copyDefaults(true);
            this.config.save(this.file);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
