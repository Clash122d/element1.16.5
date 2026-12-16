// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.none;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.Enhancer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.EnhancementContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;

public final class BytecodeProviderImpl implements BytecodeProvider
{
    @Override
    public ProxyFactoryFactory getProxyFactoryFactory() {
        return new NoProxyFactoryFactory();
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer(final Class clazz, final String[] getterNames, final String[] setterNames, final Class[] types) {
        throw new HibernateException("Using the ReflectionOptimizer is not possible when the configured BytecodeProvider is 'none'. Use a different BytecodeProvider");
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer(final Class<?> clazz, final Map<String, PropertyAccess> propertyAccessMap) {
        return null;
    }
    
    @Override
    public Enhancer getEnhancer(final EnhancementContext enhancementContext) {
        return null;
    }
}
