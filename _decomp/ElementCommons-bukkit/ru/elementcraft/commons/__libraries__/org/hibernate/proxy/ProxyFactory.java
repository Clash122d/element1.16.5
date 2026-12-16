// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import java.util.Set;

public interface ProxyFactory
{
    void postInstantiate(final String p0, final Class<?> p1, final Set<Class<?>> p2, final Method p3, final Method p4, final CompositeType p5) throws HibernateException;
    
    HibernateProxy getProxy(final Object p0, final SharedSessionContractImplementor p1) throws HibernateException;
}
