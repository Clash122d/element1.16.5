// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.function.BiConsumer;
import java.util.Locale;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class CaseInsensitiveDictionary<V>
{
    private final Map<String, V> map;
    
    public CaseInsensitiveDictionary() {
        this.map = new ConcurrentHashMap<String, V>();
    }
    
    public V get(final String key) {
        return this.map.get(trueKey(key));
    }
    
    public Set<String> unmodifiableKeySet() {
        return Collections.unmodifiableSet((Set<? extends String>)this.map.keySet());
    }
    
    public Set<Map.Entry<String, V>> unmodifiableEntrySet() {
        return Collections.unmodifiableSet((Set<? extends Map.Entry<String, V>>)this.map.entrySet());
    }
    
    public V put(final String key, final V value) {
        return this.map.put(trueKey(key), value);
    }
    
    public V remove(final String key) {
        return this.map.remove(trueKey(key));
    }
    
    public boolean containsKey(final String key) {
        return this.map.containsKey(trueKey(key));
    }
    
    private static String trueKey(final String key) {
        return key.toLowerCase(Locale.ROOT);
    }
    
    public void clear() {
        this.map.clear();
    }
    
    public void forEach(final BiConsumer<? super String, ? super V> action) {
        this.map.forEach(action);
    }
}
