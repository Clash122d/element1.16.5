// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Key;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Injector;
import java.util.List;

public interface PrivateElements extends Element
{
    List<Element> getElements();
    
    Injector getInjector();
    
    Set<Key<?>> getExposedKeys();
    
    Object getExposedSource(final Key<?> p0);
}
