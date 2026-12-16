// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta;

import java.util.Objects;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.util.Optional;
import java.util.Collections;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class SimpleCommandMeta extends CommandMeta
{
    private final Map<CloudKey<?>, Object> metaMap;
    
    protected SimpleCommandMeta(final Map<CloudKey<?>, Object> metaMap) {
        this.metaMap = Collections.unmodifiableMap((Map<? extends CloudKey<?>, ?>)new HashMap<CloudKey<?>, Object>(metaMap));
    }
    
    @Override
    public final <V> Optional<V> optional(final CloudKey<V> key) {
        final Object value = this.metaMap.get(key);
        if (value == null) {
            return Optional.empty();
        }
        if (!GenericTypeReflector.isSuperType(key.type().getType(), value.getClass())) {
            throw new IllegalArgumentException("Conflicting argument types between key type of " + key.type().getType().getTypeName() + " and value type of " + value.getClass());
        }
        return Optional.of(value);
    }
    
    @Override
    public <V> Optional<V> optional(final String key) {
        final Object value = this.metaMap.get(CloudKey.of(key));
        if (value == null) {
            return Optional.empty();
        }
        return Optional.of(value);
    }
    
    @Override
    public boolean contains(final CloudKey<?> key) {
        return this.metaMap.containsKey(key);
    }
    
    @Override
    public final Map<CloudKey<?>, ?> all() {
        return new HashMap<CloudKey<?>, Object>(this.metaMap);
    }
    
    @Override
    public final boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final SimpleCommandMeta that = (SimpleCommandMeta)other;
        return Objects.equals(this.metaMap, that.metaMap);
    }
    
    @Override
    public final int hashCode() {
        return Objects.hashCode(this.metaMap);
    }
}
