// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key;

import java.util.function.Function;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface MutableCloudKeyContainer extends CloudKeyContainer
{
     <V> void store(final CloudKey<V> key, final V value);
    
     <V> void store(final String key, final V value);
    
    default <V> void store(final CloudKeyHolder<V> keyHolder, final V value) {
        this.store(keyHolder.key(), value);
    }
    
    void remove(final CloudKey<?> key);
    
    default void remove(final String key) {
        this.remove(CloudKey.of(key));
    }
    
    default void remove(final CloudKeyHolder<?> keyHolder) {
        this.remove(keyHolder.key());
    }
    
    default <V> void set(final CloudKey<V> key, final V value) {
        if (value == null) {
            this.remove(key);
        }
        else {
            this.store((CloudKey<Object>)key, value);
        }
    }
    
    default <V> void set(final String key, final V value) {
        if (value == null) {
            this.remove(key);
        }
        else {
            this.store(key, (Object)value);
        }
    }
    
    default <V> void set(final CloudKeyHolder<V> keyHolder, final V value) {
        if (value == null) {
            this.remove(keyHolder);
        }
        else {
            this.store((CloudKeyHolder<Object>)keyHolder, value);
        }
    }
    
     <V> V computeIfAbsent(final CloudKey<V> key, final Function<CloudKey<V>, V> defaultFunction);
    
    default <V> V computeIfAbsent(final CloudKeyHolder<V> keyHolder, final Function<CloudKey<V>, V> defaultFunction) {
        return this.computeIfAbsent(keyHolder.key(), defaultFunction);
    }
}
