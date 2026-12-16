// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.StringJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ClassJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AbstractType;

@Internal
@Deprecated(since = "6.2", forRemoval = true)
public class DiscriminatorType<T> extends AbstractType implements BasicType<T>
{
    private final BasicType<Object> underlyingType;
    private final Loadable persister;
    private final DiscriminatorConverter converter;
    
    public DiscriminatorType(final BasicType<?> underlyingType, final Loadable persister, final DiscriminatorConverter converter) {
        this.underlyingType = (BasicType<Object>)underlyingType;
        this.persister = persister;
        this.converter = converter;
    }
    
    public BasicType<?> getUnderlyingType() {
        return this.underlyingType;
    }
    
    @Override
    public DiscriminatorConverter getValueConverter() {
        return this.converter;
    }
    
    @Override
    public JavaType<?> getJdbcJavaType() {
        return this.underlyingType.getJdbcJavaType();
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return Class.class;
    }
    
    @Override
    public Class getJavaType() {
        return Class.class;
    }
    
    @Override
    public String getName() {
        return this.getClass().getName();
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public T extract(final CallableStatement statement, final int paramIndex, final SharedSessionContractImplementor session) throws SQLException {
        final Object discriminatorValue = this.underlyingType.extract(statement, paramIndex, session);
        return this.converter.toDomainValue(discriminatorValue);
    }
    
    @Override
    public T extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        final Object discriminatorValue = this.underlyingType.extract(statement, paramName, session);
        return this.converter.toDomainValue(discriminatorValue);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        this.nullSafeSet(st, value, index, session);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        final Object relationalValue = this.converter.toRelationalValue(value);
        this.underlyingType.nullSafeSet(st, relationalValue, index, session);
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return (value == null) ? "[null]" : value.toString();
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return value;
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) throws HibernateException {
        return original;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return (value == null) ? ArrayHelper.FALSE : ArrayHelper.TRUE;
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return Objects.equals(old, current);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.converter.toRelationalValue(value);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.underlyingType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return this.underlyingType.getSqlTypeCodes(mapping);
    }
    
    @Override
    public int getColumnSpan(final Mapping mapping) throws MappingException {
        return this.underlyingType.getColumnSpan(mapping);
    }
    
    @Override
    public boolean canDoExtraction() {
        return this.underlyingType.canDoExtraction();
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return (JavaType<T>)((this.persister.getRepresentationStrategy().getMode() == RepresentationMode.POJO) ? ClassJavaType.INSTANCE : StringJavaType.INSTANCE);
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return this.getExpressibleJavaType();
    }
    
    @Override
    public JavaType<T> getMappedJavaType() {
        return this.getExpressibleJavaType();
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.underlyingType.getJdbcType();
    }
    
    @Override
    public ValueExtractor<T> getJdbcValueExtractor() {
        return (ValueExtractor<T>)this.underlyingType.getJdbcValueExtractor();
    }
    
    @Override
    public ValueBinder<T> getJdbcValueBinder() {
        return (ValueBinder<T>)this.underlyingType.getJdbcValueBinder();
    }
    
    @Override
    public JdbcLiteralFormatter getJdbcLiteralFormatter() {
        return this.underlyingType.getJdbcLiteralFormatter();
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return ArrayHelper.EMPTY_STRING_ARRAY;
    }
}
