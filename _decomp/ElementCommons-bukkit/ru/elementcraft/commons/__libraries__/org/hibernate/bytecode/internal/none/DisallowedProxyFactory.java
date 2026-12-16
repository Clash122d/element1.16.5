// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.none;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;

final class DisallowedProxyFactory implements ProxyFactory
{
    static final DisallowedProxyFactory INSTANCE;
    
    @Override
    public void postInstantiate(final String entityName, final Class<?> persistentClass, final Set<Class<?>> interfaces, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType) {
    }
    
    @Override
    public HibernateProxy getProxy(final Object id, final SharedSessionContractImplementor session) throws HibernateException {
        throw new HibernateException("Generation of HibernateProxy instances at runtime is not allowed when the configured BytecodeProvider is 'none'; your model requires a more advanced BytecodeProvider to be enabled.");
    }
    
    static {
        INSTANCE = new DisallowedProxyFactory();
    }
}
