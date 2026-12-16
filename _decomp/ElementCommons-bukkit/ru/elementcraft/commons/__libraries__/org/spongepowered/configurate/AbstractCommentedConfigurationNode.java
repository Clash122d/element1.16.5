// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

abstract class AbstractCommentedConfigurationNode<N extends CommentedConfigurationNodeIntermediary<N>, A extends AbstractCommentedConfigurationNode<N, A>> extends AbstractConfigurationNode<N, A> implements CommentedConfigurationNodeIntermediary<N>
{
    protected static final AtomicReferenceFieldUpdater<AbstractCommentedConfigurationNode, String> COMMENT_UPDATER;
    protected volatile String comment;
    
    protected AbstractCommentedConfigurationNode(final A parent, final A copyOf) {
        super(parent, copyOf);
    }
    
    protected AbstractCommentedConfigurationNode(final Object key, final A parent, final ConfigurationOptions options) {
        super(key, parent, options);
    }
    
    @Override
    public String comment() {
        return this.comment;
    }
    
    @Override
    public N comment(final String comment) {
        if (!Objects.equals(AbstractCommentedConfigurationNode.COMMENT_UPDATER.getAndSet(this, comment), comment)) {
            this.attachIfNecessary();
        }
        return this.self();
    }
    
    @Override
    public N commentIfAbsent(final String comment) {
        if (AbstractCommentedConfigurationNode.COMMENT_UPDATER.compareAndSet(this, null, comment)) {
            this.attachIfNecessary();
        }
        return this.self();
    }
    
    @Override
    public N from(final ConfigurationNode that) {
        if (that instanceof CommentedConfigurationNodeIntermediary) {
            final String otherComment = ((CommentedConfigurationNodeIntermediary)that).comment();
            if (otherComment != null) {
                this.comment(otherComment);
            }
        }
        return super.from(that);
    }
    
    @Override
    public N mergeFrom(final ConfigurationNode other) {
        if (other instanceof CommentedConfigurationNodeIntermediary) {
            final String otherComment = ((CommentedConfigurationNodeIntermediary)other).comment();
            if (otherComment != null) {
                this.commentIfAbsent(otherComment);
            }
        }
        return super.mergeFrom(other);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbstractCommentedConfigurationNode)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final AbstractCommentedConfigurationNode<?, ?> that = (AbstractCommentedConfigurationNode<?, ?>)o;
        return Objects.equals(this.comment, that.comment);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.comment);
        return result;
    }
    
    static {
        COMMENT_UPDATER = AtomicReferenceFieldUpdater.newUpdater(AbstractCommentedConfigurationNode.class, String.class, "comment");
    }
}
