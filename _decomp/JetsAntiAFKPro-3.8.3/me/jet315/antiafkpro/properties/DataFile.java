// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.properties;

import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import me.jet315.antiafkpro.JetsAntiAFKPro;

public abstract class DataFile
{
    protected JetsAntiAFKPro instance;
    private File file;
    private FileConfiguration config;
    private String configName;
    
    public DataFile(final String configName, final JetsAntiAFKPro instance) {
        this.instance = instance;
        this.createFile(this.configName = configName);
        this.loadYml(configName);
    }
    
    private void createFile(final String s) {
        try {
            if (!this.instance.getDataFolder().exists()) {
                this.instance.getDataFolder().mkdirs();
            }
            this.file = new File(this.instance.getDataFolder(), s);
            if (!this.file.exists()) {
                this.instance.getLogger().info(s + " not found, creating!");
                this.instance.saveResource(s, false);
            }
            else {
                this.instance.getLogger().info(s + " found, loading!");
            }
        }
        catch (final Exception ex) {
            Bukkit.getLogger().log(Level.INFO, s + " failed to load..");
            ex.printStackTrace();
        }
    }
    
    private void loadYml(final String child) {
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(new File(this.instance.getDataFolder(), child));
    }
    
    public abstract void enable();
    
    public File getFile() {
        return this.file;
    }
    
    public FileConfiguration getConfig() {
        return this.config;
    }
    
    public void saveFile() {
        try {
            this.config.save(this.file);
        }
        catch (final IOException obj) {
            Bukkit.getLogger().log(Level.INFO, String.valueOf(obj));
        }
    }
    
    protected void reload() {
        this.loadYml(this.configName);
    }
}
