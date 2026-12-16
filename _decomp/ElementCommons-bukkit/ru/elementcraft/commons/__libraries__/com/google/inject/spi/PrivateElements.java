// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import java.util.List;

public interface PrivateElements extends Element
{
    List<Element> getElements();
    
    Injector getInjector();
    
    Set<Key<?>> getExposedKeys();
    
    Object getExposedSource(final Key<?> key);
}
