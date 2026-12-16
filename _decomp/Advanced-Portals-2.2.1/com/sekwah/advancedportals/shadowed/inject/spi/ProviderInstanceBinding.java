// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Provider;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ProviderInstanceBinding<T> extends Binding<T>, HasDependencies
{
    @Deprecated
    Provider<? extends T> getProviderInstance();
    
    com.sekwah.advancedportals.shadowed.javax.inject.Provider<? extends T> getUserSuppliedProvider();
    
    Set<InjectionPoint> getInjectionPoints();
}
