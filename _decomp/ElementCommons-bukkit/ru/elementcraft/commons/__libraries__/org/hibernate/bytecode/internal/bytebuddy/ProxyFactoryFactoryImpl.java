// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BasicProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy.ByteBuddyProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy.ByteBuddyProxyHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;

public class ProxyFactoryFactoryImpl implements ProxyFactoryFactory
{
    private final ByteBuddyState byteBuddyState;
    private final ByteBuddyProxyHelper byteBuddyProxyHelper;
    
    public ProxyFactoryFactoryImpl(final ByteBuddyState byteBuddyState, final ByteBuddyProxyHelper byteBuddyProxyHelper) {
        this.byteBuddyState = byteBuddyState;
        this.byteBuddyProxyHelper = byteBuddyProxyHelper;
    }
    
    @Override
    public ProxyFactory buildProxyFactory(final SessionFactoryImplementor sessionFactory) {
        return new ByteBuddyProxyFactory(this.byteBuddyProxyHelper);
    }
    
    @Override
    public BasicProxyFactory buildBasicProxyFactory(final Class superClassOrInterface) {
        if (superClassOrInterface.isInterface()) {
            return new BasicProxyFactoryImpl(null, superClassOrInterface, this.byteBuddyState);
        }
        return new BasicProxyFactoryImpl(superClassOrInterface, null, this.byteBuddyState);
    }
}
