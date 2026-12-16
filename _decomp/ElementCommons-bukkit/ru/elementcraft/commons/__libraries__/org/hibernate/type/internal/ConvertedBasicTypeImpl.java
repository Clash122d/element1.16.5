// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.YesNoConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.TrueFalseConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ProcedureParameterNamedBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ProcedureParameterExtractionAware;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AdjustableBasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ConvertedBasicType;

public class ConvertedBasicTypeImpl<J> implements ConvertedBasicType<J>, AdjustableBasicType<J>, ProcedureParameterExtractionAware<J>, ProcedureParameterNamedBinder<J>
{
    public static final String EXTERNALIZED_PREFIX = "convertedBasicType";
    public static final String[] NO_REG_KEYS;
    private static int count;
    private final String name;
    private final String description;
    private final BasicValueConverter<J, ?> converter;
    private final JdbcType jdbcType;
    private final int[] sqlTypes;
    private final ValueBinder<J> jdbcValueBinder;
    private final ValueExtractor<J> jdbcValueExtractor;
    private final JdbcLiteralFormatter<J> jdbcLiteralFormatter;
    
    public ConvertedBasicTypeImpl(final String name, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter) {
        this(name, String.format(Locale.ROOT, "%s@%s(%s,%s)", "convertedBasicType", ++ConvertedBasicTypeImpl.count, converter.getDomainJavaType().getJavaTypeClass().getName(), jdbcType.getDefaultSqlTypeCode()), jdbcType, converter);
    }
    
    public ConvertedBasicTypeImpl(final String name, final String description, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter) {
        this.name = name;
        this.description = description;
        this.converter = converter;
        this.jdbcType = jdbcType;
        this.sqlTypes = new int[] { jdbcType.getDdlTypeCode() };
        this.jdbcValueBinder = jdbcType.getBinder(converter.getRelationalJavaType());
        this.jdbcValueExtractor = jdbcType.getExtractor(converter.getRelationalJavaType());
        this.jdbcLiteralFormatter = jdbcType.getJdbcLiteralFormatter(converter.getRelationalJavaType());
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return ConvertedBasicTypeImpl.NO_REG_KEYS;
    }
    
    @Override
    public BasicValueConverter getValueConverter() {
        return this.converter;
    }
    
    @Override
    public ValueExtractor<J> getJdbcValueExtractor() {
        return this.jdbcValueExtractor;
    }
    
    @Override
    public ValueBinder<J> getJdbcValueBinder() {
        return this.jdbcValueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public JavaType<?> getJdbcJavaType() {
        return this.converter.getRelationalJavaType();
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        return (value == null) ? ArrayHelper.FALSE : ArrayHelper.TRUE;
    }
    
    @Override
    public final JavaType<J> getJavaTypeDescriptor() {
        return this.converter.getDomainJavaType();
    }
    
    @Override
    public final JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public final Class getReturnedClass() {
        return this.converter.getDomainJavaType().getJavaTypeClass();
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
        return this.converter.getDomainJavaType().areEqual((J)one, (J)another);
    }
    
    @Override
    public int getHashCode(final Object x) {
        return this.converter.getDomainJavaType().extractHashCode((J)x);
    }
    
    @Override
    public final int getHashCode(final Object x, final SessionFactoryImplementor factory) {
        return this.getHashCode(x);
    }
    
    @Override
    public final int compare(final Object x, final Object y) {
        return this.converter.getDomainJavaType().getComparator().compare((J)x, (J)y);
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
        return !this.isSame(old, current);
    }
    
    @Override
    public final boolean isModified(final Object oldHydratedState, final Object currentState, final boolean[] checkable, final SharedSessionContractImplementor session) {
        return this.isDirty(oldHydratedState, currentState);
    }
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        if (settable[0]) {
            this.nullSafeSet(st, value, index, session);
        }
    }
    
    @Override
    public void nullSafeSet(final CallableStatement st, final J value, final String name, final SharedSessionContractImplementor session) throws SQLException {
        final Object converted = this.converter.toRelationalValue(value);
        this.getJdbcValueBinder().bind(st, (J)converted, name, session);
    }
    
    @Override
    public final void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        final Object converted = this.converter.toRelationalValue((J)value);
        this.getJdbcValueBinder().bind(st, (J)converted, index, session);
    }
    
    @Override
    public final String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(value)) {
            return "<uninitialized>";
        }
        return this.converter.getDomainJavaType().extractLoggableRepresentation((J)value);
    }
    
    protected MutabilityPlan<J> getMutabilityPlan() {
        return this.converter.getDomainJavaType().getMutabilityPlan();
    }
    
    @Override
    public final boolean isMutable() {
        return this.getMutabilityPlan().isMutable();
    }
    
    @Override
    public final Object deepCopy(final Object value, final SessionFactoryImplementor factory) {
        return this.getMutabilityPlan().deepCopy((J)value);
    }
    
    @Override
    public final void beforeAssemble(final Serializable cached, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public final Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().assemble(cached, session);
    }
    
    @Override
    public final Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) throws HibernateException {
        return this.getMutabilityPlan().disassemble((J)value, session);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.converter.toRelationalValue((J)value);
    }
    
    @Override
    public final Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        if (original == null && target == null) {
            return null;
        }
        return this.converter.getDomainJavaType().getReplacement((J)original, (J)target, session);
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        return (ForeignKeyDirection.FROM_PARENT == foreignKeyDirection) ? this.converter.getDomainJavaType().getReplacement((J)original, (J)target, session) : target;
    }
    
    @Override
    public boolean canDoExtraction() {
        return true;
    }
    
    @Override
    public J extract(final CallableStatement statement, final int startIndex, final SharedSessionContractImplementor session) throws SQLException {
        return this.getValueConverter().toDomainValue(this.getJdbcValueExtractor().extract(statement, startIndex, session));
    }
    
    @Override
    public J extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        return this.getValueConverter().toDomainValue(this.getJdbcValueExtractor().extract(statement, paramName, session));
    }
    
    @Override
    public boolean canDoSetting() {
        return true;
    }
    
    @Override
    public CastType getCastType() {
        final JdbcType jdbcType = this.getJdbcType();
        final int jdbcTypeCode = jdbcType.getDefaultSqlTypeCode();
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
                    if (this.converter.getRelationalJavaType().getJavaType() == Character.class) {
                        if (this.converter instanceof TrueFalseConverter) {
                            return CastType.TF_BOOLEAN;
                        }
                        if (this.converter instanceof YesNoConverter) {
                            return CastType.YN_BOOLEAN;
                        }
                    }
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
    
    @Override
    public String toString() {
        return this.description;
    }
    
    static {
        NO_REG_KEYS = ArrayHelper.EMPTY_STRING_ARRAY;
    }
}
