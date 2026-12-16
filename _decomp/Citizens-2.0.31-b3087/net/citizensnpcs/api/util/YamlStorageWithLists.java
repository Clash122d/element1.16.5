// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Collections;
import java.util.function.Function;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;
import com.google.common.primitives.Ints;
import java.util.List;
import com.google.common.io.Files;
import java.io.IOException;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;

public class YamlStorageWithLists implements FileStorage
{
    private final FileConfiguration config;
    private final File file;
    private static Field LOADER_OPTIONS;
    private static Method SET_CODEPOINT_LIMIT;
    
    public YamlStorageWithLists(final File file) {
        this(file, null);
    }
    
    public YamlStorageWithLists(final File file, final String header) {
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
        final YamlStorageWithLists other = (YamlStorageWithLists)obj;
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
        if (YamlStorageWithLists.SET_CODEPOINT_LIMIT == null || YamlStorageWithLists.LOADER_OPTIONS == null) {
            return;
        }
        try {
            YamlStorageWithLists.SET_CODEPOINT_LIMIT.invoke(YamlStorageWithLists.LOADER_OPTIONS.get(config), 67108864);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        try {
            (YamlStorageWithLists.LOADER_OPTIONS = YamlConfiguration.class.getDeclaredField("yamlLoaderOptions")).setAccessible(true);
            (YamlStorageWithLists.SET_CODEPOINT_LIMIT = Class.forName("org.yaml.snakeyaml.LoaderOptions").getMethod("setCodepointLimit", Integer.TYPE)).setAccessible(true);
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
        
        private Object get(final String path, final Object def) {
            int i1 = -1;
            Function<String, Object> next = (Function<String, Object>)(k -> {
                final Object res = YamlStorageWithLists.this.config.getConfigurationSection(k);
                return (res == null) ? YamlStorageWithLists.this.config.getList(k) : res;
            });
            Object relative = YamlStorageWithLists.this.config;
            int i2;
            while ((i1 = path.indexOf(46, i2 = i1 + 1)) != -1) {
                final String curr = path.substring(i2, i1);
                relative = next.apply(curr);
                if (relative == null) {
                    return def;
                }
                if (relative instanceof List) {
                    final List<Object> list = (List<Object>)relative;
                    next = (Function<String, Object>)(k -> {
                        if (Ints.tryParse(k) >= list.size()) {
                            return def;
                        }
                        else {
                            return list.get(Ints.tryParse(k));
                        }
                    });
                }
                else if (relative instanceof ConfigurationSection) {
                    final ConfigurationSection section = (ConfigurationSection)relative;
                    next = (Function<String, Object>)(k -> {
                        final Object res2 = section.getConfigurationSection(k);
                        return (res2 == null) ? section.getList(k) : res2;
                    });
                }
                else {
                    if (!(relative instanceof Map)) {
                        continue;
                    }
                    final Map map = (Map)relative;
                    next = (Function<String, Object>)(k -> map.get(k));
                }
            }
            if (relative == null) {
                return def;
            }
            if (relative instanceof ConfigurationSection) {
                return ((ConfigurationSection)relative).get(path.substring(i2));
            }
            if (relative instanceof List) {
                return ((List)relative).get(Ints.tryParse(path.substring(i2)));
            }
            if (relative instanceof Map) {
                return ((Map)relative).get(path.substring(i2));
            }
            throw new RuntimeException();
        }
        
        @Override
        public boolean getBoolean(final String key) {
            final String path = this.createRelativeKey(key);
            final Object val = this.get(path, null);
            return val != null && Boolean.parseBoolean(val.toString());
        }
        
        @Override
        public boolean getBoolean(final String key, final boolean def) {
            return (boolean)this.get(this.createRelativeKey(key), def);
        }
        
        @Override
        public double getDouble(final String key) {
            return this.getDouble(key, 0.0);
        }
        
        @Override
        public double getDouble(final String key, final double def) {
            final String path = this.createRelativeKey(key);
            final Object val = this.get(path, def);
            if (val == null) {
                return def;
            }
            if (val instanceof Number) {
                return ((Number)val).doubleValue();
            }
            final String str = val.toString();
            return str.isEmpty() ? def : Double.parseDouble(str);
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
            final Object val = this.get(path, def);
            if (val == null) {
                return def;
            }
            if (val instanceof Number) {
                return ((Number)val).intValue();
            }
            final String str = val.toString();
            return str.isEmpty() ? def : Integer.parseInt(str);
        }
        
        @Override
        public Iterable<DataKey> getIntegerSubKeys() {
            return super.getIntegerSubKeys();
        }
        
        @Override
        public long getLong(final String key) {
            return this.getLong(key, 0L);
        }
        
        @Override
        public long getLong(final String key, final long def) {
            final String path = this.createRelativeKey(key);
            final Object val = this.get(path, def);
            if (val == null) {
                return def;
            }
            if (val instanceof Number) {
                return ((Number)val).longValue();
            }
            final String str = val.toString();
            return str.isEmpty() ? def : Long.parseLong(str);
        }
        
        private YamlStorageWithLists getOuterType() {
            return YamlStorageWithLists.this;
        }
        
        @Override
        public Object getRaw(final String key) {
            return this.get(this.createRelativeKey(key), null);
        }
        
        @Override
        public YamlKey getRelative(final String relative) {
            if (relative == null || relative.isEmpty()) {
                return this;
            }
            return new YamlKey(this.createRelativeKey(relative));
        }
        
        public YamlStorageWithLists getStorage() {
            return YamlStorageWithLists.this;
        }
        
        @Override
        public String getString(final String key) {
            final String path = this.createRelativeKey(key);
            final Object val = this.get(path, null);
            if (val != null) {
                return val.toString();
            }
            return "";
        }
        
        @Override
        public Iterable<DataKey> getSubKeys() {
            final Object value = this.get(this.path, null);
            if (value == null) {
                return (Iterable<DataKey>)Collections.emptyList();
            }
            if (value instanceof List) {
                return IntStream.range(0, ((List)value).size()).mapToObj(i -> this.getRelative(i)).collect((Collector<? super Object, ?, Iterable<DataKey>>)Collectors.toList());
            }
            if (value instanceof Map) {
                return (Iterable)((Map)value).keySet().stream().map(k -> this.getRelative(k)).collect(Collectors.toList());
            }
            final ConfigurationSection section = (ConfigurationSection)value;
            return (Iterable)section.getKeys(false).stream().map(k -> this.getRelative(k)).collect(Collectors.toList());
        }
        
        @Override
        public Map<String, Object> getValuesDeep() {
            return this.sectionToValues(YamlStorageWithLists.this.config.getConfigurationSection(this.path));
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            final int result = 31 * super.hashCode() + this.getOuterType().hashCode();
            return result;
        }
        
        @Override
        public boolean keyExists(final String key) {
            return this.get(this.createRelativeKey(key), null) != null;
        }
        
        @Override
        public String name() {
            final int last = this.path.lastIndexOf(46);
            return this.path.substring((last == 0) ? 0 : (last + 1));
        }
        
        @Override
        public void removeKey(final String key) {
            YamlStorageWithLists.this.config.set(this.createRelativeKey(key), (Object)null);
        }
        
        private void set(final String path, final Object value) {
            int i1 = -1;
            Object prev = YamlStorageWithLists.this.config;
            int i2;
            while ((i1 = path.indexOf(46, i2 = i1 + 1)) != -1) {
                final String curr = path.substring(i2, i1);
                Object next = null;
                if (prev instanceof ConfigurationSection) {
                    next = ((ConfigurationSection)prev).get(curr);
                }
                else if (prev instanceof Map) {
                    next = ((Map)prev).get(curr);
                }
                else if (prev instanceof List) {
                    final Integer idx = Ints.tryParse(curr);
                    if (idx != null) {
                        final List list = (List)prev;
                        while (list.size() <= idx) {
                            list.add(new HashMap());
                        }
                        next = list.get(idx);
                    }
                }
                final int nextSegment = path.indexOf(46, i1 + 1);
                if (nextSegment != -1 && Ints.tryParse(path.substring(i1 + 1, nextSegment)) != null) {
                    if (!(next instanceof List)) {
                        next = new ArrayList();
                        if (prev instanceof ConfigurationSection) {
                            ((ConfigurationSection)prev).set(curr, next);
                        }
                        else if (prev instanceof Map) {
                            ((Map)prev).put(curr, next);
                        }
                    }
                }
                else if (next == null) {
                    if (prev instanceof ConfigurationSection) {
                        next = ((ConfigurationSection)prev).createSection(curr);
                    }
                    else if (prev instanceof Map) {
                        next = new HashMap();
                        ((Map)prev).put(curr, next);
                    }
                }
                prev = next;
            }
            if (prev == null) {
                throw new RuntimeException();
            }
            if (prev instanceof ConfigurationSection) {
                ((ConfigurationSection)prev).set(path.substring(i2), value);
            }
            else if (prev instanceof List) {
                ((List)prev).set(Ints.tryParse(path.substring(i2)), value);
            }
            else if (prev instanceof Map) {
                ((Map)prev).put(path.substring(i2), value);
            }
        }
        
        @Override
        public void setBoolean(final String key, final boolean value) {
            this.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public void setDouble(final String key, final double value) {
            this.set(this.createRelativeKey(key), String.valueOf(value));
        }
        
        @Override
        public void setInt(final String key, final int value) {
            this.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public void setLong(final String key, final long value) {
            this.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public void setRaw(final String key, final Object value) {
            this.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public void setString(final String key, final String value) {
            this.set(this.createRelativeKey(key), value);
        }
        
        @Override
        public String toString() {
            return "YamlKey [path=" + this.path + "]";
        }
    }
}
