// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface InstanceBinding<T> extends Binding<T>, HasDependencies
{
    T getInstance();
    
    Set<InjectionPoint> getInjectionPoints();
}
