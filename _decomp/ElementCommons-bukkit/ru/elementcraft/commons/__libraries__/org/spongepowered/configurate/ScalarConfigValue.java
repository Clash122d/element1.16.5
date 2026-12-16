// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;
import java.util.Collection;
import java.util.Collections;

final class ScalarConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> implements ConfigValue<N, A>
{
    private final A holder;
    private volatile Object value;
    
    ScalarConfigValue(final A holder) {
        this.holder = holder;
    }
    
    @Override
    public Object get() {
        return this.value;
    }
    
    @Override
    public void set(final Object value) {
        if (value != null && !this.holder.options().acceptsType(value.getClass())) {
            throw new IllegalArgumentException("Configuration does not accept objects of type " + value.getClass());
        }
        this.value = value;
    }
    
    @Override
    public A putChild(final Object key, final A value) {
        return null;
    }
    
    @Override
    public A putChildIfAbsent(final Object key, final A value) {
        return null;
    }
    
    @Override
    public A child(final Object key) {
        return null;
    }
    
    @Override
    public Iterable<A> iterateChildren() {
        return (Iterable<A>)Collections.emptySet();
    }
    
    @Override
    public ScalarConfigValue<N, A> copy(final A holder) {
        final ScalarConfigValue<N, A> copy = new ScalarConfigValue<N, A>(holder);
        copy.value = this.value;
        return copy;
    }
    
    @Override
    public boolean isEmpty() {
        final Object value = this.value;
        return (value instanceof String && ((String)value).isEmpty()) || (value instanceof Collection && ((Collection)value).isEmpty());
    }
    
    @Override
    public void clear() {
        this.value = null;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScalarConfigValue)) {
            return false;
        }
        final ScalarConfigValue<?, ?> that = (ScalarConfigValue<?, ?>)other;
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
