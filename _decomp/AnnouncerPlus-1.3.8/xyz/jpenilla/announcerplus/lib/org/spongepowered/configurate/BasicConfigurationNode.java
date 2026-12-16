// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.CheckedConsumer;

public interface BasicConfigurationNode extends ScopedConfigurationNode<BasicConfigurationNode>
{
    default ConfigurationNodeFactory<BasicConfigurationNode> factory() {
        return BasicConfigurationNode::root;
    }
    
    default BasicConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    default <E extends Exception> BasicConfigurationNode root(final CheckedConsumer<? super BasicConfigurationNode, E> maker) throws E, Exception {
        return root().act(maker);
    }
    
    default BasicConfigurationNode root(final ConfigurationOptions options) {
        return new BasicConfigurationNodeImpl(null, null, options);
    }
    
    default <E extends Exception> BasicConfigurationNode root(final ConfigurationOptions options, final CheckedConsumer<? super BasicConfigurationNode, E> maker) throws E, Exception {
        return root(options).act(maker);
    }
}
