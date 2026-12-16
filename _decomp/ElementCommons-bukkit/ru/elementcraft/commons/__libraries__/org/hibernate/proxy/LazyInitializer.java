// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public interface LazyInitializer
{
    void initialize() throws HibernateException;
    
    default Object getInternalIdentifier() {
        return this.getIdentifier();
    }
    
    Object getIdentifier();
    
    void setIdentifier(final Object p0);
    
    String getEntityName();
    
    Class<?> getPersistentClass();
    
    boolean isUninitialized();
    
    Object getImplementation();
    
    Object getImplementation(final SharedSessionContractImplementor p0) throws HibernateException;
    
    void setImplementation(final Object p0);
    
    Class<?> getImplementationClass();
    
    String getImplementationEntityName();
    
    boolean isReadOnlySettingAvailable();
    
    boolean isReadOnly();
    
    void setReadOnly(final boolean p0);
    
    SharedSessionContractImplementor getSession();
    
    void setSession(final SharedSessionContractImplementor p0) throws HibernateException;
    
    void unsetSession();
    
    void setUnwrap(final boolean p0);
    
    boolean isUnwrap();
}
