// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface InstanceBinding<T> extends Binding<T>, HasDependencies
{
    T getInstance();
    
    Set<InjectionPoint> getInjectionPoints();
}
