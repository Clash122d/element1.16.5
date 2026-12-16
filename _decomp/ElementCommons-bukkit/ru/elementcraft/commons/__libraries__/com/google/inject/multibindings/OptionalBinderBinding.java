// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

public interface OptionalBinderBinding<T>
{
    Key<T> getKey();
    
    Set<Key<?>> getAlternateKeys();
    
    Binding<?> getDefaultBinding();
    
    Binding<?> getActualBinding();
    
    boolean containsElement(final Element element);
}
