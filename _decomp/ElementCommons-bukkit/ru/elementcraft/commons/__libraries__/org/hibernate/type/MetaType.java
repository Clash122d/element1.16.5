// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

@Deprecated(since = "6.2", forRemoval = true)
public class MetaType extends AbstractType
{
    public static final String[] REGISTRATION_KEYS;
    private final Type baseType;
    private final Map<Object, String> discriminatorValuesToEntityNameMap;
    private final Map<String, Object> entityNameToDiscriminatorValueMap;
    
    public MetaType(final Map<Object, String> discriminatorValuesToEntityNameMap, final Type baseType) {
        this.baseType = baseType;
        this.discriminatorValuesToEntityNameMap = discriminatorValuesToEntityNameMap;
        this.entityNameToDiscriminatorValueMap = new HashMap<String, Object>();
        for (final Map.Entry<Object, String> entry : discriminatorValuesToEntityNameMap.entrySet()) {
            this.entityNameToDiscriminatorValueMap.put(entry.getValue(), entry.getKey());
        }
    }
    
    public Type getBaseType() {
        return this.baseType;
    }
    
    public String[] getRegistrationKeys() {
        return MetaType.REGISTRATION_KEYS;
    }
    
    public Map<Object, String> getDiscriminatorValuesToEntityNameMap() {
        return this.discriminatorValuesToEntityNameMap;
    }
    
    public Map<String, Object> getEntityNameToDiscriminatorValueMap() {
        return this.entityNameToDiscriminatorValueMap;
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return this.baseType.getSqlTypeCodes(mapping);
    }
    
    @Override
    public int getColumnSpan(final Mapping mapping) throws MappingException {
        return this.baseType.getColumnSpan(mapping);
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return String.class;
    }
    
    @Override
    public int compare(final Object x, final Object y, final SessionFactoryImplementor sessionFactory) {
        return this.compare(x, y);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        this.baseType.nullSafeSet(st, (value == null) ? null : this.entityNameToDiscriminatorValueMap.get(value), index, session);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        if (settable[0]) {
            this.nullSafeSet(st, value, index, session);
        }
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return this.toXMLString(value, factory);
    }
    
    public String toXMLString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return (String)value;
    }
    
    public Object fromXMLString(final String xml, final Mapping factory) throws HibernateException {
        return xml;
    }
    
    @Override
    public String getName() {
        return this.baseType.getName();
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return value;
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        return original;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return checkable[0] && this.isDirty(old, current, session);
    }
    
    static {
        REGISTRATION_KEYS = ArrayHelper.EMPTY_STRING_ARRAY;
    }
}
