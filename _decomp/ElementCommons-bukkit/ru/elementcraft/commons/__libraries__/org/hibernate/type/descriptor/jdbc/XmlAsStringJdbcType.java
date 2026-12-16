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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class XmlAsStringJdbcType extends XmlJdbcType implements AdjustableJdbcType
{
    public static final XmlAsStringJdbcType VARCHAR_INSTANCE;
    public static final XmlAsStringJdbcType NVARCHAR_INSTANCE;
    public static final XmlAsStringJdbcType CLOB_INSTANCE;
    public static final XmlAsStringJdbcType NCLOB_INSTANCE;
    private final boolean nationalized;
    private final int ddlTypeCode;
    
    public XmlAsStringJdbcType(final int ddlTypeCode, final EmbeddableMappingType embeddableMappingType) {
        super(embeddableMappingType);
        this.ddlTypeCode = ddlTypeCode;
        this.nationalized = (ddlTypeCode == 4002 || ddlTypeCode == 2011);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new XmlAsStringJdbcType(this.ddlTypeCode, mappingType);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.nationalized ? -9 : 12;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 2009;
    }
    
    @Override
    public int getDdlTypeCode() {
        return this.ddlTypeCode;
    }
    
    @Override
    public String toString() {
        return "XmlAsStringJdbcType";
    }
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        if (this.getEmbeddableMappingType() == null) {
            if (this.needsLob(indicators)) {
                return indicators.isNationalized() ? XmlAsStringJdbcType.NCLOB_INSTANCE : XmlAsStringJdbcType.CLOB_INSTANCE;
            }
            return indicators.isNationalized() ? XmlAsStringJdbcType.NVARCHAR_INSTANCE : XmlAsStringJdbcType.VARCHAR_INSTANCE;
        }
        else {
            if (this.needsLob(indicators)) {
                return new XmlAsStringJdbcType(indicators.isNationalized() ? 2011 : 2005, this.getEmbeddableMappingType());
            }
            return new XmlAsStringJdbcType(indicators.isNationalized() ? 4002 : 4001, this.getEmbeddableMappingType());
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
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        if (this.nationalized) {
            return new BasicBinder<X>(javaType, this) {
                @Override
                protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                    final String xml = ((XmlAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                    if (options.getDialect().supportsNationalizedMethods()) {
                        st.setNString(index, xml);
                    }
                    else {
                        st.setString(index, xml);
                    }
                }
                
                @Override
                protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                    final String xml = ((XmlAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                    if (options.getDialect().supportsNationalizedMethods()) {
                        st.setNString(name, xml);
                    }
                    else {
                        st.setString(name, xml);
                    }
                }
            };
        }
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String xml = ((XmlAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setString(index, xml);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String xml = ((XmlAsStringJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
                st.setString(name, xml);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (this.nationalized) {
            return new BasicExtractor<X>(javaType, this) {
                @Override
                protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return this.getObject(rs.getNString(paramIndex), options);
                    }
                    return this.getObject(rs.getString(paramIndex), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return this.getObject(statement.getNString(index), options);
                    }
                    return this.getObject(statement.getString(index), options);
                }
                
                @Override
                protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                    if (options.getDialect().supportsNationalizedMethods()) {
                        return this.getObject(statement.getNString(name), options);
                    }
                    return this.getObject(statement.getString(name), options);
                }
                
                private X getObject(final String xml, final WrapperOptions options) throws SQLException {
                    if (xml == null) {
                        return null;
                    }
                    return ((XmlAsStringJdbcType)this.getJdbcType()).fromString(xml, this.getJavaType(), options);
                }
            };
        }
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getString(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getString(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getString(name), options);
            }
            
            private X getObject(final String xml, final WrapperOptions options) throws SQLException {
                if (xml == null) {
                    return null;
                }
                return ((XmlAsStringJdbcType)this.getJdbcType()).fromString(xml, this.getJavaType(), options);
            }
        };
    }
    
    static {
        VARCHAR_INSTANCE = new XmlAsStringJdbcType(4001, null);
        NVARCHAR_INSTANCE = new XmlAsStringJdbcType(4002, null);
        CLOB_INSTANCE = new XmlAsStringJdbcType(2005, null);
        NCLOB_INSTANCE = new XmlAsStringJdbcType(2011, null);
    }
}
