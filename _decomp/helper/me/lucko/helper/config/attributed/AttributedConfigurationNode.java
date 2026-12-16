// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.attributed;

import me.lucko.helper.config.ConfigurationNode;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import me.lucko.helper.config.SimpleConfigurationNode;
import java.util.function.Consumer;
import me.lucko.helper.config.ConfigurationOptions;
import me.lucko.helper.config.commented.CommentedConfigurationNode;

public interface AttributedConfigurationNode extends CommentedConfigurationNode
{
    default AttributedConfigurationNode root() {
        return root("root", ConfigurationOptions.defaults());
    }
    
    default AttributedConfigurationNode root(final Consumer<? super AttributedConfigurationNode> action) {
        return root("root", action);
    }
    
    default AttributedConfigurationNode root(final String tagName) {
        return root(tagName, ConfigurationOptions.defaults());
    }
    
    default AttributedConfigurationNode root(final String tagName, final Consumer<? super AttributedConfigurationNode> action) {
        return root(tagName, ConfigurationOptions.defaults(), action);
    }
    
    default AttributedConfigurationNode root(final String tagName, final ConfigurationOptions options) {
        return new SimpleAttributedConfigurationNode(tagName, null, null, options);
    }
    
    default AttributedConfigurationNode root(final String tagName, final ConfigurationOptions options, final Consumer<? super AttributedConfigurationNode> action) {
        final AttributedConfigurationNode ret = root(tagName, options);
        action.accept(ret);
        return ret;
    }
    
    String getTagName();
    
    AttributedConfigurationNode setTagName(final String name);
    
    AttributedConfigurationNode addAttribute(final String name, final String value);
    
    AttributedConfigurationNode removeAttribute(final String name);
    
    AttributedConfigurationNode setAttributes(final Map<String, String> attributes);
    
    boolean hasAttributes();
    
    String getAttribute(final String name);
    
    Map<String, String> getAttributes();
    
    default Optional<String> getComment() {
        return Optional.empty();
    }
    
    AttributedConfigurationNode getParent();
    
    List<? extends AttributedConfigurationNode> getChildrenList();
    
    Map<Object, ? extends AttributedConfigurationNode> getChildrenMap();
    
    default AttributedConfigurationNode setComment(final String value) {
        return this;
    }
    
    AttributedConfigurationNode setValue(final Object value);
    
    AttributedConfigurationNode mergeValuesFrom(final ConfigurationNode other);
    
    @Deprecated
    AttributedConfigurationNode getAppendedNode();
    
    default AttributedConfigurationNode appendListNode() {
        return this.getAppendedNode();
    }
    
    AttributedConfigurationNode getNode(final Object... path);
    
    AttributedConfigurationNode copy();
    
    default AttributedConfigurationNode act(final Consumer<? super ConfigurationNode> action) {
        action.accept(this);
        return this;
    }
}
