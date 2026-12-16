// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcBindingLogging;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcExtractingLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ProcedureParameterExtractionAware;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.lang.invoke.SerializedLambda;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.EnhancedUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class UserTypeSqlTypeAdapter<J> implements JdbcType
{
    private final UserType<J> userType;
    private final JavaType<J> jtd;
    private final ValueExtractor<J> valueExtractor;
    private final ValueBinder<J> valueBinder;
    
    public UserTypeSqlTypeAdapter(final UserType<J> userType, final JavaType<J> jtd, final TypeConfiguration typeConfiguration) {
        this.userType = userType;
        this.jtd = jtd;
        this.valueExtractor = new ValueExtractorImpl<J>(userType, jtd);
        this.valueBinder = new ValueBinderImpl<J>(userType, typeConfiguration);
    }
    
    @Override
    public String getFriendlyName() {
        return "UserTypeSqlTypeAdapter(" + this.userType;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.userType.getSqlType();
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        assert !(!this.jtd.getJavaTypeClass().isAssignableFrom(javaType.getJavaTypeClass()));
        return (ValueBinder<X>)this.valueBinder;
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        assert !(!javaType.getJavaTypeClass().isAssignableFrom(this.jtd.getJavaTypeClass()));
        return (ValueExtractor<X>)this.valueExtractor;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return (JavaType<T>)this.jtd;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        if (!(this.userType instanceof EnhancedUserType)) {
            throw new HibernateException(String.format("Could not create JdbcLiteralFormatter, UserType class [%s] did not implement %s", this.userType.getClass().getName(), EnhancedUserType.class.getName()));
        }
        final EnhancedUserType<T> type = (EnhancedUserType)this.userType;
        return (appender, value, dialect, wrapperOptions) -> appender.append(type.toSqlLiteral(value));
    }
    
    private static class ValueExtractorImpl<J> implements ValueExtractor<J>
    {
        private final UserType<J> userType;
        private final JavaType<J> javaType;
        
        public ValueExtractorImpl(final UserType<J> userType, final JavaType<J> javaType) {
            this.userType = userType;
            this.javaType = javaType;
        }
        
        @Override
        public J extract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
            final J extracted = this.userType.nullSafeGet(rs, paramIndex, options.getSession(), null);
            this.logExtracted(paramIndex, extracted);
            return extracted;
        }
        
        @Override
        public J extract(final CallableStatement statement, final int paramIndex, final WrapperOptions options) throws SQLException {
            if (this.userType instanceof ProcedureParameterExtractionAware) {
                final J extracted = (J)((ProcedureParameterExtractionAware)this.userType).extract(statement, paramIndex, options.getSession());
                this.logExtracted(paramIndex, extracted);
                return extracted;
            }
            throw new UnsupportedOperationException("UserType does not support reading CallableStatement parameter values: " + this.userType);
        }
        
        @Override
        public J extract(final CallableStatement statement, final String paramName, final WrapperOptions options) throws SQLException {
            if (this.userType instanceof ProcedureParameterExtractionAware) {
                final J extracted = (J)((ProcedureParameterExtractionAware)this.userType).extract(statement, paramName, options.getSession());
                this.logExtracted(paramName, extracted);
                return extracted;
            }
            throw new UnsupportedOperationException("UserType does not support reading CallableStatement parameter values: " + this.userType);
        }
        
        private void logExtracted(final int paramIndex, final J extracted) {
            if (!JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
                return;
            }
            if (extracted == null) {
                JdbcExtractingLogging.logNullExtracted(paramIndex, this.userType.getSqlType());
            }
            else {
                JdbcExtractingLogging.logExtracted(paramIndex, this.userType.getSqlType(), extracted);
            }
        }
        
        private void logExtracted(final String paramName, final J extracted) {
            if (!JdbcExtractingLogging.LOGGER.isTraceEnabled()) {
                return;
            }
            if (extracted == null) {
                JdbcExtractingLogging.logNullExtracted(paramName, this.userType.getSqlType());
            }
            else {
                JdbcExtractingLogging.logExtracted(paramName, this.userType.getSqlType(), extracted);
            }
        }
    }
    
    private static class ValueBinderImpl<J> implements ValueBinder<J>
    {
        private final UserType<J> userType;
        
        public ValueBinderImpl(final UserType<J> userType, final TypeConfiguration typeConfiguration) {
            this.userType = userType;
        }
        
        @Override
        public void bind(final PreparedStatement st, final J value, final int index, final WrapperOptions options) throws SQLException {
            if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
                if (value == null) {
                    JdbcBindingLogging.logNullBinding(index, this.userType.getSqlType());
                }
                else {
                    JdbcBindingLogging.logBinding(index, this.userType.getSqlType(), value);
                }
            }
            this.userType.nullSafeSet(st, value, index, options.getSession());
        }
        
        @Override
        public void bind(final CallableStatement st, final J value, final String name, final WrapperOptions options) throws SQLException {
            throw new UnsupportedOperationException("Using UserType for CallableStatement parameter binding not supported");
        }
    }
}
