// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.none;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BasicProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;

final class NoProxyFactoryFactory implements ProxyFactoryFactory
{
    @Override
    public ProxyFactory buildProxyFactory(final SessionFactoryImplementor sessionFactory) {
        return DisallowedProxyFactory.INSTANCE;
    }
    
    @Override
    public BasicProxyFactory buildBasicProxyFactory(final Class superClassOrInterface) {
        return new NoneBasicProxyFactory(superClassOrInterface);
    }
}
