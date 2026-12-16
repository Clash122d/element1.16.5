// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate;

class BasicConfigurationNodeImpl extends AbstractConfigurationNode<BasicConfigurationNode, BasicConfigurationNodeImpl> implements BasicConfigurationNode
{
    protected BasicConfigurationNodeImpl(final Object key, final BasicConfigurationNodeImpl parent, final ConfigurationOptions options) {
        super(key, parent, options);
    }
    
    protected BasicConfigurationNodeImpl(final BasicConfigurationNodeImpl parent, final BasicConfigurationNodeImpl copyOf) {
        super(parent, copyOf);
    }
    
    @Override
    protected BasicConfigurationNodeImpl copy(final BasicConfigurationNodeImpl parent) {
        return new BasicConfigurationNodeImpl(parent, this);
    }
    
    @Override
    public BasicConfigurationNodeImpl self() {
        return this;
    }
    
    @Override
    protected BasicConfigurationNodeImpl implSelf() {
        return this;
    }
    
    @Override
    protected BasicConfigurationNodeImpl createNode(final Object path) {
        return new BasicConfigurationNodeImpl(path, this, this.options());
    }
}
