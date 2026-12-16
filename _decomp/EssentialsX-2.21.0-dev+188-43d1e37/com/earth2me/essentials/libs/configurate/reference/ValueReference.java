// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.reference;

import java.util.function.Function;
import com.earth2me.essentials.libs.configurate.reactive.Publisher;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;

public interface ValueReference<T, N extends ConfigurationNode> extends Publisher<T>
{
    T get();
    
    boolean set(final T value);
    
    boolean setAndSave(final T value);
    
    Publisher<Boolean> setAndSaveAsync(final T value);
    
    boolean update(final Function<T, ? extends T> action);
    
    Publisher<Boolean> updateAsync(final Function<T, ? extends T> action);
    
    N node();
}
