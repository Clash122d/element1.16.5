// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.sql.CallableStatement;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.LoggableUserType;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.EnhancedUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.UserTypeSqlTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.UserTypeJavaTypeWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.UserTypeVersionJavaTypeWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserVersionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypedExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;

public class CustomType<J> extends AbstractType implements ConvertedBasicType<J>, ProcedureParameterNamedBinder<J>, ProcedureParameterExtractionAware<J>
{
    private final UserType<J> userType;
    private final String[] registrationKeys;
    private final String name;
    private final JavaType<J> mappedJavaType;
    private final JavaType<?> jdbcJavaType;
    private final JdbcType jdbcType;
    private final ValueExtractor<J> valueExtractor;
    private final ValueBinder<J> valueBinder;
    private final JdbcLiteralFormatter<J> jdbcLiteralFormatter;
    
    public CustomType(final UserType<J> userType, final TypeConfiguration typeConfiguration) throws MappingException {
        this(userType, ArrayHelper.EMPTY_STRING_ARRAY, typeConfiguration);
    }
    
    public CustomType(final UserType<J> userType, final String[] registrationKeys, final TypeConfiguration typeConfiguration) throws MappingException {
        this.userType = userType;
        this.name = userType.getClass().getName();
        if (userType instanceof JavaType) {
            this.mappedJavaType = (JavaType)userType;
        }
        else if (userType instanceof JavaTypedExpressible) {
            this.mappedJavaType = ((JavaTypedExpressible)userType).getExpressibleJavaType();
        }
        else if (userType instanceof UserVersionType) {
            this.mappedJavaType = new UserTypeVersionJavaTypeWrapper<J>((UserVersionType)userType);
        }
        else {
            this.mappedJavaType = new UserTypeJavaTypeWrapper<J>(userType);
        }
        final BasicValueConverter<J, Object> valueConverter = userType.getValueConverter();
        if (valueConverter != null) {
            this.jdbcType = userType.getJdbcType(typeConfiguration);
            this.jdbcJavaType = valueConverter.getRelationalJavaType();
            this.valueExtractor = this.jdbcType.getExtractor(this.jdbcJavaType);
            this.valueBinder = this.jdbcType.getBinder(this.jdbcJavaType);
            this.jdbcLiteralFormatter = this.jdbcType.getJdbcLiteralFormatter(this.jdbcJavaType);
        }
        else {
            this.jdbcType = new UserTypeSqlTypeAdapter<Object>(userType, this.mappedJavaType, typeConfiguration);
            this.jdbcJavaType = this.jdbcType.getJdbcRecommendedJavaTypeMapping(null, null, typeConfiguration);
            this.valueExtractor = this.jdbcType.getExtractor(this.mappedJavaType);
            this.valueBinder = this.jdbcType.getBinder(this.mappedJavaType);
            this.jdbcLiteralFormatter = ((userType instanceof EnhancedUserType) ? this.jdbcType.getJdbcLiteralFormatter(this.mappedJavaType) : null);
        }
        this.registrationKeys = registrationKeys;
    }
    
    public UserType<J> getUserType() {
        return this.userType;
    }
    
    @Override
    public ValueExtractor<J> getJdbcValueExtractor() {
        return this.valueExtractor;
    }
    
    @Override
    public ValueBinder<J> getJdbcValueBinder() {
        return this.valueBinder;
    }
    
