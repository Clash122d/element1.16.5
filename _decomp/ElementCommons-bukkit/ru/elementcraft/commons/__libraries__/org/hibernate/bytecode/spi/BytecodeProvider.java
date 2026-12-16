// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.Enhancer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@JavaServiceLoadable
public interface BytecodeProvider extends Service
{
    ProxyFactoryFactory getProxyFactoryFactory();
    
    @Deprecated(forRemoval = true)
    ReflectionOptimizer getReflectionOptimizer(final Class p0, final String[] p1, final String[] p2, final Class[] p3);
    
    ReflectionOptimizer getReflectionOptimizer(final Class<?> p0, final Map<String, PropertyAccess> p1);
    
    Enhancer getEnhancer(final EnhancementContext p0);
    
    default void resetCaches() {
    }
}
