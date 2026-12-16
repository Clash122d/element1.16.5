// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

public interface MultibinderBinding<T>
{
    Key<T> getSetKey();
    
    Set<Key<?>> getAlternateSetKeys();
    
    TypeLiteral<?> getElementTypeLiteral();
    
    List<Binding<?>> getElements();
    
    boolean permitsDuplicates();
    
    boolean containsElement(final Element element);
}
