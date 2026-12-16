// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reference;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive.Publisher;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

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
