// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.none;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BasicProxyFactory;

final class NoneBasicProxyFactory implements BasicProxyFactory
{
    private final Class superClassOrInterface;
    
    public NoneBasicProxyFactory(final Class superClassOrInterface) {
        this.superClassOrInterface = superClassOrInterface;
    }
    
    @Override
    public Object getProxy() {
        throw new HibernateException("NoneBasicProxyFactory is unable to generate a BasicProxy for type " + this.superClassOrInterface + ". Enable a different BytecodeProvider.");
    }
}
