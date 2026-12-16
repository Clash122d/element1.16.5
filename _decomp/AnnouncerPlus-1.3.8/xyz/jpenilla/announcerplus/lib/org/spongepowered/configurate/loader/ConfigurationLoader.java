// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.loader;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.reference.ConfigurationReference;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationOptions;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurateException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNodeFactory;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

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
