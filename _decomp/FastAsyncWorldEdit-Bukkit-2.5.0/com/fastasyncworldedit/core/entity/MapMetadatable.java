// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.entity;

import javax.annotation.Nonnull;
import java.util.Map;

public interface MapMetadatable extends Metadatable
{
    Map<String, Object> getRawMeta();
    
    default void setMeta(final String key, final Object value) {
        this.getRawMeta().put(key, value);
    }
    
    default <T> T getAndSetMeta(final String key, final T value) {
        return (T)this.getRawMeta().put(key, value);
    }
    
    default boolean hasMeta() {
        return !this.getRawMeta().isEmpty();
    }
    
    default Object putIfAbsent(final String key, final Object value) {
        return this.getRawMeta().putIfAbsent(key, value);
    }
    
    default <V> V getMeta(final String key) {
        return (V)this.getRawMeta().get(key);
    }
    
    @Nonnull
    default <V> V getMeta(final String key, @Nonnull final V def) {
        final V value = (V)this.getRawMeta().get(key);
        return (value == null) ? def : value;
    }
    
    default <V> V deleteMeta(final String key) {
        return (V)this.getRawMeta().remove(key);
    }
}
