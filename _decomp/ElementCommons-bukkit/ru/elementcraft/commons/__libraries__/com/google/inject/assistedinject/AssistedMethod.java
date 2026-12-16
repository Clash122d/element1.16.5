// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Dependency;
import java.util.Set;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.reflect.Method;

public interface AssistedMethod
{
    Method getFactoryMethod();
    
    TypeLiteral<?> getImplementationType();
    
    Constructor<?> getImplementationConstructor();
    
    Set<Dependency<?>> getDependencies();
}
