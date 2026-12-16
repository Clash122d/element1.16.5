// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;

public class MapProxyFactory implements ProxyFactory
{
    private String entityName;
    
    @Override
    public void postInstantiate(final String entityName, final Class<?> persistentClass, final Set<Class<?>> interfaces, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType) {
        this.entityName = entityName;
    }
    
    @Override
    public HibernateProxy getProxy(final Object id, final SharedSessionContractImplementor session) {
        return new MapProxy(new MapLazyInitializer(this.entityName, id, session));
    }
}
