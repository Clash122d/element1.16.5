// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.SQLXML;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType;

public class DB2StructJdbcType implements StructJdbcType
{
    public static final DB2StructJdbcType INSTANCE;
    private final String structTypeName;
    private final EmbeddableMappingType embeddableMappingType;
    private final ValueExtractor<Object[]> objectArrayExtractor;
    
    private DB2StructJdbcType() {
        this(null, null);
    }
    
    public DB2StructJdbcType(final EmbeddableMappingType embeddableMappingType, final String structTypeName) {
        this.embeddableMappingType = embeddableMappingType;
        this.structTypeName = structTypeName;
        this.objectArrayExtractor = (ValueExtractor<Object[]>)this.createBasicExtractor(new UnknownBasicJavaType<Object>((Class<Object>)Object[].class));
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2009;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 2002;
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new DB2StructJdbcType(mappingType, sqlType);
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return this.embeddableMappingType;
    }
    
    @Override
    public String getStructTypeName() {
        return this.structTypeName;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        if (this.embeddableMappingType == null) {
            return typeConfiguration.getJavaTypeRegistry().getDescriptor(Object[].class);
        }
        return (JavaType<T>)this.embeddableMappingType.getMappedJavaType();
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setSQLXML(index, DB2StructJdbcType.this.createJdbcValue((Object)value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setSQLXML(name, DB2StructJdbcType.this.createJdbcValue((Object)value, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (javaType.getJavaTypeClass() == Object[].class) {
            return (ValueExtractor<X>)this.objectArrayExtractor;
        }
        return this.createBasicExtractor(javaType);
    }
    
    private <X> BasicExtractor<X> createBasicExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getValue(rs.getSQLXML(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getValue(statement.getSQLXML(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getValue(statement.getSQLXML(name), options);
            }
            
            private X getValue(final SQLXML object, final WrapperOptions options) throws SQLException {
                if (object == null) {
                    return null;
                }
                return XmlHelper.fromString(DB2StructJdbcType.this.embeddableMappingType, object.getString(), javaType.getJavaTypeClass() != Object[].class, options);
            }
        };
    }
    
    @Override
    public SQLXML createJdbcValue(final Object value, final WrapperOptions options) throws SQLException {
        final SQLXML sqlxml = options.getSession().getJdbcCoordinator().getLogicalConnection().getPhysicalConnection().createSQLXML();
        sqlxml.setString(XmlHelper.toString(this.embeddableMappingType, value, options));
        return sqlxml;
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        return XmlHelper.fromString(this.embeddableMappingType, (String)rawJdbcValue, false, options);
    }
    
    static {
        INSTANCE = new DB2StructJdbcType();
    }
}
