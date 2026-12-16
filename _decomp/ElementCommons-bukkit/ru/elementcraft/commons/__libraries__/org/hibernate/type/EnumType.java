// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.ResultSet;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Nationalized;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyEnumerated;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.LoggableUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.DynamicParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.EnhancedUserType;

@Deprecated(since = "6.2", forRemoval = true)
public class EnumType<T extends Enum<T>> implements EnhancedUserType<T>, DynamicParameterizedType, LoggableUserType, TypeConfigurationAware, Serializable
{
    private static final Logger LOG;
    public static final String ENUM = "enumClass";
    public static final String NAMED = "useNamed";
    public static final String TYPE = "type";
    private Class<T> enumClass;
    private boolean isOrdinal;
    private JdbcType jdbcType;
    private EnumJavaType<T> enumJavaType;
    private TypeConfiguration typeConfiguration;
    
    public Class<T> getEnumClass() {
        return this.enumClass;
    }
    
    @Override
    public JdbcType getJdbcType(final TypeConfiguration typeConfiguration) {
        return this.jdbcType;
    }
    
    @Override
    public void setParameterValues(final Properties parameters) {
        final ParameterType reader = (ParameterType)parameters.get("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType");
        if (parameters.containsKey("enumClass")) {
            final String enumClassName = (String)parameters.get("enumClass");
            try {
                this.enumClass = (Class<T>)ReflectHelper.classForName(enumClassName, this.getClass()).asSubclass(Enum.class);
            }
            catch (final ClassNotFoundException exception) {
                throw new HibernateException("Enum class not found: " + enumClassName, (Throwable)exception);
            }
        }
        else if (reader != null) {
            this.enumClass = (Class<T>)reader.getReturnedClass().asSubclass(Enum.class);
        }
        final JavaType<T> descriptor = this.typeConfiguration.getJavaTypeRegistry().getDescriptor(this.enumClass);
        this.enumJavaType = (EnumJavaType)descriptor;
        if (parameters.containsKey("type")) {
            final int jdbcTypeCode = Integer.parseInt((String)parameters.get("type"));
            this.jdbcType = this.typeConfiguration.getJdbcTypeRegistry().getDescriptor(jdbcTypeCode);
            this.isOrdinal = (this.jdbcType.isInteger() || this.jdbcType.getDefaultSqlTypeCode() == 6000 || this.jdbcType.getDefaultSqlTypeCode() == 6001);
        }
        else {
            final Long columnLength = (reader == null) ? null : reader.getColumnLengths()[0];
            LocalJdbcTypeIndicators indicators;
            if (parameters.containsKey("useNamed")) {
                indicators = new LocalJdbcTypeIndicators(ConfigurationHelper.getBoolean("useNamed", parameters) ? ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType.STRING : ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType.ORDINAL, false, columnLength);
            }
            else {
                indicators = new LocalJdbcTypeIndicators(this.getEnumType(reader), this.isNationalized(reader), columnLength);
            }
            this.jdbcType = descriptor.getRecommendedJdbcType(indicators);
            this.isOrdinal = (indicators.getEnumeratedType() != ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType.STRING);
        }
        if (EnumType.LOG.isDebugEnabled()) {
            EnumType.LOG.debugf("Using %s-based conversion for Enum %s", this.isOrdinal() ? "ORDINAL" : "NAMED", this.enumClass.getName());
        }
    }
    
    private ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType getEnumType(final ParameterType reader) {
        if (reader != null) {
            if (reader.isPrimaryKey()) {
                final MapKeyEnumerated enumAnn = this.getAnnotation(reader.getAnnotationsMethod(), MapKeyEnumerated.class);
                if (enumAnn != null) {
                    return enumAnn.value();
                }
            }
            final Enumerated enumAnn2 = this.getAnnotation(reader.getAnnotationsMethod(), Enumerated.class);
            if (enumAnn2 != null) {
                return enumAnn2.value();
            }
        }
        return ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType.ORDINAL;
    }
    
