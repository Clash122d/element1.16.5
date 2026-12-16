// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.config;

import java.util.HashSet;
import java.util.Set;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.util.Collection;
import me.neznamy.tab.shared.TAB;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.io.InputStream;
import java.io.File;
import java.util.Map;
import java.util.List;

public abstract class ConfigurationFile
{
    protected List<String> header;
    protected Map<String, Object> values;
    protected File file;
    
    public ConfigurationFile(final InputStream source, final File destination, final List<String> header) throws IOException {
        this.header = header;
        this.file = destination;
        this.file.getParentFile().mkdirs();
        if (!this.file.exists()) {
            if (source == null) {
                throw new IllegalStateException("file does not exist and source is null");
            }
            Files.copy(source, this.file.toPath(), new CopyOption[0]);
        }
    }
    
    public abstract void save();
    
    public String getName() {
        return this.file.getName();
    }
    
    public Map<String, Object> getValues() {
        return this.values;
    }
    
    public Object getObject(final String path, final Object defaultValue) {
        try {
            Object value = this.values;
            for (String tab : path.split("\\.")) {
                tab = tab.replace("@#@", ".");
                value = this.getIgnoreCase((Map<Object, Object>)value, tab);
            }
            if (value == null && defaultValue != null) {
                this.set(path, defaultValue);
                return defaultValue;
            }
            return value;
        }
        catch (final Throwable e) {
            if (defaultValue != null) {
                this.set(path, defaultValue);
            }
            return defaultValue;
        }
    }
    
    public Object getObject(final String path) {
        return this.getObject(path, null);
    }
    
    private Object getIgnoreCase(final Map<Object, Object> map, final String key) {
        for (final Object mapkey : map.keySet()) {
            if (mapkey.toString().equalsIgnoreCase(key)) {
                return map.get(mapkey);
            }
        }
        return map.get(key);
    }
    
    public String getString(final String path) {
        return this.getString(path, null);
    }
    
    public String getString(final String path, final String defaultValue) {
        final Object value = this.getObject(path, defaultValue);
        if (value == null) {
            return defaultValue;
        }
        return value + "";
    }
    
    public List<String> getStringList(final String path) {
        return this.getStringList(path, null);
    }
    
    public List<String> getStringList(final String path, final List<String> defaultValue) {
        final Object value = this.getObject(path, defaultValue);
        if (value == null) {
            return defaultValue;
        }
        if (!(value instanceof List)) {
            this.dataMismatch(path, ArrayList.class, value.getClass());
            return new ArrayList<String>();
        }
        final List<String> fixedList = new ArrayList<String>();
        for (final Object key : (List)value) {
            fixedList.add(key + "");
        }
        return fixedList;
    }
    
    public boolean hasConfigOption(final String path) {
        return this.getObject(path) != null;
    }
    
    public Integer getInt(final String path) {
        return this.getInt(path, null);
    }
    
