// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import java.util.Map;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import org.bukkit.configuration.ConfigurationSection;
import com.google.common.io.Files;
import java.io.IOException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;

public class YamlStorage implements FileStorage
{
    private final FileConfiguration config;
    private final File file;
    private static Field LOADER_OPTIONS;
    private static Method SET_CODEPOINT_LIMIT;
    
    public YamlStorage(final File file) {
        this(file, null);
    }
    
    public YamlStorage(final File file, final String header) {
        this.tryIncreaseMaxCodepoints(this.config = (FileConfiguration)new YamlConfiguration());
        this.file = file;
        if (!file.exists()) {
            this.create();
            if (header != null) {
                this.config.options().header(header);
            }
            this.save();
        }
    }
    
    private void create() {
        try {
            Bukkit.getLogger().log(Level.INFO, "Creating file: " + this.file.getName());
            this.file.getParentFile().mkdirs();
            this.file.createNewFile();
        }
        catch (final IOException ex) {
            Bukkit.getLogger().log(Level.SEVERE, "Could not create file: " + this.file.getName());
        }
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final YamlStorage other = (YamlStorage)obj;
        if (this.file == null) {
            if (other.file != null) {
                return false;
            }
        }
        else if (!this.file.equals(other.file)) {
            return false;
        }
        return true;
    }
    
    @Override
    public File getFile() {
        return this.file;
    }
    
    @Override
    public YamlKey getKey(final String root) {
        return new YamlKey(root);
    }
    
    @Override
    public int hashCode() {
        return 31 + ((this.file == null) ? 0 : this.file.hashCode());
    }
    
