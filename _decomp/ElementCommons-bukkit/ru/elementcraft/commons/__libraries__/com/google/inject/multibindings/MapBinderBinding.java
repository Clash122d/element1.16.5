// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;

public interface MapBinderBinding<T>
{
    Key<T> getMapKey();
    
    Set<Key<?>> getAlternateMapKeys();
    
    TypeLiteral<?> getKeyTypeLiteral();
    
    TypeLiteral<?> getValueTypeLiteral();
    
    List<Map.Entry<?, Binding<?>>> getEntries();
    
    List<Map.Entry<?, Binding<?>>> getEntries(final Iterable<? extends Element> elements);
    
    boolean permitsDuplicates();
    
    boolean containsElement(final Element element);
}
