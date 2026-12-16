// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key;

import java.util.function.Function;
import java.util.Collections;
import java.util.Optional;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class SimpleMutableCloudKeyContainer implements MutableCloudKeyContainer
{
    private final Map<CloudKey<?>, Object> map;
    
    public SimpleMutableCloudKeyContainer(final Map<CloudKey<?>, Object> map) {
        this.map = map;
    }
    
    @Override
    public <V> Optional<V> optional(final CloudKey<V> key) {
        return Optional.ofNullable(this.map.get(key));
    }
    
    @Override
    public <V> Optional<V> optional(final String key) {
        return this.optional((CloudKey<V>)CloudKey.of(key));
    }
    
    @Override
    public boolean contains(final CloudKey<?> key) {
        return this.map.containsKey(key);
    }
    
    @Override
    public Map<CloudKey<?>, ?> all() {
        return Collections.unmodifiableMap((Map<? extends CloudKey<?>, ?>)this.map);
    }
    
    @Override
    public <V> void store(final CloudKey<V> key, final V value) {
        this.map.put(key, value);
    }
    
    @Override
    public <V> void store(final String key, final V value) {
        this.map.put(CloudKey.of(key), value);
    }
    
    @Override
    public void remove(final CloudKey<?> key) {
        this.map.remove(key);
    }
    
    @Override
    public <V> V computeIfAbsent(final CloudKey<V> key, final Function<CloudKey<V>, V> defaultFunction) {
        return (V)this.map.computeIfAbsent(key, $ -> defaultFunction.apply(key));
    }
    
    public <V> V getOrNull(final CloudKey<V> key) {
        return (V)this.map.get(key);
    }
}
