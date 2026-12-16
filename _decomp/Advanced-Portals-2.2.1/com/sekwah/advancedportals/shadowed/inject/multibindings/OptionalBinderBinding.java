// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.multibindings;

import com.sekwah.advancedportals.shadowed.inject.spi.Element;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Key;

public interface OptionalBinderBinding<T>
{
    Key<T> getKey();
    
    Set<Key<?>> getAlternateKeys();
    
    Binding<?> getDefaultBinding();
    
    Binding<?> getActualBinding();
    
    boolean containsElement(final Element p0);
}
