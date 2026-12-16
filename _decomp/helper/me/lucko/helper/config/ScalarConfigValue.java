// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

class ScalarConfigValue extends ConfigValue
{
    private volatile Object value;
    
    ScalarConfigValue(final SimpleConfigurationNode holder) {
        super(holder);
    }
    
    @Override
    ValueType getType() {
        return ValueType.SCALAR;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public void setValue(final Object value) {
        if (!this.holder.getOptions().acceptsType(Objects.requireNonNull(value).getClass())) {
            throw new IllegalArgumentException("Configuration does not accept objects of type " + value.getClass());
        }
        this.value = value;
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
    ScalarConfigValue copy(final SimpleConfigurationNode holder) {
        final ScalarConfigValue copy = new ScalarConfigValue(holder);
        copy.value = this.value;
        return copy;
    }
    
    @Override
    boolean isEmpty() {
        final Object value = this.value;
        return (value instanceof String && ((String)value).isEmpty()) || (value instanceof Collection && ((Collection)value).isEmpty());
    }
    
    public void clear() {
        this.value = null;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ScalarConfigValue that = (ScalarConfigValue)o;
        return Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return 7 + Objects.hashCode(this.value);
    }
    
    @Override
    public String toString() {
        return "ScalarConfigValue{value=" + this.value + '}';
    }
}
