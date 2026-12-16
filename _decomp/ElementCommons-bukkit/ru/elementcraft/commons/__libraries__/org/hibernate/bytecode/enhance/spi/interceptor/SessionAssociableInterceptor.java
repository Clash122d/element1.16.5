// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;

public interface SessionAssociableInterceptor extends PersistentAttributeInterceptor
{
    SharedSessionContractImplementor getLinkedSession();
    
    void setSession(final SharedSessionContractImplementor p0);
    
    void unsetSession();
    
    boolean allowLoadOutsideTransaction();
    
    String getSessionFactoryUuid();
}
