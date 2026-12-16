// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class JsonAsStringJdbcType extends JsonJdbcType implements AdjustableJdbcType
{
    public static final JsonAsStringJdbcType VARCHAR_INSTANCE;
    public static final JsonAsStringJdbcType NVARCHAR_INSTANCE;
    public static final JsonAsStringJdbcType CLOB_INSTANCE;
    public static final JsonAsStringJdbcType NCLOB_INSTANCE;
    private final boolean nationalized;
    private final int ddlTypeCode;
    
    protected JsonAsStringJdbcType(final int ddlTypeCode, final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
        this.ddlTypeCode = ddlTypeCode;
        this.nationalized = (ddlTypeCode == 4002 || ddlTypeCode == 2011);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.nationalized ? -9 : 12;
    }
    
    @Override
    public int getDdlTypeCode() {
        return this.ddlTypeCode;
    }
    
    @Override
    public String toString() {
        return "JsonAsStringJdbcType";
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        if (this.getEmbeddableMappingType() == null) {
            if (this.needsLob(indicators)) {
                return indicators.isNationalized() ? JsonAsStringJdbcType.NCLOB_INSTANCE : JsonAsStringJdbcType.CLOB_INSTANCE;
            }
            return indicators.isNationalized() ? JsonAsStringJdbcType.NVARCHAR_INSTANCE : JsonAsStringJdbcType.VARCHAR_INSTANCE;
        }
        else {
            if (this.needsLob(indicators)) {
                return new JsonAsStringJdbcType(indicators.isNationalized() ? 2011 : 2005, this.getEmbeddableMappingType());
            }
            return new JsonAsStringJdbcType(indicators.isNationalized() ? 4002 : 4001, this.getEmbeddableMappingType());
        }
    }
    
    protected boolean needsLob(final JdbcTypeIndicators indicators) {
        final Dialect dialect = indicators.getDialect();
        final long length = indicators.getColumnLength();
        final long maxLength = indicators.isNationalized() ? dialect.getMaxNVarcharLength() : ((long)dialect.getMaxVarcharLength());
        if (length > maxLength) {
            return true;
        }
        final DdlTypeRegistry ddlTypeRegistry = indicators.getTypeConfiguration().getDdlTypeRegistry();
        final String typeName = ddlTypeRegistry.getTypeName(this.getDdlTypeCode(), dialect);
        return typeName.equals(ddlTypeRegistry.getTypeName(2005, dialect)) || typeName.equals(ddlTypeRegistry.getTypeName(2011, dialect));
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new JsonAsStringJdbcType(this.ddlTypeCode, mappingType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        if (this.nationalized) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    final String json = ((JsonAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                    if (options.getDialect().supportsNationalizedMethods()) {
                        st.setNString(index, json);
                    }
                    else {
                        st.setString(index, json);
                    }
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    final String json = ((JsonAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                    if (options.getDialect().supportsNationalizedMethods()) {
                        st.setNString(name, json);
                    }
                    else {
                        st.setString(name, json);
                    }
                }
            };
        }
        return super.getBinder(javaType);
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (this.nationalized) {
            return new BasicExtractor<X>(javaType, this) {
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return JsonAsStringJdbcType.this.fromString(rs.getNString(paramIndex), this.getJavaType(), options);
                    }
                    return JsonAsStringJdbcType.this.fromString(rs.getString(paramIndex), this.getJavaType(), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return JsonAsStringJdbcType.this.fromString(statement.getNString(index), this.getJavaType(), options);
                    }
                    return JsonAsStringJdbcType.this.fromString(statement.getString(index), this.getJavaType(), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return JsonAsStringJdbcType.this.fromString(statement.getNString(name), this.getJavaType(), options);
                    }
                    return JsonAsStringJdbcType.this.fromString(statement.getString(name), this.getJavaType(), options);
                }
            };
        }
        return super.getExtractor(javaType);
    }
    
    static {
        VARCHAR_INSTANCE = new JsonAsStringJdbcType(4001, null);
        NVARCHAR_INSTANCE = new JsonAsStringJdbcType(4002, null);
        CLOB_INSTANCE = new JsonAsStringJdbcType(2005, null);
        NCLOB_INSTANCE = new JsonAsStringJdbcType(2011, null);
    }
}
