// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface ProxyFactoryFactory extends Service
{
    ProxyFactory buildProxyFactory(final SessionFactoryImplementor p0);
    
    BasicProxyFactory buildBasicProxyFactory(final Class p0);
}