    @Override
    public JdbcLiteralFormatter<J> getJdbcLiteralFormatter() {
        return this.jdbcLiteralFormatter;
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public int[] getSqlTypeCodes(final Mapping pi) {
        return new int[] { this.jdbcType.getDdlTypeCode() };
    }
    
    @Override
    public String[] getRegistrationKeys() {
        return this.registrationKeys;
    }
    
    @Override
    public int getColumnSpan(final Mapping session) {
        return 1;
    }
    
    @Override
    public Class<J> getReturnedClass() {
        return this.getUserType().returnedClass();
    }
    
    @Override
    public boolean isEqual(final Object x, final Object y) throws HibernateException {
        return this.getUserType().equals((J)x, (J)y);
    }
    
    @Override
    public int getHashCode(final Object x) {
        return this.getUserType().hashCode((J)x);
    }
    
    @Override
    public Object assemble(final Serializable cached, final SharedSessionContractImplementor session, final Object owner) {
        final J assembled = this.getUserType().assemble(cached, owner);
        if (assembled != null || cached == null) {
            return assembled;
        }
        final BasicValueConverter<J, Object> valueConverter = this.getUserType().getValueConverter();
        if (valueConverter == null) {
            return cached;
        }
        return valueConverter.toDomainValue(cached);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContractImplementor session, final Object owner) {
        return this.disassembleForCache(value);
    }
    
    @Override
    public Serializable disassemble(final Object value, final SessionFactoryImplementor sessionFactory) throws HibernateException {
        return this.disassembleForCache(value);
    }
    
    private Serializable disassembleForCache(final Object value) {
        final Serializable disassembled = this.getUserType().disassemble((J)value);
        if (disassembled != null) {
            return disassembled;
        }
        final BasicValueConverter<J, Object> valueConverter = this.getUserType().getValueConverter();
        if (valueConverter == null) {
            return disassembled;
        }
        return valueConverter.toRelationalValue((J)value);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        final BasicValueConverter<J, Object> valueConverter = this.getUserType().getValueConverter();
        if (valueConverter == null) {
            return value;
        }
        return valueConverter.toRelationalValue((J)value);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        final Serializable disassembled = this.getUserType().disassemble((J)value);
        if (disassembled == null) {
            CacheHelper.addBasicValueToCacheKey(cacheKey, value, this, session);
        }
        else {
            cacheKey.addValue(disassembled);
            if (value == null) {
                cacheKey.addHashCode(0);
            }
            else {
                cacheKey.addHashCode(this.getUserType().hashCode((J)value));
            }
        }
    }
    
    @Override
    public Object replace(final Object original, final Object target, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) throws HibernateException {
        return this.getUserType().replace((J)original, (J)target, owner);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final boolean[] settable, final SharedSessionContractImplementor session) throws SQLException {
        if (settable[0]) {
            this.getUserType().nullSafeSet(st, (J)value, index, session);
        }
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final Object value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        this.getUserType().nullSafeSet(st, (J)value, index, session);
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Object deepCopy(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        return this.getUserType().deepCopy((J)value);
    }
    
    @Override
    public boolean isMutable() {
        return this.getUserType().isMutable();
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        if (value == null) {
            return "null";
        }
        if (this.userType instanceof LoggableUserType) {
            return ((LoggableUserType)this.userType).toLoggableString(value, factory);
        }
        if (this.userType instanceof EnhancedUserType) {
            return ((EnhancedUserType)this.userType).toString(value);
        }
        return value.toString();
    }
    
    @Override
    public boolean[] toColumnNullness(final Object value, final Mapping mapping) {
        final boolean[] result = new boolean[this.getColumnSpan(mapping)];
        if (value != null) {
            Arrays.fill(result, true);
        }
        return result;
    }
    
    @Override
    public boolean isDirty(final Object old, final Object current, final boolean[] checkable, final SharedSessionContractImplementor session) throws HibernateException {
        return checkable[0] && this.isDirty(old, current, session);
    }
    
    @Override
    public boolean canDoSetting() {
        return this.getUserType() instanceof ProcedureParameterNamedBinder && ((ProcedureParameterNamedBinder)this.getUserType()).canDoSetting();
    }
    
    @Override
    public void nullSafeSet(final CallableStatement statement, final J value, final String name, final SharedSessionContractImplementor session) throws SQLException {
        if (this.canDoSetting()) {
            ((ProcedureParameterNamedBinder)this.getUserType()).nullSafeSet(statement, value, name, session);
            return;
        }
        throw new UnsupportedOperationException("Type [" + this.getUserType() + "] does support parameter binding by name");
    }
    
    @Override
    public boolean canDoExtraction() {
        return this.getUserType() instanceof ProcedureParameterExtractionAware && ((ProcedureParameterExtractionAware)this.getUserType()).canDoExtraction();
    }
    
    @Override
    public J extract(final CallableStatement statement, final int startIndex, final SharedSessionContractImplementor session) throws SQLException {
        if (this.canDoExtraction()) {
            return (J)((ProcedureParameterExtractionAware)this.getUserType()).extract(statement, startIndex, session);
        }
        throw new UnsupportedOperationException("Type [" + this.getUserType() + "] does support parameter value extraction");
    }
    
    @Override
    public J extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        if (this.canDoExtraction()) {
            return (J)((ProcedureParameterExtractionAware)this.getUserType()).extract(statement, paramName, session);
        }
        throw new UnsupportedOperationException("Type [" + this.getUserType() + "] does support parameter value extraction");
    }
    
    @Override
    public int hashCode() {
        return this.getUserType().hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof CustomType && this.getUserType().equals(((CustomType)obj).getUserType());
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.mappedJavaType.getJavaTypeClass();
    }
    
    @Override
    public JavaType<J> getMappedJavaType() {
        return this.mappedJavaType;
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.getMappedJavaType();
    }
    
    @Override
    public JavaType<J> getJavaTypeDescriptor() {
        return this.getMappedJavaType();
    }
    
    @Override
    public JavaType<?> getJdbcJavaType() {
        return this.jdbcJavaType;
    }
    
    @Override
    public BasicValueConverter<J, Object> getValueConverter() {
        return this.userType.getValueConverter();
    }
}
