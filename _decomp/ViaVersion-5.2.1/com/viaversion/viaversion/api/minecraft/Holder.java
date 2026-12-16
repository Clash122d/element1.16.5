// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;

public interface Holder<T>
{
    default <T> Holder<T> of(final int id) {
        return new IdHolder<T>(id);
    }
    
    default <T> Holder<T> of(final T value) {
        return new ValueHolder<T>(value);
    }
    
    boolean isDirect();
    
    boolean hasId();
    
    T value();
    
    int id();
    
    Holder<T> updateId(final Int2IntFunction p0);
}
