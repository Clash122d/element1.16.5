// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Map;

class BindingCollector
{
    private final Map<Key<?>, TypeLiteral<?>> bindings;
    
    BindingCollector() {
        this.bindings = (Map<Key<?>, TypeLiteral<?>>)Maps.newHashMap();
    }
    
    public BindingCollector addBinding(final Key<?> key, final TypeLiteral<?> target) {
        if (this.bindings.containsKey(key)) {
            throw new ConfigurationException(ImmutableSet.of(new Message("Only one implementation can be specified for " + key)));
        }
        this.bindings.put(key, target);
        return this;
    }
    
    public Map<Key<?>, TypeLiteral<?>> getBindings() {
        return Collections.unmodifiableMap((Map<? extends Key<?>, ? extends TypeLiteral<?>>)this.bindings);
    }
    
    @Override
    public int hashCode() {
        return this.bindings.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof BindingCollector && this.bindings.equals(((BindingCollector)obj).bindings);
    }
}
