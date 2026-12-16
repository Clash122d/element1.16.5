// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import com.google.common.primitives.Ints;
import java.util.Iterator;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Collections;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Map;
import com.google.common.collect.Iterables;

public abstract class DataKey
{
    protected final String path;
    
    protected DataKey(final String path) {
        this.path = path;
    }
    
    protected String createRelativeKey(final String from) {
        if (from.isEmpty()) {
            return this.path;
        }
        if (from.charAt(0) == '.') {
            return this.path.isEmpty() ? from.substring(1, from.length()) : (this.path + from);
        }
        return this.path.isEmpty() ? from : (this.path + '.' + from);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final DataKey other = (DataKey)obj;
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
    
    public abstract boolean getBoolean(final String p0);
    
    public boolean getBoolean(final String key, final boolean value) {
        if (this.keyExists(key)) {
            return this.getBoolean(key);
        }
        this.setBoolean(key, value);
        return value;
    }
    
    public abstract double getDouble(final String p0);
    
    public double getDouble(final String key, final double value) {
        if (this.keyExists(key)) {
            return this.getDouble(key);
        }
        this.setDouble(key, value);
        return value;
    }
    
    public abstract DataKey getFromRoot(final String p0);
    
    public abstract int getInt(final String p0);
    
    public int getInt(final String key, final int value) {
        if (this.keyExists(key)) {
            return this.getInt(key);
        }
        this.setInt(key, value);
        return value;
    }
    
    public Iterable<DataKey> getIntegerSubKeys() {
        return Iterables.filter((Iterable)this.getSubKeys(), k -> Ints.tryParse(k.name()) != null);
    }
    
    public abstract long getLong(final String p0);
    
    public long getLong(final String key, final long value) {
        if (this.keyExists(key)) {
            return this.getLong(key);
        }
        this.setLong(key, value);
        return value;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public abstract Object getRaw(final String p0);
    
    public <T> T getRawUnchecked(final String key) {
        return (T)this.getRaw(key);
    }
    
    public DataKey getRelative(final int key) {
        return this.getRelative(Integer.toString(key));
    }
    
    public abstract DataKey getRelative(final String p0);
    
    public abstract String getString(final String p0);
    
    public String getString(final String key, final String value) {
        if (this.keyExists(key)) {
            return this.getString(key);
        }
        this.setString(key, value);
        return value;
    }
    
    public abstract Iterable<DataKey> getSubKeys();
    
    public abstract Map<String, Object> getValuesDeep();
    
    @Override
    public int hashCode() {
        final int prime = 31;
        return 31 + ((this.path == null) ? 0 : this.path.hashCode());
    }
    
    public boolean keyExists() {
        return this.keyExists("");
    }
    
    public abstract boolean keyExists(final String p0);
    
    public abstract String name();
    
    public abstract void removeKey(final String p0);
    
    protected Map<String, Object> sectionToValues(final ConfigurationSection section) {
        if (section == null) {
            return Collections.emptyMap();
        }
        final Map<String, Object> object = section.getValues(false);
        final Deque<Map<String, Object>> queue = new ArrayDeque<Map<String, Object>>();
        queue.add(object);
        while (!queue.isEmpty()) {
            for (final Map.Entry<String, Object> entry : queue.pollLast().entrySet()) {
                if (entry.getValue() instanceof ConfigurationSection) {
                    final Map<String, Object> values = entry.getValue().getValues(false);
                    entry.setValue(values);
                    queue.add(values);
                }
            }
        }
        return object;
    }
    
    public abstract void setBoolean(final String p0, final boolean p1);
    
    public abstract void setDouble(final String p0, final double p1);
    
    public abstract void setInt(final String p0, final int p1);
    
    public abstract void setLong(final String p0, final long p1);
    
    public abstract void setRaw(final String p0, final Object p1);
    
    public abstract void setString(final String p0, final String p1);
}
