// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.registry;

import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.Objects;
import javax.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public class Registry<V extends Keyed> implements Iterable<V>
{
    private final Map<String, V> map;
    private final String name;
    
    public Registry(final String name) {
        this.map = new HashMap<String, V>();
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<String, V> getMap() {
        return this.map;
    }
    
    @Nullable
    public V get(final String key) {
        Preconditions.checkState(key.equals(key.toLowerCase(Locale.ROOT)), "key must be lowercase: %s", (Object)key);
        return this.map.get(key);
    }
    
    public V register(final String key, final V value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        Preconditions.checkState(key.equals(key.toLowerCase(Locale.ROOT)), "key must be lowercase: %s", (Object)key);
        Preconditions.checkState(!this.map.containsKey(key), "key '%s' already has an associated %s", (Object)key, (Object)this.name);
        this.map.put(key, value);
        return value;
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public Set<String> keySet() {
        return Collections.unmodifiableSet((Set<? extends String>)this.map.keySet());
    }
    
    public Collection<V> values() {
        return Collections.unmodifiableCollection((Collection<? extends V>)this.map.values());
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.map.values().iterator();
    }
}
