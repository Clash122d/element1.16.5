// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import me.lucko.helper.config.ConfigurationNode;
import java.util.function.Function;
import me.lucko.helper.config.reactive.Publisher;

public interface ValueReference<T> extends Publisher<T>
{
    T get();
    
    boolean set(final T value);
    
    boolean setAndSave(final T value);
    
    Publisher<Boolean> setAndSaveAsync(final T value);
    
    boolean update(final Function<T, ? extends T> action);
    
    Publisher<Boolean> updateAsync(final Function<T, ? extends T> action);
    
    ConfigurationNode getNode();
}
