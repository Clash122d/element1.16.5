// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import java.sql.CallableStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public abstract class AbstractStandardBasicType<T> implements BasicType<T>, ProcedureParameterExtractionAware<T>, ProcedureParameterNamedBinder<T>
{
    private final JdbcType jdbcType;
    private final JavaType<T> javaType;
    private final int[] sqlTypes;
    private final ValueBinder<T> jdbcValueBinder;
    private final ValueExtractor<T> jdbcValueExtractor;
    private final JdbcLiteralFormatter<T> jdbcLiteralFormatter;
    private final Type typeForEqualsHashCode;
    private final Class javaTypeClass;
    private final MutabilityPlan<T> mutabilityPlan;
    private final Comparator<T> javatypeComparator;
    
    public AbstractStandardBasicType(final JdbcType jdbcType, final JavaType<T> javaType) {
        this.jdbcType = jdbcType;
        this.sqlTypes = new int[] { jdbcType.getDdlTypeCode() };
        this.javaType = javaType;
        this.jdbcValueBinder = jdbcType.getBinder(javaType);
        this.jdbcValueExtractor = jdbcType.getExtractor(javaType);
        this.jdbcLiteralFormatter = jdbcType.getJdbcLiteralFormatter(javaType);
        this.javaTypeClass = javaType.getJavaTypeClass();
        this.mutabilityPlan = javaType.getMutabilityPlan();
        this.javatypeComparator = javaType.getComparator();
        this.typeForEqualsHashCode = (javaType.useObjectEqualsHashCode() ? null : this);
    }
    
    @Override
    public ValueExtractor<T> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    @Override
    public ValueBinder<T> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter<T> getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    public T fromString(final CharSequence string) {
        return this.javaType.fromString(string);
    }
    
    protected MutabilityPlan<T> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return (value == null) ? ArrayHelper.FALSE : ArrayHelper.TRUE;
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return this.registerUnderJavaType() ? new String[] { this.getName(), this.javaType.getTypeName() } : new String[] { this.getName() };
    }
    
    protected boolean registerUnderJavaType() {
        return false;
    }
    
    @Override
    public final JavaType<T> getJavaTypeDescriptor() {
        return this.javaType;
    }
    
    @Override
    public final JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public final Class getReturnedClass() {
        return this.javaTypeClass;
    }
    
    @Override
    public final int getColumnSpan(final Mapping mapping) throws MappingException {
        return 1;
    }
    
    @Override
    public final int[] getSqlTypeCodes(final Mapping mapping) throws MappingException {
        return this.sqlTypes;
    }
    
    @Override
    public final boolean isAssociationType() {
        return false;
    }
    
    @Override
    public final boolean isCollectionType() {
        return false;
    }
    
    @Override
    public final boolean isComponentType() {
        return false;
    }
    
    @Override
    public final boolean isEntityType() {
        return false;
    }
    
    @Override
    public final boolean isAnyType() {
        return false;
    }
    
    @Override
    public final boolean isSame(final Object x, final Object y) {
        return this.isEqual(x, y);
    }
    
    @Override
    public final boolean isEqual(final Object x, final Object y, final SessionFactoryImplementor factory) {
        return this.isEqual(x, y);
    }
    
    @Override
    public boolean isEqual(final Object one, final Object another) {
        if (one == another) {
            return true;
        }
        if (one == null || another == null) {
            return false;
        }
        if (this.typeForEqualsHashCode == null) {
            return one.equals(another);
        }
        return this.javaType.areEqual((T)one, (T)another);
    }
    
    @Override
    public int getHashCode(final Object x) {
        if (this.typeForEqualsHashCode == null) {
            return x.hashCode();
        }
        return this.javaType.extractHashCode((T)x);
    }
    
    @Override
    public final int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        return this.getHashCode(x);
    }
    
    @Override
    public Type getTypeForEqualsHashCode() {
        return this.typeForEqualsHashCode;
    }
    
    @Override
    public final int compare(final Object x, final Object y) {
        return this.javatypeComparator.compare((T)x, (T)y);
    }
    
    @Override
    public final boolean isDirty(final Object old, final Object current, final SharedSessionContractImplementor session) {
        return this.isDirty(old, current);
    }
    
    @Override
    public final boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return checkable[0] && this.isDirty(old, current);
    }
    
    protected final boolean isDirty(final Object old, final Object current) {
        return this.getMutabilityPlan() == MutableMutabilityPlan.INSTANCE || !this.isSame(old, current);
    }
    
    @Override
    public final boolean isModified(final Object oldHydratedState, final Object currentState, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return this.isDirty(oldHydratedState, currentState);
    }
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        this.nullSafeSet(st, value, index, (WrapperOptions)session);
    }
    
    protected void nullSafeSet(final PreparedStatement st, final T value, final int index, final WrapperOptions options) throws SQLException {
        this.getJdbcValueBinder().bind(st, value, index, options);
    }
    
    @Override
    public final String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(value)) {
            return "<uninitialized>";
        }
        return this.javaType.extractLoggableRepresentation((T)value);
    }
    
    @Override
    public final boolean isMutable() {
        return this.getMutabilityPlan().isMutable();
    }
    
    @Override
    public final Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return this.deepCopy(value);
    }
    
    protected final T deepCopy(final T value) {
        return this.getMutabilityPlan().deepCopy(value);
    }
    
    @Override
    public final Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().disassemble((T)value, session);
    }
    
    @Override
    public final Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().assemble(cached, session);
    }
    
    @Override
    public final void beforeAssemble(final Serializable cached, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public final Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        if (original == null && target == null) {
            return null;
        }
        return this.javaType.getReplacement((T)original, (T)target, session);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        return (ForeignKeyDirection.FROM_PARENT == foreignKeyDirection) ? this.javaType.getReplacement((T)original, (T)target, session) : target;
    }
    
    @Override
    public boolean canDoExtraction() {
        return true;
    }
    
    @Override
    public T extract(final CallableStatement statement, final int startIndex, final SharedSessionContractImplementor session) throws SQLException {
        return this.getJdbcValueExtractor().extract(statement, startIndex, session);
    }
    
    @Override
    public T extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        return this.getJdbcValueExtractor().extract(statement, paramName, session);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws SQLException {
    }
    
    @Override
    public void nullSafeSet(final CallableStatement st, final T value, final String name, final SharedSessionContractImplementor session) throws SQLException {
        this.nullSafeSet(st, value, name, (WrapperOptions)session);
    }
    
    protected final void nullSafeSet(final CallableStatement st, final Object value, final String name, final WrapperOptions options) throws SQLException {
        this.getJdbcValueBinder().bind(st, (T)value, name, options);
    }
    
    @Override
    public boolean canDoSetting() {
        return true;
    }
    
    @Override
    public CastType getCastType() {
        final JdbcType jdbcType = this.getJdbcType();
        final int jdbcTypeCode = jdbcType.getDdlTypeCode();
        switch (jdbcTypeCode) {
            case -7:
            case -6:
            case 4:
            case 5: {
                if (this.getJavaType() == Boolean.class) {
                    return CastType.INTEGER_BOOLEAN;
                }
                break;
            }
            case -15:
            case 1: {
                if (this.getJavaType() == Boolean.class) {
                    return CastType.YN_BOOLEAN;
                }
                break;
            }
            case 2014: {
                if (this.getJavaType() == ZonedDateTime.class) {
                    return CastType.ZONE_TIMESTAMP;
                }
                break;
            }
        }
        return jdbcType.getCastType();
    }
}
