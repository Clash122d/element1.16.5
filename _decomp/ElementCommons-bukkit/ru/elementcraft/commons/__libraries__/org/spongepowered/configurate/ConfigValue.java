// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

interface ConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>>
{
    Object get();
    
    void set(final Object value);
    
    A putChild(final Object key, final A value);
    
    A putChildIfAbsent(final Object key, final A value);
    
    A child(final Object key);
    
    Iterable<A> iterateChildren();
    
    ConfigValue<N, A> copy(final A holder);
    
    boolean isEmpty();
    
    void clear();
}
