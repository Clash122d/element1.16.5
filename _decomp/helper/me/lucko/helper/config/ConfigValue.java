// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import java.util.Iterator;

abstract class ConfigValue
{
    protected final SimpleConfigurationNode holder;
    
    protected ConfigValue(final SimpleConfigurationNode holder) {
        this.holder = holder;
    }
    
    abstract ValueType getType();
    
    abstract Object getValue();
    
    abstract void setValue(final Object value);
    
    abstract SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value);
    
    abstract SimpleConfigurationNode putChildIfAbsent(final Object key, final SimpleConfigurationNode value);
    
    abstract SimpleConfigurationNode getChild(final Object key);
    
    abstract Iterable<SimpleConfigurationNode> iterateChildren();
    
    abstract ConfigValue copy(final SimpleConfigurationNode holder);
    
    abstract boolean isEmpty();
    
    void clear() {
        final Iterator<SimpleConfigurationNode> it = this.iterateChildren().iterator();
        while (it.hasNext()) {
            final SimpleConfigurationNode node = it.next();
            node.attached = false;
            it.remove();
            if (node.getParentEnsureAttached().equals(this.holder)) {
                node.clear();
            }
        }
    }
}
