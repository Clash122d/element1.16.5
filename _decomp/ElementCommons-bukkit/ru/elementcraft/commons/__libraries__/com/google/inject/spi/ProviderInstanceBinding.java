// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface ProviderInstanceBinding<T> extends Binding<T>, HasDependencies
{
    @Deprecated
    Provider<? extends T> getProviderInstance();
    
    ru.elementcraft.commons.__libraries__.jakarta.inject.Provider<? extends T> getUserSuppliedProvider();
    
    Set<InjectionPoint> getInjectionPoints();
}
