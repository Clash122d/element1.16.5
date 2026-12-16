// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Map;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.io.Serializable;

@Internal
public interface Type extends Serializable
{
    boolean isAssociationType();
    
    boolean isCollectionType();
    
    boolean isEntityType();
    
    boolean isAnyType();
    
    boolean isComponentType();
    
    int getColumnSpan(final Mapping p0) throws MappingException;
    
    int[] getSqlTypeCodes(final Mapping p0) throws MappingException;
    
    Class<?> getReturnedClass();
    
    default String getReturnedClassName() {
        return this.getReturnedClass().getName();
    }
    
    boolean isSame(final Object p0, final Object p1) throws HibernateException;
    
    boolean isEqual(final Object p0, final Object p1) throws HibernateException;
    
    boolean isEqual(final Object p0, final Object p1, final SessionFactoryImplementor p2) throws HibernateException;
    
    int getHashCode(final Object p0) throws HibernateException;
    
    int getHashCode(final Object p0, final SessionFactoryImplementor p1) throws HibernateException;
    
    default Type getTypeForEqualsHashCode() {
        return this;
    }
    
    int compare(final Object p0, final Object p1);
    
    int compare(final Object p0, final Object p1, final SessionFactoryImplementor p2);
    
    boolean isDirty(final Object p0, final Object p1, final SharedSessionContractImplementor p2) throws HibernateException;
    
    boolean isDirty(final Object p0, final Object p1, final boolean[] p2, final SharedSessionContractImplementor p3) throws HibernateException;
    
    boolean isModified(final Object p0, final Object p1, final boolean[] p2, final SharedSessionContractImplementor p3) throws HibernateException;
    
    void nullSafeSet(final PreparedStatement p0, final Object p1, final int p2, final boolean[] p3, final SharedSessionContractImplementor p4) throws HibernateException, SQLException;
    
    void nullSafeSet(final PreparedStatement p0, final Object p1, final int p2, final SharedSessionContractImplementor p3) throws HibernateException, SQLException;
    
    String toLoggableString(final Object p0, final SessionFactoryImplementor p1) throws HibernateException;
    
    String getName();
    
    Object deepCopy(final Object p0, final SessionFactoryImplementor p1) throws HibernateException;
    
    boolean isMutable();
    
    default Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        return this.disassemble(value, null, null);
    }
    
    Serializable disassemble(final Object p0, final SharedSessionContractImplementor p1, final Object p2) throws HibernateException;
    
    Object assemble(final Serializable p0, final SharedSessionContractImplementor p1, final Object p2) throws HibernateException;
    
    @Deprecated(forRemoval = true, since = "6.6")
    void beforeAssemble(final Serializable p0, final SharedSessionContractImplementor p1);
    
    Object replace(final Object p0, final Object p1, final SharedSessionContractImplementor p2, final Object p3, final Map<Object, Object> p4) throws HibernateException;
    
    Object replace(final Object p0, final Object p1, final SharedSessionContractImplementor p2, final Object p3, final Map<Object, Object> p4, final ForeignKeyDirection p5) throws HibernateException;
    
    boolean[] toColumnNullness(final Object p0, final Mapping p1);
}
