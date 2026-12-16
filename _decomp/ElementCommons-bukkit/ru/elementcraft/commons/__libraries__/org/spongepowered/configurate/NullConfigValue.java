// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Collections;

final class NullConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> implements ConfigValue<N, A>
{
    private static final NullConfigValue INSTANCE;
    
    static <N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> NullConfigValue<N, A> instance() {
        return NullConfigValue.INSTANCE;
    }
    
    private NullConfigValue() {
    }
    
    @Override
    public Object get() {
        return null;
    }
    
    @Override
    public void set(final Object value) {
        throw new UnsupportedOperationException("Value should be changed from null type before setting value");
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
    public NullConfigValue<N, A> copy(final A holder) {
        return instance();
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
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
