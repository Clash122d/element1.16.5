// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.data;

import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.util.IdHolder;

public interface StructuredData<T> extends IdHolder
{
    default <T> StructuredData<T> of(final StructuredDataKey<T> key, final T value, final int id) {
        return new FilledStructuredData<T>(key, value, id);
    }
    
    default <T> StructuredData<T> empty(final StructuredDataKey<T> key, final int id) {
        return new EmptyStructuredData<T>(key, id);
    }
    
    T value();
    
    void setValue(final T p0);
    
    void setId(final int p0);
    
    StructuredDataKey<T> key();
    
    default boolean isPresent() {
        return !this.isEmpty();
    }
    
    boolean isEmpty();
    
    void write(final ByteBuf p0);
}
