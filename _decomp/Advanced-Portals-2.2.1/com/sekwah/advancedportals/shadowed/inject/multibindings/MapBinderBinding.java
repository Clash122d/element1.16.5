// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.multibindings;

import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.Map;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Key;

public interface MapBinderBinding<T>
{
    Key<T> getMapKey();
    
    Set<Key<?>> getAlternateMapKeys();
    
    TypeLiteral<?> getKeyTypeLiteral();
    
    TypeLiteral<?> getValueTypeLiteral();
    
    List<Map.Entry<?, Binding<?>>> getEntries();
    
    List<Map.Entry<?, Binding<?>>> getEntries(final Iterable<? extends Element> p0);
    
    boolean permitsDuplicates();
    
    boolean containsElement(final Element p0);
}
