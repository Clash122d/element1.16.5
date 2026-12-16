// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;

public class ConfigurationYAML
{
    public File yamlFile;
    private FileConfiguration config;
    
    public ConfigurationYAML(final String path) {
        this(new File(path));
    }
    
    public ConfigurationYAML(final File file) {
        this.yamlFile = file;
        this.loadConfig();
        file.setWritable(true);
        file.setReadable(true);
    }
    
    public FileConfiguration getConfig() {
        return this.config;
    }
    
    public boolean saveConfig() {
        try {
            this.config.save(this.yamlFile);
            return true;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean loadConfig() {
        this.clearConfig();
        try {
            this.config.load(this.yamlFile);
            return true;
        }
        catch (final Exception ignored) {
            return false;
        }
    }
    
    public void clearConfig() {
        this.config = (FileConfiguration)new YamlConfiguration();
    }
}
