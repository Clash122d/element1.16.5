// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.loader;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reference.ConfigurationReference;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNodeFactory;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

public interface ConfigurationLoader<N extends ConfigurationNode> extends ConfigurationNodeFactory<N>
{
    default N load() throws ConfigurateException {
        return this.load(this.defaultOptions());
    }
    
    N load(final ConfigurationOptions options) throws ConfigurateException;
    
    ConfigurationReference<N> loadToReference() throws ConfigurateException;
    
    void save(final ConfigurationNode node) throws ConfigurateException;
    
    default boolean canLoad() {
        return true;
    }
    
    default boolean canSave() {
        return true;
    }
}
