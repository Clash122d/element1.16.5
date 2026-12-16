// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.loader;

import me.lucko.helper.config.reference.ConfigurationReference;
import java.io.IOException;
import me.lucko.helper.config.ConfigurationOptions;
import me.lucko.helper.config.ConfigurationNode;

public interface ConfigurationLoader<NodeType extends ConfigurationNode>
{
    ConfigurationOptions getDefaultOptions();
    
    default NodeType load() throws IOException {
        return this.load(this.getDefaultOptions());
    }
    
    default ConfigurationReference<NodeType> loadToReference() throws IOException {
        return ConfigurationReference.createFixed((ConfigurationLoader<? extends NodeType>)this);
    }
    
    NodeType load(final ConfigurationOptions options) throws IOException;
    
    void save(final ConfigurationNode node) throws IOException;
    
    default NodeType createEmptyNode() {
        return this.createEmptyNode(this.getDefaultOptions());
    }
    
    NodeType createEmptyNode(final ConfigurationOptions options);
    
    default boolean canLoad() {
        return true;
    }
    
    default boolean canSave() {
        return true;
    }
}
