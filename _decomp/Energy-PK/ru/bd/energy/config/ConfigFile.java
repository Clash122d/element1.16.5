// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.config;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import ru.bd.energy.Energy;

public class ConfigFile
{
    private final Energy plugin;
    private final File file;
    public FileConfiguration config;
    
    public ConfigFile(final String name) {
        this(new File(name + ".yml"));
    }
    
    public ConfigFile(final File file) {
        this.plugin = Energy.plugin;
        this.file = new File(String.valueOf(this.plugin.getDataFolder()) + File.separator + String.valueOf(file));
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(file);
        this.reloadConfig();
    }
    
    public void createConfig() {
        if (!this.file.getParentFile().exists()) {
            try {
                this.file.getParentFile().mkdir();
                this.plugin.getLogger().info("Generating new directory for " + this.file.getName());
            }
            catch (final Exception e) {
                this.plugin.getLogger().info("Failed to generate directory");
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
            this.plugin.getLogger().info("Loading configuration");
        }
        catch (final Exception e) {
            this.plugin.getLogger().info("Failed to reload " + this.file.getName());
            e.printStackTrace();
        }
    }
    
    public void saveConfig() {
        try {
            this.config.options().copyDefaults(true);
            this.config.save(this.file);
            this.plugin.getLogger().info("Successfully saved configuration");
        }
        catch (final Exception e) {
            this.plugin.getLogger().info("Failed to save configuration");
            e.printStackTrace();
        }
    }
}
