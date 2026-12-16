// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.multibindings;

import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Key;

public interface MultibinderBinding<T>
{
    Key<T> getSetKey();
    
    Set<Key<?>> getAlternateSetKeys();
    
    TypeLiteral<?> getElementTypeLiteral();
    
    List<Binding<?>> getElements();
    
    boolean permitsDuplicates();
    
    boolean containsElement(final Element p0);
}
