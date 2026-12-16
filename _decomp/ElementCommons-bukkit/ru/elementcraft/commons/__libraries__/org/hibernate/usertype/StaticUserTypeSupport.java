// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;

public class StaticUserTypeSupport<T> implements UserType<T>
{
    private final BasicJavaType<T> javaType;
    private final JdbcType jdbcType;
    private final MutabilityPlan<T> mutabilityPlan;
    private final BasicValueConverter<T, Object> valueConverter;
    private final ValueExtractor<Object> jdbcValueExtractor;
    private final ValueBinder<Object> jdbcValueBinder;
    
    public StaticUserTypeSupport(final BasicJavaType<T> javaType, final JdbcType jdbcType) {
        this((BasicJavaType<Object>)javaType, jdbcType, javaType.getMutabilityPlan());
    }
    
    public StaticUserTypeSupport(final BasicJavaType<T> javaType, final JdbcType jdbcType, final MutabilityPlan<T> mutabilityPlan) {
        this(javaType, jdbcType, mutabilityPlan, null);
    }
    
    public StaticUserTypeSupport(final BasicJavaType<T> javaType, final JdbcType jdbcType, final BasicValueConverter<T, Object> valueConverter) {
        this((BasicJavaType<Object>)javaType, jdbcType, javaType.getMutabilityPlan(), (BasicValueConverter<Object, Object>)valueConverter);
    }
    
    public StaticUserTypeSupport(final BasicJavaType<T> javaType, final JdbcType jdbcType, final MutabilityPlan<T> mutabilityPlan, final BasicValueConverter<T, Object> valueConverter) {
        this.javaType = javaType;
        this.jdbcType = jdbcType;
        this.mutabilityPlan = mutabilityPlan;
        this.valueConverter = valueConverter;
        this.jdbcValueExtractor = (ValueExtractor<Object>)jdbcType.getExtractor(javaType);
        this.jdbcValueBinder = (ValueBinder<Object>)jdbcType.getBinder(javaType);
    }
    
    public BasicJavaType<T> getJavaType() {
        return this.javaType;
    }
    
    @Override
    public JdbcType getJdbcType(final TypeConfiguration typeConfiguration) {
        return this.jdbcType;
    }
    
    public MutabilityPlan<T> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public BasicValueConverter<T, Object> getValueConverter() {
        return this.valueConverter;
    }
    
    public ValueExtractor<Object> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    public ValueBinder<Object> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public int getSqlType() {
        return this.jdbcType.getDdlTypeCode();
    }
    
    @Override
    public Class<T> returnedClass() {
        return this.javaType.getJavaTypeClass();
    }
    
    @Override
    public boolean equals(final T x, final T y) throws HibernateException {
        return this.javaType.areEqual(x, y);
    }
    
    @Override
    public int hashCode(final T x) throws HibernateException {
        return this.javaType.extractHashCode(x);
    }
    
    @Override
    public T nullSafeGet(final ResultSet rs, final int position, final SharedSessionContractImplementor session, final Object owner) throws SQLException {
        final Object extracted = this.jdbcValueExtractor.extract(rs, position, session);
        if (this.valueConverter != null) {
            return this.valueConverter.toDomainValue(extracted);
        }
        return (T)extracted;
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final T value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        Object valueToBind;
        if (this.valueConverter != null) {
            valueToBind = this.valueConverter.toRelationalValue(value);
        }
        else {
            valueToBind = value;
        }
        this.jdbcValueBinder.bind(st, valueToBind, index, session);
    }
    
    @Override
    public T deepCopy(final T value) throws HibernateException {
        return this.javaType.getMutabilityPlan().deepCopy(value);
    }
    
    @Override
    public boolean isMutable() {
        return this.javaType.getMutabilityPlan().isMutable();
    }
    
    @Override
    public Serializable disassemble(final T value) throws HibernateException {
        return this.javaType.getMutabilityPlan().disassemble(value, null);
    }
    
    @Override
    public T assemble(final Serializable cached, final Object owner) throws HibernateException {
        return this.javaType.getMutabilityPlan().assemble(cached, null);
    }
}
