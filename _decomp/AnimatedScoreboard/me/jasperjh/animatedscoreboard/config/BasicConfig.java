// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.config;

import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import java.io.IOException;
import java.io.File;
import org.bukkit.configuration.file.YamlConfiguration;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public abstract class BasicConfig
{
    protected final AnimatedScoreboard plugin;
    protected final String directoryName;
    protected final String fileName;
    protected YamlConfiguration configuration;
    
    public BasicConfig(final AnimatedScoreboard plugin, final String fileName) {
        this(plugin, null, fileName);
    }
    
    public BasicConfig(final AnimatedScoreboard plugin, final String directoryName, final String fileName) {
        this.plugin = plugin;
        this.directoryName = directoryName;
        this.fileName = (fileName.endsWith(".yml") ? fileName : fileName.concat(".yml"));
        this.load();
    }
    
    public void load() {
        File directory = this.plugin.getDataFolder();
        if (this.directoryName != null && !this.directoryName.isEmpty()) {
            directory = new File(this.plugin.getDataFolder() + File.separator + this.directoryName);
        }
        if (!directory.exists()) {
            directory.mkdirs();
        }
        final File configFile = new File(directory, this.fileName);
        final boolean exists = configFile.exists();
        if (!exists) {
            try {
                configFile.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        this.loadFile(configFile, !exists);
        this.loadConfig(this.configuration = YamlConfiguration.loadConfiguration(configFile), !exists);
    }
    
    public void saveConfig() {
        File directory = this.plugin.getDataFolder();
        if (this.directoryName != null && !this.directoryName.isEmpty()) {
            directory = new File(this.plugin.getDataFolder() + File.separator + this.directoryName);
        }
        if (!directory.exists()) {
            directory.mkdirs();
        }
        final File configFile = new File(directory, this.fileName);
        try {
            if (!configFile.exists()) {
                configFile.createNewFile();
            }
            this.configuration.save(configFile);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public String getFileNameWithoutExtension() {
        final int index = this.fileName.lastIndexOf(46);
        if (index == -1) {
            return this.fileName;
        }
        return this.fileName.substring(0, index);
    }
    
    public void reloadConfig() {
        this.load();
    }
    
    public abstract void loadFile(final File p0, final boolean p1);
    
    public abstract void loadConfig(final YamlConfiguration p0, final boolean p1);
    
    public void set(final String path, final Object value) {
        this.configuration.set(path, value);
        this.saveConfig();
    }
    
    public boolean contains(final String path) {
        return this.configuration.contains(path);
    }
    
    public boolean isList(final String path) {
        return this.configuration.isList(path);
    }
    
    public int getInt(final String path) {
        return this.configuration.getInt(path);
    }
    
    public int getInt(final String path, final int defaultValue) {
        return this.configuration.getInt(path, defaultValue);
    }
    
    public String getString(final String path) {
        return this.configuration.getString(path);
    }
    
    public String getString(final String path, final String defaultValue) {
        return this.configuration.getString(path, defaultValue);
    }
    
    public boolean getBoolean(final String path) {
        return this.configuration.getBoolean(path);
    }
    
    public boolean getBoolean(final String path, final boolean defaultValue) {
        return this.configuration.getBoolean(path, defaultValue);
    }
    
    public Object get(final String path) {
        return this.configuration.get(path);
    }
    
    public Object get(final String path, final Object defaultValue) {
        return this.configuration.get(path, defaultValue);
    }
    
    public List<String> getStringList(final String path) {
        return this.configuration.getStringList(path);
    }
    
    public boolean isConfigurationSection(final String path) {
        return this.configuration.isConfigurationSection(path);
    }
    
    public ConfigurationSection getConfigurationSection(final String path) {
        return this.configuration.getConfigurationSection(path);
    }
    
    public ConfigurationSection createSection(final String path) {
        return this.configuration.createSection(path);
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
    
    public String getDirectoryName() {
        return this.directoryName;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public YamlConfiguration getConfiguration() {
        return this.configuration;
    }
}
