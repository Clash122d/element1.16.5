// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import java.util.Map;
import java.util.Set;
import com.google.common.collect.Iterables;
import java.util.Collections;
import org.bukkit.configuration.MemoryConfiguration;
import org.bukkit.configuration.ConfigurationSection;

public class MemoryDataKey extends DataKey
{
    private String name;
    private final ConfigurationSection root;
    
    public MemoryDataKey() {
        super("");
        this.root = (ConfigurationSection)new MemoryConfiguration();
    }
    
    private MemoryDataKey(final ConfigurationSection root, final String path) {
        super(path);
        this.root = root;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final MemoryDataKey other = (MemoryDataKey)obj;
        if (this.path == null) {
            if (other.path != null) {
                return false;
            }
        }
        else if (!this.path.equals(other.path)) {
            return false;
        }
        return true;
    }
    
    @Override
    public boolean getBoolean(final String key) {
        return this.root.getBoolean(this.getKeyFor(key), false);
    }
    
    @Override
    public double getDouble(final String key) {
        return this.root.getDouble(this.getKeyFor(key), 0.0);
    }
    
    @Override
    public DataKey getFromRoot(final String path) {
        return new MemoryDataKey(this.root, path);
    }
    
    @Override
    public int getInt(final String key) {
        return this.root.getInt(this.getKeyFor(key), 0);
    }
    
    private String getKeyFor(final String key) {
        if (key.isEmpty()) {
            return this.path;
        }
        if (key.charAt(0) == '.') {
            return this.path.isEmpty() ? key.substring(1, key.length()) : (this.path + key);
        }
        return this.path.isEmpty() ? key : (this.path + "." + key);
    }
    
    @Override
    public long getLong(final String key) {
        return this.root.getLong(this.getKeyFor(key), 0L);
    }
    
    @Override
    public Object getRaw(final String key) {
        return this.root.get(this.getKeyFor(key));
    }
    
    @Override
    public MemoryDataKey getRelative(final String relative) {
        final String key = this.getKeyFor(relative);
        return new MemoryDataKey(this.root, key);
    }
    
    @Override
    public String getString(final String key) {
        return this.root.getString(this.getKeyFor(key), "");
    }
    
    @Override
    public Iterable<DataKey> getSubKeys() {
        final ConfigurationSection head = this.root.getConfigurationSection(this.path);
        if (head == null) {
            return (Iterable<DataKey>)Collections.emptyList();
        }
        final Set<String> keys = head.getKeys(false);
        return Iterables.transform((Iterable)keys, input -> new MemoryDataKey(this.root, this.getKeyFor(input)));
    }
    
    @Override
    public Map<String, Object> getValuesDeep() {
        return this.sectionToValues(this.root);
    }
    
    @Override
    public int hashCode() {
        return 31 + ((this.path == null) ? 0 : this.path.hashCode());
    }
    
    @Override
    public boolean keyExists(final String key) {
        return this.root.isSet(this.getKeyFor(key));
    }
    
    @Override
    public String name() {
        if (this.name == null) {
            final int idx = this.path.lastIndexOf(46);
            this.name = ((idx == -1) ? this.path : this.path.substring(idx + 1, this.path.length()));
        }
        return this.name;
    }
    
    @Override
    public void removeKey(final String key) {
        this.set(key, null);
    }
    
    private void set(final String key, final Object value) {
        this.root.set(this.getKeyFor(key), value);
    }
    
    @Override
    public void setBoolean(final String key, final boolean value) {
        this.set(key, value);
    }
    
    @Override
    public void setDouble(final String key, final double value) {
        this.set(key, value);
    }
    
    @Override
    public void setInt(final String key, final int value) {
        this.set(key, value);
    }
    
    @Override
    public void setLong(final String key, final long value) {
        this.set(key, value);
    }
    
    @Override
    public void setRaw(final String key, final Object value) {
        this.set(key, value);
    }
    
    @Override
    public void setString(final String key, final String value) {
        this.set(key, value);
    }
    
    @Override
    public String toString() {
        return "MemoryDataKey[" + this.path + "]";
    }
}
