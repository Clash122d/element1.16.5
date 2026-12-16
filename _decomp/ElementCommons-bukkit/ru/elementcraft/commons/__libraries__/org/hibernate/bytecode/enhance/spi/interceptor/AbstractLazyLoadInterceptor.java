// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public abstract class AbstractLazyLoadInterceptor extends AbstractInterceptor implements BytecodeLazyAttributeInterceptor
{
    public AbstractLazyLoadInterceptor(final String entityName) {
        super(entityName);
    }
    
    public AbstractLazyLoadInterceptor(final String entityName, final SharedSessionContractImplementor session) {
        super(entityName);
        this.setSession(session);
    }
}
