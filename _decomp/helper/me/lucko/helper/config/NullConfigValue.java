// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import java.util.Collections;

class NullConfigValue extends ConfigValue
{
    private static final NullConfigValue INSTANCE;
    
    static NullConfigValue instance() {
        return NullConfigValue.INSTANCE;
    }
    
    private NullConfigValue() {
        super(null);
    }
    
    @Override
    ValueType getType() {
        return ValueType.NULL;
    }
    
    public Object getValue() {
        return null;
    }
    
    public void setValue(final Object value) {
    }
    
    @Override
    SimpleConfigurationNode putChild(final Object key, final SimpleConfigurationNode value) {
        return null;
    }
    
    @Override
    SimpleConfigurationNode putChildIfAbsent(final Object key, final SimpleConfigurationNode value) {
        return null;
    }
    
    public SimpleConfigurationNode getChild(final Object key) {
        return null;
    }
    
    public Iterable<SimpleConfigurationNode> iterateChildren() {
        return (Iterable<SimpleConfigurationNode>)Collections.emptySet();
    }
    
    @Override
    NullConfigValue copy(final SimpleConfigurationNode holder) {
        return instance();
    }
    
    @Override
    boolean isEmpty() {
        return true;
    }
    
    public void clear() {
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof NullConfigValue;
    }
    
    @Override
    public int hashCode() {
        return 1009;
    }
    
    @Override
    public String toString() {
        return "NullConfigValue{}";
    }
    
    static {
        INSTANCE = new NullConfigValue();
    }
}
