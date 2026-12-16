// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.nio.charset.StandardCharsets;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.JsonHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class OracleJsonBlobJdbcType implements AggregateJdbcType
{
    public static final OracleJsonBlobJdbcType INSTANCE;
    private final EmbeddableMappingType embeddableMappingType;
    
    protected OracleJsonBlobJdbcType(final EmbeddableMappingType embeddableMappingType) {
        this.embeddableMappingType = embeddableMappingType;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2004;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3001;
    }
    
    @Override
    public String toString() {
        return "JsonBlobJdbcType";
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return null;
    }
    
    @Override
    public String getCheckCondition(final String columnName, final JavaType<?> javaType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        return columnName + " is json";
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new OracleJsonBlobJdbcType(mappingType);
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return this.embeddableMappingType;
    }
    
    protected <X> X fromString(final String string, final JavaType<X> javaType, final WrapperOptions options) throws SQLException {
        if (this.embeddableMappingType != null) {
            return JsonHelper.fromString(this.embeddableMappingType, string, javaType.getJavaTypeClass() != Object[].class, options);
        }
        return options.getSessionFactory().getFastSessionServices().getJsonFormatMapper().fromString(string, javaType, options);
    }
    
    @Override
    public Object createJdbcValue(final Object domainValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        return JsonHelper.toString(this.embeddableMappingType, domainValue, options);
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        return JsonHelper.fromString(this.embeddableMappingType, (String)rawJdbcValue, false, options);
    }
    
    protected <X> String toString(final X value, final JavaType<X> javaType, final WrapperOptions options) {
        if (this.embeddableMappingType != null) {
            return JsonHelper.toString(this.embeddableMappingType, value, options);
        }
        return options.getSessionFactory().getFastSessionServices().getJsonFormatMapper().toString(value, javaType, options);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String json = OracleJsonBlobJdbcType.this.toString(value, this.getJavaType(), options);
                st.setBytes(index, json.getBytes(StandardCharsets.UTF_8));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String json = OracleJsonBlobJdbcType.this.toString(value, this.getJavaType(), options);
                st.setBytes(name, json.getBytes(StandardCharsets.UTF_8));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.fromString(rs.getBytes(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.fromString(statement.getBytes(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.fromString(statement.getBytes(name), options);
            }
            
            private X fromString(final byte[] json, final WrapperOptions options) throws SQLException {
                if (json == null) {
                    return null;
                }
                return OracleJsonBlobJdbcType.this.fromString(new String(json, StandardCharsets.UTF_8), this.getJavaType(), options);
            }
        };
    }
    
    static {
        INSTANCE = new OracleJsonBlobJdbcType(null);
    }
}
