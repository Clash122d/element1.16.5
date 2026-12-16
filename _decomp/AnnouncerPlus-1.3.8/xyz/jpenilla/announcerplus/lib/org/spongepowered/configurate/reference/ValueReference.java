// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reference;

import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reactive.Publisher;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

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
