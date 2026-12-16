// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.loader;

import us.ajg0702.leaderboards.libs.configurate.reference.ConfigurationReference;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationOptions;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNodeFactory;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNode;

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
