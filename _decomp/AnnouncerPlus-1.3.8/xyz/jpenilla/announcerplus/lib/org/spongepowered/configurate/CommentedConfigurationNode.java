// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.CheckedConsumer;

public interface CommentedConfigurationNode extends CommentedConfigurationNodeIntermediary<CommentedConfigurationNode>
{
    default ConfigurationNodeFactory<CommentedConfigurationNode> factory() {
        return CommentedConfigurationNode::root;
    }
    
    default CommentedConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    default <E extends Exception> CommentedConfigurationNode root(final CheckedConsumer<? super CommentedConfigurationNode, E> action) throws E, Exception {
        return root().act(action);
    }
    
    default CommentedConfigurationNode root(final ConfigurationOptions options) {
        return new CommentedConfigurationNodeImpl(null, null, options);
    }
    
    default <E extends Exception> CommentedConfigurationNode root(final ConfigurationOptions options, final CheckedConsumer<? super CommentedConfigurationNode, E> action) throws E, Exception {
        return root(options).act(action);
    }
}
