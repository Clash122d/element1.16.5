// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.interfaces;

import javax.annotation.Nonnull;
import com.google.common.reflect.TypeToken;

public interface TypeAware<T>
{
    @Nonnull
    TypeToken<T> getType();
}
