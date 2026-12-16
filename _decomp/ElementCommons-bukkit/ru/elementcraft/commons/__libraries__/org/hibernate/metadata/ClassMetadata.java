// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metadata;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(since = "6.0")
public interface ClassMetadata
{
    String getEntityName();
    
    String getIdentifierPropertyName();
    
    String[] getPropertyNames();
    
    Type getIdentifierType();
    
    Type[] getPropertyTypes();
    
    Type getPropertyType(final String p0) throws HibernateException;
    
    boolean hasProxy();
    
    boolean isMutable();
    
    boolean isVersioned();
    
    int getVersionProperty();
    
    boolean[] getPropertyNullability();
    
    boolean[] getPropertyLaziness();
    
    boolean hasIdentifierProperty();
    
    boolean hasNaturalIdentifier();
    
    int[] getNaturalIdentifierProperties();
    
    boolean hasSubclasses();
    
    boolean isInherited();
    
    @Deprecated(since = "5.3")
    default Object[] getPropertyValuesToInsert(final Object entity, final Map<Object, Object> mergeMap, final SessionImplementor session) throws HibernateException {
        return this.getPropertyValuesToInsert(entity, mergeMap, (SharedSessionContractImplementor)session);
    }
    
    Object[] getPropertyValuesToInsert(final Object p0, final Map<Object, Object> p1, final SharedSessionContractImplementor p2) throws HibernateException;
    
    Class<?> getMappedClass();
    
    @Deprecated(since = "5.3")
    default Object instantiate(final Object id, final SessionImplementor session) {
        return this.instantiate(id, (SharedSessionContractImplementor)session);
    }
    
    Object instantiate(final Object p0, final SharedSessionContractImplementor p1);
    
    Object getPropertyValue(final Object p0, final String p1) throws HibernateException;
    
    Object[] getPropertyValues(final Object p0) throws HibernateException;
    
    void setPropertyValue(final Object p0, final String p1, final Object p2) throws HibernateException;
    
    void setPropertyValues(final Object p0, final Object[] p1) throws HibernateException;
    
    @Deprecated
    default Object getIdentifier(final Object object) throws HibernateException {
        return this.getIdentifier(object, null);
    }
    
    @Deprecated
    default Object getIdentifier(final Object entity, final SessionImplementor session) {
        return this.getIdentifier(entity, (SharedSessionContractImplementor)session);
    }
    
    Object getIdentifier(final Object p0, final SharedSessionContractImplementor p1);
    
    @Deprecated
    default void setIdentifier(final Object entity, final Object id, final SessionImplementor session) {
        this.setIdentifier(entity, id, (SharedSessionContractImplementor)session);
    }
    
    void setIdentifier(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
    
    boolean implementsLifecycle();
    
    Object getVersion(final Object p0) throws HibernateException;
}
