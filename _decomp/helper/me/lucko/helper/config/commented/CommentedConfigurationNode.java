// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.commented;

import java.util.Map;
import java.util.List;
import java.util.Optional;
import me.lucko.helper.config.SimpleConfigurationNode;
import java.util.function.Consumer;
import me.lucko.helper.config.ConfigurationOptions;
import me.lucko.helper.config.ConfigurationNode;

public interface CommentedConfigurationNode extends ConfigurationNode
{
    default CommentedConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    default CommentedConfigurationNode root(final Consumer<? super CommentedConfigurationNode> action) {
        return root(ConfigurationOptions.defaults(), action);
    }
    
    default CommentedConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleCommentedConfigurationNode(null, null, options);
    }
    
    default CommentedConfigurationNode root(final ConfigurationOptions options, final Consumer<? super CommentedConfigurationNode> action) {
        final CommentedConfigurationNode ret = root(options);
        action.accept(ret);
        return ret;
    }
    
    Optional<String> getComment();
    
    CommentedConfigurationNode setComment(final String comment);
    
    default CommentedConfigurationNode setCommentIfAbsent(final String comment) {
        if (!this.getComment().isPresent()) {
            this.setComment(comment);
        }
        return this;
    }
    
    CommentedConfigurationNode getParent();
    
    List<? extends CommentedConfigurationNode> getChildrenList();
    
    Map<Object, ? extends CommentedConfigurationNode> getChildrenMap();
    
    CommentedConfigurationNode setValue(final Object value);
    
    CommentedConfigurationNode mergeValuesFrom(final ConfigurationNode other);
    
    @Deprecated
    CommentedConfigurationNode getAppendedNode();
    
    default CommentedConfigurationNode appendListNode() {
        return this.getAppendedNode();
    }
    
    CommentedConfigurationNode getNode(final Object... path);
    
    CommentedConfigurationNode copy();
    
    default CommentedConfigurationNode act(final Consumer<? super ConfigurationNode> action) {
        action.accept(this);
        return this;
    }
}
