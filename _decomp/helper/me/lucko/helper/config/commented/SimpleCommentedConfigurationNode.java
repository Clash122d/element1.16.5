// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.commented;

import java.util.Map;
import java.util.List;
import me.lucko.helper.config.ConfigurationNode;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Optional;
import me.lucko.helper.config.ConfigurationOptions;
import java.util.concurrent.atomic.AtomicReference;
import me.lucko.helper.config.SimpleConfigurationNode;

public class SimpleCommentedConfigurationNode extends SimpleConfigurationNode implements CommentedConfigurationNode
{
    private final AtomicReference<String> comment;
    
    @Deprecated
    public static SimpleCommentedConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    @Deprecated
    public static SimpleCommentedConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleCommentedConfigurationNode(null, null, options);
    }
    
    protected SimpleCommentedConfigurationNode(final Object path, final SimpleConfigurationNode parent, final ConfigurationOptions options) {
        super(path, parent, options);
        this.comment = new AtomicReference<String>();
    }
    
    protected SimpleCommentedConfigurationNode(final SimpleConfigurationNode parent, final SimpleConfigurationNode copyOf) {
        super(parent, copyOf);
        this.comment = new AtomicReference<String>();
    }
    
    @Override
    public Optional<String> getComment() {
        return Optional.ofNullable(this.comment.get());
    }
    
    @Override
    public SimpleCommentedConfigurationNode setComment(final String comment) {
        if (!Objects.equals(this.comment.getAndSet(comment), comment)) {
            this.attachIfNecessary();
        }
        return this;
    }
    
    @Override
    public CommentedConfigurationNode setCommentIfAbsent(final String comment) {
        if (this.comment.compareAndSet(null, comment)) {
            this.attachIfNecessary();
        }
        return this;
    }
    
    @Override
    public SimpleCommentedConfigurationNode getParent() {
        return (SimpleCommentedConfigurationNode)super.getParent();
    }
    
    @Override
    protected SimpleCommentedConfigurationNode createNode(final Object path) {
        return new SimpleCommentedConfigurationNode(path, this, this.getOptions());
    }
    
    @Override
    public SimpleCommentedConfigurationNode setValue(final Object value) {
        if (value instanceof CommentedConfigurationNode) {
            ((CommentedConfigurationNode)value).getComment().ifPresent(this::setComment);
        }
        return (SimpleCommentedConfigurationNode)super.setValue(value);
    }
    
    @Override
    public SimpleCommentedConfigurationNode mergeValuesFrom(final ConfigurationNode other) {
        if (other instanceof CommentedConfigurationNode) {
            final Optional<String> otherComment = ((CommentedConfigurationNode)other).getComment();
            otherComment.ifPresent(this::setCommentIfAbsent);
        }
        return (SimpleCommentedConfigurationNode)super.mergeValuesFrom(other);
    }
    
    @Override
    public SimpleCommentedConfigurationNode getNode(final Object... path) {
        return (SimpleCommentedConfigurationNode)super.getNode(path);
    }
    
    @Override
    public List<? extends SimpleCommentedConfigurationNode> getChildrenList() {
        return (List<? extends SimpleCommentedConfigurationNode>)super.getChildrenList();
    }
    
    @Override
    public Map<Object, ? extends SimpleCommentedConfigurationNode> getChildrenMap() {
        return (Map<Object, ? extends SimpleCommentedConfigurationNode>)super.getChildrenMap();
    }
    
    @Deprecated
    @Override
    public SimpleCommentedConfigurationNode getAppendedNode() {
        return (SimpleCommentedConfigurationNode)super.getAppendedNode();
    }
    
    @Override
    public SimpleCommentedConfigurationNode appendListNode() {
        return (SimpleCommentedConfigurationNode)super.appendListNode();
    }
    
    @Override
    public SimpleCommentedConfigurationNode copy() {
        return this.copy(null);
    }
    
    @Override
    protected SimpleCommentedConfigurationNode copy(final SimpleConfigurationNode parent) {
        final SimpleCommentedConfigurationNode copy = new SimpleCommentedConfigurationNode(parent, this);
        copy.comment.set(this.comment.get());
        return copy;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SimpleCommentedConfigurationNode)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final SimpleCommentedConfigurationNode that = (SimpleCommentedConfigurationNode)o;
        return Objects.equals(this.comment.get(), that.comment.get());
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.comment.get());
        return result;
    }
    
    @Override
    public String toString() {
        return "SimpleCommentedConfigurationNode{super=" + super.toString() + ", comment=" + this.comment.get() + '}';
    }
}
