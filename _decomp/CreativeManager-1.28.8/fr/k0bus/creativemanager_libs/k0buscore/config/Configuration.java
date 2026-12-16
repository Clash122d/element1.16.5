// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.config;

import java.util.Iterator;
import java.io.Reader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.apache.commons.lang.Validate;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.InvalidConfigurationException;
import java.util.logging.Level;
import java.io.IOException;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import org.bukkit.plugin.java.JavaPlugin;

public class Configuration
{
    JavaPlugin plugin;
    File file;
    FileConfiguration configuration;
    String filename;
    
    public Configuration(final String filename, final JavaPlugin instance) {
        this.plugin = instance;
        this.filename = filename;
        this.file = new File(instance.getDataFolder(), filename);
        this.loadConfig();
    }
    
    public Configuration(final String filename, final JavaPlugin instance, final String dirName) {
        this.plugin = instance;
        this.filename = filename;
        final File dir = new File(this.plugin.getDataFolder(), dirName);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        if (dir.isDirectory()) {
            this.file = new File(dir, filename);
        }
        else {
            this.file = new File(dir.getParentFile(), filename);
        }
        this.loadConfig();
    }
    
    public void loadConfig() {
        if (!this.file.exists()) {
            if (this.plugin.getResource(this.filename) != null) {
                this.plugin.saveResource(this.filename, false);
            }
            else {
                this.file.getParentFile().mkdirs();
                try {
                    this.file.createNewFile();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
        }
        if (this.file.exists()) {
            try {
                this.configuration = (FileConfiguration)loadConfiguration(this.file);
            }
            catch (final InvalidConfigurationException e2) {
                this.plugin.getLogger().log(Level.SEVERE, this.filename + " can't be loaded ! Check file syntax first !");
                this.plugin.getLogger().log(Level.SEVERE, e2.getMessage());
                final File renamed = new File(this.file.getParentFile(), this.filename + ".old");
                if (renamed.exists()) {
                    renamed.delete();
                }
                this.file.renameTo(renamed);
                this.loadConfig();
            }
            catch (final IOException ex) {
                this.plugin.getLogger().log(Level.SEVERE, "Can't read file " + this.filename);
                this.configuration = (FileConfiguration)new YamlConfiguration();
            }
        }
        else {
            this.configuration = (FileConfiguration)new YamlConfiguration();
        }
    }
    
    private static YamlConfiguration loadConfiguration(final File file) throws IOException, InvalidConfigurationException {
        Validate.notNull((Object)file, "File cannot be null");
        final YamlConfiguration config = new YamlConfiguration();
        try {
            config.load(file);
        }
        catch (final IOException | InvalidConfigurationException ex) {
            ex.printStackTrace();
        }
        return config;
    }
    
    public void save() {
        try {
            this.configuration.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public String getString(final String path) {
        return this.configuration.getString(path);
    }
    
    public boolean getBoolean(final String path) {
        return this.configuration.getBoolean(path);
    }
    
    public int getInt(final String path) {
        return this.configuration.getInt(path);
    }
    
    public double getDouble(final String path) {
        return this.configuration.getDouble(path);
    }
    
    public ConfigurationSection getConfigurationSection(final String path) {
        return this.configuration.getConfigurationSection(path);
    }
    
    public boolean contains(final String path) {
        return this.configuration.contains(path);
    }
    
    public boolean isString(final String path) {
        return this.configuration.isString(path);
    }
    
    public Set<String> getKeys(final boolean deep) {
        return this.configuration.getKeys(deep);
    }
    
    public Set<String> getKeysFromPath(final String path, final boolean deep) {
        return this.configuration.getConfigurationSection(path).getKeys(deep);
    }
    
    public List<String> getStringList(final String path) {
        return this.configuration.getStringList(path);
    }
    
    public List<?> getList(final String path) {
        return this.configuration.getList(path);
    }
    
    public File getFile() {
        return this.file;
    }
    
    public void set(final String path, final Object o) {
        this.configuration.set(path, o);
        try {
            this.configuration.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void updateConfig(final String cfg, final JavaPlugin plugin) {
        final File file = new File(plugin.getDataFolder(), cfg);
        file.getParentFile().mkdirs();
        if (!file.exists()) {
            plugin.saveResource(cfg, false);
        }
        final FileConfiguration default_conf = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(plugin.getResource(cfg)));
        FileConfiguration conf = null;
        try {
            conf = (FileConfiguration)loadConfiguration(file);
        }
        catch (final InvalidConfigurationException e) {
            plugin.getLogger().log(Level.SEVERE, cfg + " can't be loaded ! Check file syntax first !");
            plugin.getLogger().log(Level.SEVERE, e.getMessage());
            final File renamed = new File(file.getParentFile(), cfg + ".old");
            if (renamed.exists()) {
                renamed.delete();
            }
            file.renameTo(renamed);
            return;
        }
        catch (final IOException ex) {
            plugin.getLogger().log(Level.SEVERE, "Can't read file " + cfg);
        }
        for (final String path : default_conf.getKeys(true)) {
            if (!conf.contains(path) || conf.get(path).getClass().getName() != default_conf.get(path).getClass().getName()) {
                plugin.getLogger().log(Level.WARNING, path + " added to " + cfg);
                conf.set(path, default_conf.get(path));
            }
        }
        for (final String path : conf.getKeys(true)) {
            final Object confOption = conf.get(path);
            final Object confOptionDefault = default_conf.get(path);
            if (confOption != null && confOptionDefault != null && (!default_conf.contains(path) || !confOption.getClass().getName().equals(confOptionDefault.getClass().getName()))) {
                plugin.getLogger().log(Level.WARNING, path + " removed to " + cfg);
                conf.set(path, (Object)null);
            }
        }
        try {
            conf.save(file);
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    public FileConfiguration getConfiguration() {
        return this.configuration;
    }
}
