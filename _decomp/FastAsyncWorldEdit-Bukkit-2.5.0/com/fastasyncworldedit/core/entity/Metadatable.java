// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.entity;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;

public interface Metadatable
{
    void setMeta(final String key, final Object value);
    
     <T> T getAndSetMeta(final String key, final T value);
    
    boolean hasMeta();
    
     <V> V getMeta(final String key);
    
    @Nonnull
    default <V> V getMeta(final String key, @Nonnull final V defaultValue) {
        final V value = this.getMeta(key);
        return (value == null) ? defaultValue : value;
    }
    
    @Nullable
     <V> V deleteMeta(final String key);
    
    public static final class METADATA_KEYS
    {
        public static final String ANVIL_CLIPBOARD = "anvil-clipboard";
        public static final String ROLLBACK = "rollback";
    }
}
