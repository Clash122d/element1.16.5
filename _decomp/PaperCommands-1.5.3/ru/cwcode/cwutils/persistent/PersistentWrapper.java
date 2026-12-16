// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.persistent;

import java.util.Optional;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import org.bukkit.persistence.PersistentDataType;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;
import org.bukkit.persistence.PersistentDataHolder;
import java.util.LinkedList;
import java.util.List;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.NamespacedKey;
import com.google.common.cache.LoadingCache;
import com.google.gson.Gson;

public class PersistentWrapper
{
    protected static final Gson gson;
    protected static final LoadingCache<String, NamespacedKey> STRING_TO_NAMESPACED_KEY_CACHE;
    protected PersistentDataContainer container;
    protected List<Field<?>> fields;
    
    public PersistentWrapper(final PersistentDataContainer container) {
        this.fields = new LinkedList<Field<?>>();
        this.container = container;
    }
    
    public PersistentWrapper(final PersistentDataHolder holder) {
        this.fields = new LinkedList<Field<?>>();
        this.container = holder.getPersistentDataContainer();
    }
    
    public void clear() {
        this.fields.forEach(Field::remove);
    }
    
    public Map<NamespacedKey, Object> serialize() {
        return this.fields.stream().collect(Collectors.toMap(x -> x.key, (Function<? super Object, ?>)Field::getOrNull));
    }
    
    @Override
    public String toString() {
        return PersistentWrapper.gson.toJson((Object)this.fields.stream().collect(Collectors.toMap(x -> x.key.toString(), (Function<? super Object, ?>)Field::getOrNull)));
    }
    
    protected <Z> Field<Z> bind(final PersistentDataType<?, Z> type, final NamespacedKey key) {
        final Field<Z> field = new Field<Z>(type, key);
        this.fields.add(field);
        return field;
    }
    
    protected <Z> Field<Z> bind(final PersistentDataType<?, Z> type, final String namespacedKey) {
        return this.bind(type, (NamespacedKey)PersistentWrapper.STRING_TO_NAMESPACED_KEY_CACHE.getUnchecked((Object)namespacedKey));
    }
    
    static {
        gson = new Gson();
        STRING_TO_NAMESPACED_KEY_CACHE = CacheBuilder.newBuilder().softValues().maximumSize(1000L).build(CacheLoader.from(NamespacedKey::fromString));
    }
    
    public class Field<Z>
    {
        private final PersistentDataType<?, Z> type;
        private final NamespacedKey key;
        
        public Field(final PersistentDataType<?, Z> type, final NamespacedKey key) {
            this.type = type;
            this.key = key;
        }
        
        public Z getOrNull() {
            return (Z)PersistentWrapper.this.container.get(this.key, (PersistentDataType)this.type);
        }
        
        public Optional<Z> get() {
            return Optional.ofNullable(this.getOrNull());
        }
        
        public Optional<Z> set(final Z value) {
            final Optional<Z> previous = this.get();
            PersistentWrapper.this.container.set(this.key, (PersistentDataType)this.type, (Object)value);
            return previous;
        }
        
        public Optional<Z> remove() {
            final Optional<Z> previous = this.get();
            PersistentWrapper.this.container.remove(this.key);
            return previous;
        }
    }
}
