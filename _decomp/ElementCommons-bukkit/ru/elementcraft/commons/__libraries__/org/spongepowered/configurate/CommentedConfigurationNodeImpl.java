// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

class CommentedConfigurationNodeImpl extends AbstractCommentedConfigurationNode<CommentedConfigurationNode, CommentedConfigurationNodeImpl> implements CommentedConfigurationNode
{
    protected CommentedConfigurationNodeImpl(final Object path, final CommentedConfigurationNodeImpl parent, final ConfigurationOptions options) {
        super(path, parent, options);
    }
    
    protected CommentedConfigurationNodeImpl(final CommentedConfigurationNodeImpl parent, final CommentedConfigurationNodeImpl copyOf) {
        super(parent, copyOf);
    }
    
    @Override
    protected CommentedConfigurationNodeImpl createNode(final Object path) {
        return new CommentedConfigurationNodeImpl(path, this, this.options());
    }
    
    @Override
    protected CommentedConfigurationNodeImpl copy(final CommentedConfigurationNodeImpl parent) {
        final CommentedConfigurationNodeImpl copy = new CommentedConfigurationNodeImpl(parent, this);
        CommentedConfigurationNodeImpl.COMMENT_UPDATER.set(copy, this.comment);
        return copy;
    }
    
    @Override
    public CommentedConfigurationNodeImpl self() {
        return this;
    }
    
    @Override
    protected CommentedConfigurationNodeImpl implSelf() {
        return this;
    }
    
    @Override
    public String toString() {
        return "CommentedConfigurationNodeImpl{super=" + super.toString() + ", comment=" + this.comment + '}';
    }
}
