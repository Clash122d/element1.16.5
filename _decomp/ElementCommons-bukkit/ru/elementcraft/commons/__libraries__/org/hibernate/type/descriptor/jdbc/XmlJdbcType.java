// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.PreparedStatement;
import java.sql.SQLXML;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.XmlHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class XmlJdbcType implements AggregateJdbcType
{
    public static final XmlJdbcType INSTANCE;
    private final EmbeddableMappingType embeddableMappingType;
    
    protected XmlJdbcType(final EmbeddableMappingType embeddableMappingType) {
        this.embeddableMappingType = embeddableMappingType;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2009;
    }
    
    @Override
    public String toString() {
        return "XmlJdbcType";
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return null;
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new XmlJdbcType(mappingType);
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return this.embeddableMappingType;
    }
    
    @Override
    public Object createJdbcValue(final Object domainValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        return XmlHelper.toString(this.embeddableMappingType, domainValue, options);
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        return XmlHelper.fromString(this.embeddableMappingType, (String)rawJdbcValue, false, options);
    }
    
    protected <X> String toString(final X value, final JavaType<X> javaType, final WrapperOptions options) {
        if (this.embeddableMappingType != null) {
            return XmlHelper.toString(this.embeddableMappingType, value, options);
        }
        return options.getSessionFactory().getFastSessionServices().getXmlFormatMapper().toString(value, javaType, options);
    }
    
    protected <X> X fromString(final String string, final JavaType<X> javaType, final WrapperOptions options) throws SQLException {
        if (this.embeddableMappingType != null) {
            return XmlHelper.fromString(this.embeddableMappingType, string, javaType.getJavaTypeClass() != Object[].class, options);
        }
        return options.getSessionFactory().getFastSessionServices().getXmlFormatMapper().fromString(string, javaType, options);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new XmlValueBinder<X>(javaType, this);
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getSQLXML(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getSQLXML(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getSQLXML(name), options);
            }
            
            private X getObject(final SQLXML sqlxml, final WrapperOptions options) throws SQLException {
                if (sqlxml == null) {
                    return null;
                }
                return ((XmlJdbcType)this.getJdbcType()).fromString(sqlxml.getString(), this.getJavaType(), options);
            }
        };
    }
    
    static {
        INSTANCE = new XmlJdbcType(null);
    }
    
    protected static class XmlValueBinder<X> extends BasicBinder<X>
    {
        public XmlValueBinder(final JavaType<X> javaType, final JdbcType jdbcType) {
            super(javaType, jdbcType);
        }
        
        @Override
        protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
            final String xml = ((XmlJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
            final SQLXML sqlxml = st.getConnection().createSQLXML();
            sqlxml.setString(xml);
            st.setSQLXML(index, sqlxml);
        }
        
        @Override
        protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
            final String xml = ((XmlJdbcType)this.getJdbcType()).toString(value, this.getJavaType(), options);
            final SQLXML sqlxml = st.getConnection().createSQLXML();
            sqlxml.setString(xml);
            st.setSQLXML(name, sqlxml);
        }
    }
}
