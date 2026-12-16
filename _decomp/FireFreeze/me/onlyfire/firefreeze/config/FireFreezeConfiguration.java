// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.config;

import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import java.io.OutputStream;
import java.io.InputStream;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import me.onlyfire.firefreeze.Firefreeze;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;

public class FireFreezeConfiguration
{
    private File file;
    private FileConfiguration config;
    private String name;
    private Firefreeze plugin;
    
    public FireFreezeConfiguration(final String name) {
        this.plugin = Firefreeze.getInstance();
        this.name = name;
        this.file = new File(this.plugin.getDataFolder(), File.separator + name);
        this.saveDefaultConfig();
    }
    
    public void saveDefaultConfig() {
        if (!this.plugin.getDataFolder().exists()) {
            this.plugin.getDataFolder().mkdirs();
        }
        if (!this.file.exists()) {
            try {
                this.file.createNewFile();
                final InputStream is = this.plugin.getResource(this.name);
                final OutputStream os = new FileOutputStream(this.file);
                ByteStreams.copy(is, os);
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
    
    public void reloadConfig() {
        this.config = (FileConfiguration)YamlConfiguration.loadConfiguration(this.file);
    }
    
    public void saveConfig() {
        try {
            this.config.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void set(final String path, final Object value) {
        this.config.set(path, value);
    }
    
    public String getString(final String path) {
        return this.config.getString(path);
    }
    
    public boolean getBoolean(final String path) {
        return this.config.getBoolean(path);
    }
    
    public double getDouble(final String path) {
        return this.config.getDouble(path);
    }
    
    public int getInt(final String path) {
        return this.config.getInt(path);
    }
    
    public List<String> getStringList(final String path) {
        return this.config.getStringList(path);
    }
    
    public ConfigurationSection getSection(final String path) {
        return this.config.getConfigurationSection(path);
    }
}