    private boolean isNationalized(final ParameterType reader) {
        return this.typeConfiguration.getCurrentBaseSqlTypeIndicators().isNationalized() || (reader != null && this.getAnnotation(reader.getAnnotationsMethod(), Nationalized.class) != null);
    }
    
    private <A extends Annotation> A getAnnotation(final Annotation[] annotations, final Class<A> annotationType) {
        for (final Annotation annotation : annotations) {
            if (annotationType.isInstance(annotation)) {
                return (A)annotation;
            }
        }
        return null;
    }
    
    @Override
    public int getSqlType() {
        this.verifyConfigured();
        return this.jdbcType.getJdbcTypeCode();
    }
    
    @Override
    public Class<T> returnedClass() {
        return this.enumClass;
    }
    
    @Override
    public boolean equals(final T x, final T y) throws HibernateException {
        return x == y;
    }
    
    @Override
    public int hashCode(final T x) throws HibernateException {
        return (x == null) ? 0 : x.hashCode();
    }
    
    @Override
    public T nullSafeGet(final ResultSet rs, final int position, final SharedSessionContractImplementor session, final Object owner) throws SQLException {
        this.verifyConfigured();
        return this.jdbcType.getExtractor(this.enumJavaType).extract(rs, position, session);
    }
    
    private void verifyConfigured() {
        if (this.enumJavaType == null) {
            throw new AssertionFailure("EnumType (" + this.enumClass.getName() + ") not properly, fully configured");
        }
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final T value, final int index, final SharedSessionContractImplementor session) throws HibernateException, SQLException {
        this.verifyConfigured();
        this.jdbcType.getBinder(this.enumJavaType).bind(st, value, index, session);
    }
    
    @Override
    public T deepCopy(final T value) throws HibernateException {
        return value;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public Serializable disassemble(final T value) throws HibernateException {
        return value;
    }
    
    @Override
    public T assemble(final Serializable cached, final Object owner) throws HibernateException {
        return (T)cached;
    }
    
    @Override
    public T replace(final T original, final T target, final Object owner) throws HibernateException {
        return original;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public void setTypeConfiguration(final TypeConfiguration typeConfiguration) {
        this.typeConfiguration = typeConfiguration;
    }
    
    @Override
    public String toSqlLiteral(final T value) {
        this.verifyConfigured();
        return this.isOrdinal() ? Integer.toString(value.ordinal()) : ("'" + value.name());
    }
    
    @Override
    public String toString(final T value) {
        this.verifyConfigured();
        return this.enumJavaType.toName(value);
    }
    
    @Override
    public T fromStringValue(final CharSequence sequence) {
        this.verifyConfigured();
        return this.enumJavaType.fromName(sequence.toString());
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) {
        this.verifyConfigured();
        return this.enumJavaType.extractLoggableRepresentation((T)value);
    }
    
    public boolean isOrdinal() {
        this.verifyConfigured();
        return this.isOrdinal;
    }
    
    static {
        LOG = CoreLogging.logger(EnumType.class);
    }
    
    private class LocalJdbcTypeIndicators implements JdbcTypeIndicators
    {
        private final ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType enumType;
        private final boolean nationalized;
        private final Long columnLength;
        
        private LocalJdbcTypeIndicators(final ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType enumType, final boolean nationalized, final Long columnLength) {
            this.enumType = enumType;
            this.nationalized = nationalized;
            this.columnLength = columnLength;
        }
        
        @Override
        public TypeConfiguration getTypeConfiguration() {
            return EnumType.this.typeConfiguration;
        }
        
        @Override
        public ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType getEnumeratedType() {
            return (this.enumType != null) ? this.enumType : EnumType.this.typeConfiguration.getCurrentBaseSqlTypeIndicators().getEnumeratedType();
        }
        
        @Override
        public boolean isNationalized() {
            return this.nationalized;
        }
        
        @Override
        public long getColumnLength() {
            return (this.columnLength == null) ? -1L : this.columnLength;
        }
        
        @Override
        public Dialect getDialect() {
            return EnumType.this.typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect();
        }
    }
}
