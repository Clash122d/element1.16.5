// 
// Decompiled by Procyon v0.6.0
// 

package com.feildmaster.lib.configuration;

import org.bukkit.configuration.MemoryConfigurationOptions;
import org.bukkit.configuration.file.YamlConfigurationOptions;
import org.bukkit.configuration.ConfigurationOptions;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.MemoryConfiguration;
import java.util.Collection;
import org.bukkit.configuration.Configuration;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import java.io.File;
import java.util.regex.Pattern;
import org.bukkit.configuration.file.YamlConfiguration;

public class EnhancedConfiguration extends YamlConfiguration
{
    private final Pattern pattern;
    private final File file;
    private final Plugin plugin;
    private Exception exception;
    private Map<String, Object> cache;
    private boolean modified;
    private long last_modified;
    
    public EnhancedConfiguration(final Plugin plugin) {
        this("config.yml", plugin);
    }
    
    public EnhancedConfiguration(final String file, final Plugin plugin) {
        this(new File(plugin.getDataFolder(), file), plugin);
    }
    
    public EnhancedConfiguration(final File file) {
        this(file, null);
    }
    
    public EnhancedConfiguration(final File file, final Plugin plugin) {
        this.pattern = Pattern.compile("\n");
        this.cache = new HashMap<String, Object>();
        this.modified = false;
        this.last_modified = -1L;
        this.file = file;
        this.plugin = plugin;
        this.options = (MemoryConfigurationOptions)new EnhancedConfigurationOptions(this);
        this.load();
    }
    
    public final boolean load() {
        if (this.last_modified != -1L && !this.isFileModified()) {
            return true;
        }
        try {
            this.load(this.file);
            this.clearCache();
            this.last_modified = this.file.lastModified();
            return true;
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public final boolean save() {
        try {
            this.save(this.file);
            this.modified = false;
            return true;
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public Exception getLastException() {
        return this.exception;
    }
    
    public boolean loadDefaults() {
        try {
            return this.loadDefaults(this.file.getName());
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public boolean loadDefaults(final String filename) {
        try {
            return this.loadDefaults(this.plugin.getResource(filename));
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public boolean loadDefaults(final InputStream filestream) {
        try {
            this.setDefaults((Configuration)loadConfiguration(filestream));
            this.clearCache();
            return true;
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public boolean saveDefaults() {
        this.options().copyDefaults(true);
        this.options().copyHeader(true);
        return this.save();
    }
    
    public boolean checkDefaults() {
        return this.getDefaults() == null || this.getKeys(true).containsAll(this.getDefaults().getKeys(true));
    }
    
    public final void clearDefaults() {
        this.setDefaults((Configuration)new MemoryConfiguration());
    }
    
    public final void clearFile() {
        this.cache.clear();
        super.map.clear();
    }
    
    public boolean needsUpdate() {
        return !this.fileExists() || !this.checkDefaults() || this.isModified();
    }
    
    public boolean fileExists() {
        try {
            return this.file.exists();
        }
        catch (final Exception ex) {
            this.exception = ex;
            return false;
        }
    }
    
    public EnhancedConfigurationOptions options() {
        return (EnhancedConfigurationOptions)this.options;
    }
    
    public Object get(final String path, final Object def) {
        Object value = this.cache.get(path);
        if (value != null) {
            return value;
        }
        value = super.get(path, def);
        if (value != null) {
            this.cache.put(path, value);
        }
        return value;
    }
    
    public void set(final String path, final Object value) {
        if (value == null && this.cache.containsKey(path)) {
            this.cache.remove(path);
            this.modified = true;
        }
        else if (value != null) {
            if (!value.equals(this.get(path))) {
                this.modified = true;
            }
            this.cache.put(path, value);
        }
        super.set(path, value);
    }
    
    public void unset(final String path) {
        this.set(path, null);
    }
    
    public List<?> getList(final String path, final List<?> def) {
        final List<?> list = super.getList(path, (List)def);
        return (list == null) ? new ArrayList<Object>(0) : list;
    }
    
    public void clearCache() {
        this.cache.clear();
    }
    
    public String saveToString() {
        final String separator = System.getProperty("line.separator");
        if (separator.equals("\n")) {
            return super.saveToString();
        }
        return this.pattern.matcher(super.saveToString()).replaceAll(separator);
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    protected File getFile() {
        return this.file;
    }
    
    public boolean isModified() {
        return this.modified;
    }
    
    public boolean isFileModified() {
        try {
            return this.last_modified != this.file.lastModified();
        }
        catch (final Exception e) {
            this.exception = e;
            return false;
        }
    }
}