    public Integer getInt(final String path, final Integer defaultValue) {
        final Object value = this.getObject(path, defaultValue);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value + "");
        }
        catch (final Exception e) {
            this.dataMismatch(path, Integer.class, value.getClass());
            return defaultValue;
        }
    }
    
    public Boolean getBoolean(final String path) {
        return this.getBoolean(path, null);
    }
    
    public Boolean getBoolean(final String path, final Boolean defaultValue) {
        final Object value = this.getObject(path, defaultValue);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Boolean.parseBoolean(value + "");
        }
        catch (final Exception e) {
            this.dataMismatch(path, Boolean.class, value.getClass());
            return defaultValue;
        }
    }
    
    public Double getDouble(final String path, final double defaultValue) {
        final Object value = this.getObject(path, defaultValue);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(value + "");
        }
        catch (final Exception e) {
            this.dataMismatch(path, Double.class, value.getClass());
            return defaultValue;
        }
    }
    
    public <K, V> Map<K, V> getConfigurationSection(final String path) {
        if (path == null || path.length() == 0) {
            return (Map<K, V>)this.values;
        }
        final Object value = this.getObject(path, null);
        if (value == null) {
            return new HashMap<K, V>();
        }
        if (value instanceof Map) {
            return (Map)value;
        }
        this.dataMismatch(path, Map.class, value.getClass());
        return new HashMap<K, V>();
    }
    
    private void dataMismatch(final String path, final Class<?> expected, final Class<?> found) {
        TAB.getInstance().getErrorManager().startupWarn("Data mismatch in &e" + this.file.getName() + "&c. Value of &e" + path + "&c is expected to be &e" + expected.getSimpleName() + "&c, but is &e" + found.getSimpleName() + "&c. This is a misconfiguration issue.");
    }
    
    public void set(final String path, final Object value) {
        this.set(this.values, path, value);
        this.save();
    }
    
    private Map<String, Object> set(final Map<String, Object> map, final String path, final Object value) {
        if (path.contains(".")) {
            final String keyWord = this.getRealKey(map, path.split("\\.")[0]);
            Object submap = map.get(keyWord);
            if (submap == null || !(submap instanceof Map)) {
                submap = new HashMap();
            }
            map.put(keyWord.replace("@#@", "."), this.set((Map<String, Object>)submap, path.substring(keyWord.length() + 1, path.length()), value));
        }
        else if (value == null) {
            map.remove(this.getRealKey(map, path));
        }
        else {
            map.put(path, value);
        }
        return map;
    }
    
    private String getRealKey(final Map<?, ?> map, final String key) {
        for (final Object mapkey : map.keySet()) {
            if (mapkey.toString().equalsIgnoreCase(key)) {
                return mapkey.toString();
            }
        }
        return key;
    }
    
    public boolean hasHeader() {
        if (this.header == null) {
            return true;
        }
        for (final String line : this.readAllLines(this.file)) {
            if (line.contains("#")) {
                return true;
            }
        }
        return false;
    }
    
    public void fixHeader() {
        if (this.header == null) {
            return;
        }
        try {
            final List<String> content = new ArrayList<String>(this.header);
            content.addAll(this.readAllLines(this.file));
            this.file.delete();
            this.file.createNewFile();
            final BufferedWriter buf = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.file, true), StandardCharsets.UTF_8));
            for (final String line : content) {
                buf.write(line + System.getProperty("line.separator"));
            }
            buf.close();
        }
        catch (final Exception ex) {
            TAB.getInstance().getErrorManager().criticalError("Failed to modify file " + this.file, ex);
        }
    }
    
    private List<String> readAllLines(final File file) {
        final List<String> list = new ArrayList<String>();
        try {
            final BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            br.close();
        }
        catch (final Exception ex) {
            TAB.getInstance().getErrorManager().criticalError("Failed to read file " + file, ex);
        }
        return list;
    }
    
    public List<String> getUsedPlaceholderIdentifiersRecursive(final String... simpleKeys) {
        return TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive((String[])this.getUsedPlaceholders(this.values, simpleKeys).toArray(new String[0]));
    }
    
    private Set<String> getUsedPlaceholders(final Map<String, Object> map, final String... simpleKeys) {
        final Set<String> values = new HashSet<String>();
        for (final Map.Entry<String, Object> entry : map.entrySet()) {
            for (final String simpleKey : simpleKeys) {
                if (String.valueOf(entry.getKey()).equals(simpleKey)) {
                    values.addAll(TAB.getInstance().getPlaceholderManager().detectAll(String.valueOf(entry.getValue())));
                }
            }
            if (entry.getValue() instanceof Map) {
                values.addAll(this.getUsedPlaceholders(entry.getValue(), simpleKeys));
            }
            if (entry.getValue() instanceof List) {
                for (final Object obj : entry.getValue()) {
                    for (final String simpleKey2 : simpleKeys) {
                        if (String.valueOf(obj).equals(simpleKey2)) {
                            values.addAll(TAB.getInstance().getPlaceholderManager().detectAll(String.valueOf(entry.getValue())));
                        }
                    }
                }
            }
        }
        return values;
    }
}
