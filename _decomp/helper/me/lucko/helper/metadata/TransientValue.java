// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import javax.annotation.Nullable;

public interface TransientValue<T>
{
    @Nullable
    T getOrNull();
    
    boolean shouldExpire();
}
