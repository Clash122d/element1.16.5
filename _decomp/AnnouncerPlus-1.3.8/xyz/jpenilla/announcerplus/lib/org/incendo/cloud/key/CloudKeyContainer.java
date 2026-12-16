// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key;

import java.util.Map;
import java.util.function.Supplier;
import java.util.Optional;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CloudKeyContainer
{
     <V> Optional<V> optional(final CloudKey<V> key);
    
     <V> Optional<V> optional(final String key);
    
    default <V> Optional<V> optional(final CloudKeyHolder<V> keyHolder) {
        return this.optional(keyHolder.key());
    }
    
    default <V> V getOrDefault(final CloudKey<V> key, final V defaultValue) {
        return this.optional(key).orElse(defaultValue);
    }
    
    default <V> V getOrDefault(final String key, final V defaultValue) {
        return this.optional(key).orElse(defaultValue);
    }
    
    default <V> V getOrDefault(final CloudKeyHolder<V> keyHolder, final V defaultValue) {
        return this.getOrDefault(keyHolder.key(), defaultValue);
    }
    
    default <V> V getOrSupplyDefault(final CloudKey<V> key, final Supplier<V> supplier) {
        return this.optional(key).orElseGet((Supplier<? extends V>)supplier);
    }
    
    default <V> V getOrSupplyDefault(final String key, final Supplier<V> supplier) {
        return this.optional(key).orElseGet((Supplier<? extends V>)supplier);
    }
    
    default <V> V getOrSupplyDefault(final CloudKeyHolder<V> keyHolder, final Supplier<V> supplier) {
        return this.optional(keyHolder).orElseGet((Supplier<? extends V>)supplier);
    }
    
    default <V> V get(final CloudKey<V> key) {
        return this.optional(key).orElseThrow(() -> {
            new NullPointerException(String.format("There is no object in the registry identified by the key '%s'", key.name()));
            return;
        });
    }
    
    default <V> V get(final String key) {
        return this.optional(key).map(value -> value).orElseThrow(() -> {
            new NullPointerException(String.format("There is no object in the registry identified by the key '%s'", key));
            return;
        });
    }
    
    default <V> V get(final CloudKeyHolder<V> keyHolder) {
        return this.get(keyHolder.key());
    }
    
    boolean contains(final CloudKey<?> key);
    
    default boolean contains(final String key) {
        return this.contains(CloudKey.of(key));
    }
    
    default boolean contains(final CloudKeyHolder<?> keyHolder) {
        return this.contains(keyHolder.key());
    }
    
    Map<CloudKey<?>, ?> all();
}