    @Override
    public boolean load() {
        try {
            this.config.load(this.file);
            return true;
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    private boolean pathExists(final String key) {
        return this.config.get(key) != null;
    }
    
    @Override
    public void save() {
        try {
            Files.createParentDirs(this.file);
            final File temporaryFile = File.createTempFile(this.file.getName(), null, this.file.getParentFile());
            temporaryFile.deleteOnExit();
            this.config.save(temporaryFile);
            this.file.delete();
            temporaryFile.renameTo(this.file);
            temporaryFile.delete();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String toString() {
        return "YamlStorage {file=" + this.file + "}";
    }
    
    private void tryIncreaseMaxCodepoints(final FileConfiguration config) {
        if (YamlStorage.SET_CODEPOINT_LIMIT == null || YamlStorage.LOADER_OPTIONS == null) {
            return;
        }
        try {
            YamlStorage.SET_CODEPOINT_LIMIT.invoke(YamlStorage.LOADER_OPTIONS.get(config), 67108864);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        try {
            (YamlStorage.LOADER_OPTIONS = YamlConfiguration.class.getDeclaredField("yamlLoaderOptions")).setAccessible(true);
            (YamlStorage.SET_CODEPOINT_LIMIT = Class.forName("org.yaml.snakeyaml.LoaderOptions").getMethod("setCodepointLimit", Integer.TYPE)).setAccessible(true);
        }
        catch (final Exception ex) {}
    }
    
    public class YamlKey extends DataKey
    {
        public YamlKey(final String root) {
            super(root);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (!super.equals(obj) || this.getClass() != obj.getClass()) {
                return false;
            }
            final YamlKey other = (YamlKey)obj;
            return this.getOuterType().equals(other.getOuterType());
        }
        
        @Override
        public boolean getBoolean(final String key) {
            final String path = this.createRelativeKey(key);
            if (!YamlStorage.this.pathExists(path)) {
                return false;
            }
            if (YamlStorage.this.config.getString(path) == null) {
                return YamlStorage.this.config.getBoolean(path);
            }
            return Boolean.parseBoolean(YamlStorage.this.config.getString(path));
        }
        
        @Override
        public boolean getBoolean(final String key, final boolean def) {
            return YamlStorage.this.config.getBoolean(this.createRelativeKey(key), def);
        }
        
        @Override
        public double getDouble(final String key) {
            return this.getDouble(key, 0.0);
        }
        
        @Override
        public double getDouble(final String key, final double def) {
            final String path = this.createRelativeKey(key);
            if (!YamlStorage.this.pathExists(path)) {
                return def;
            }
            final Object value = YamlStorage.this.config.get(path);
            if (value instanceof Number) {
                return ((Number)value).doubleValue();
            }
            final String raw = value.toString();
            if (raw.isEmpty()) {
                return def;
            }
            return Double.parseDouble(raw);
        }
        
        @Override
        public DataKey getFromRoot(final String path) {
            return new YamlKey(path);
        }
        
        @Override
        public int getInt(final String key) {
            return this.getInt(key, 0);
        }
        
        @Override
        public int getInt(final String key, final int def) {
            final String path = this.createRelativeKey(key);
            if (!YamlStorage.this.pathExists(path)) {
                return def;
            }
            final Object value = YamlStorage.this.config.get(path);
            if (value instanceof Number) {
                return ((Number)value).intValue();
            }
            final String raw = value.toString();
            if (raw.isEmpty()) {
                return def;
            }
            return Integer.parseInt(raw);
        }
        
        @Override
        public long getLong(final String key) {
            return this.getLong(key, 0L);
        }
        
        @Override
        public long getLong(final String key, final long def) {
            final String path = this.createRelativeKey(key);
            if (!YamlStorage.this.pathExists(path)) {
                return def;
            }
            final Object value = YamlStorage.this.config.get(path);
            if (value instanceof Number) {
                return ((Number)value).longValue();
            }
            final String raw = value.toString();
            if (raw.isEmpty()) {
                return def;
            }
            return Long.parseLong(raw);
        }
        
        private YamlStorage getOuterType() {
            return YamlStorage.this;
        }
        
        @Override
        public Object getRaw(final String key) {
            return YamlStorage.this.config.get(this.createRelativeKey(key));
        }
        
        @Override
        public YamlKey getRelative(final String relative) {
            if (relative == null || relative.isEmpty()) {
                return this;
            }
            return new YamlKey(this.createRelativeKey(relative));
        }
        
        public ConfigurationSection getSection(final String key) {
            final String path = this.createRelativeKey(key);
            return YamlStorage.this.config.getConfigurationSection(path);
        }
        
        public YamlStorage getStorage() {
            return YamlStorage.this;
        }
        
        @Override
        public String getString(final String key) {
            final String path = this.createRelativeKey(key);
            if (YamlStorage.this.pathExists(path)) {
                return YamlStorage.this.config.get(path).toString();
            }
            return "";
        }
        
        @Override
        public Iterable<DataKey> getSubKeys() {
            final ConfigurationSection section = YamlStorage.this.config.getConfigurationSection(this.path);
            if (section == null) {
                return (Iterable<DataKey>)Collections.emptyList();
            }
            final List<DataKey> res = new ArrayList<DataKey>();
            for (final String key : section.getKeys(false)) {
                res.add(this.getRelative(key));
            }
            return res;
        }
        
        @Override
        public Map<String, Object> getValuesDeep() {
            return this.sectionToValues(YamlStorage.this.config.getConfigurationSection(this.path));
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            final int result = 31 * super.hashCode() + this.getOuterType().hashCode();
            return result;
        }
        
        @Override
        public boolean keyExists(final String key) {
            final Object value = YamlStorage.this.config.get(this.createRelativeKey(key));
            return value != null;
        }
        
        @Override
        public String name() {
            final int last = this.path.lastIndexOf(46);
            return this.path.substring((last == 0) ? 0 : (last + 1));
        }
        
        @Override
        public void removeKey(final String key) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)null);
        }
        
        @Override
        public void setBoolean(final String key, final boolean value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)value);
        }
        
        @Override
        public void setDouble(final String key, final double value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)String.valueOf(value));
        }
        
        @Override
        public void setInt(final String key, final int value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)value);
        }
        
        @Override
        public void setLong(final String key, final long value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)value);
        }
        
        @Override
        public void setRaw(final String key, final Object value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public void setString(final String key, final String value) {
            YamlStorage.this.config.set(this.createRelativeKey(key), (Object)value);
        }
        
        @Override
        public String toString() {
            return "YamlKey [path=" + this.path + "]";
        }
    }
}
