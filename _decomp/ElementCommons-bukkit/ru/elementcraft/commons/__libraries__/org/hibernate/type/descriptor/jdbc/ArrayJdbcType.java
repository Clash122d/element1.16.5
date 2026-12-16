// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.StructAttributeValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.StructHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterArray;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ByteJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ByteArrayJavaType;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ParameterizedTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class ArrayJdbcType implements JdbcType
{
    private final JdbcType elementJdbcType;
    
    public ArrayJdbcType(final JdbcType elementJdbcType) {
        this.elementJdbcType = elementJdbcType;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2003;
    }
    
    public JdbcType getElementJdbcType() {
        return this.elementJdbcType;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        final JavaType<Object> elementJavaType = this.elementJdbcType.getJdbcRecommendedJavaTypeMapping(precision, scale, typeConfiguration);
        final JavaType<Object> javaType = typeConfiguration.getJavaTypeRegistry().resolveDescriptor(Array.newInstance(elementJavaType.getJavaTypeClass(), 0).getClass());
        if (javaType instanceof BasicPluralType) {
            return (JavaType<T>)javaType;
        }
        return (JavaType<T>)javaType.createJavaType(new ParameterizedTypeImpl(javaType.getJavaTypeClass(), new Type[0], null), typeConfiguration);
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaTypeDescriptor) {
        JavaType<T> elementJavaType;
        if (javaTypeDescriptor instanceof ByteArrayJavaType) {
            elementJavaType = (JavaType<T>)ByteJavaType.INSTANCE;
        }
        else {
            if (!(javaTypeDescriptor instanceof BasicPluralJavaType)) {
                throw new IllegalArgumentException("not a BasicPluralJavaType");
            }
            elementJavaType = ((BasicPluralJavaType)javaTypeDescriptor).getElementJavaType();
        }
        return new JdbcLiteralFormatterArray<T>(javaTypeDescriptor, this.elementJdbcType.getJdbcLiteralFormatter(elementJavaType));
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return Object[].class;
    }
    
    protected String getElementTypeName(final JavaType<?> javaType, final SharedSessionContractImplementor session) {
        if (this.elementJdbcType instanceof StructJdbcType) {
            return ((StructJdbcType)this.elementJdbcType).getStructTypeName();
        }
        JavaType<?> elementJavaType;
        if (javaType instanceof ByteArrayJavaType) {
            elementJavaType = ByteJavaType.INSTANCE;
        }
        else {
            elementJavaType = ((BasicPluralJavaType)javaType).getElementJavaType();
        }
        final Size size = session.getJdbcServices().getDialect().getSizeStrategy().resolveSize(this.elementJdbcType, elementJavaType, null, null, null);
        final DdlTypeRegistry ddlTypeRegistry = session.getTypeConfiguration().getDdlTypeRegistry();
        final String typeName = ddlTypeRegistry.getDescriptor(this.elementJdbcType.getDdlTypeCode()).getTypeName(size, new BasicTypeImpl<Object>(elementJavaType, this.elementJdbcType), ddlTypeRegistry);
        final int cutIndex = typeName.indexOf(40);
        if (cutIndex > 0) {
            return typeName.substring(0, cutIndex);
        }
        return typeName;
    }
    
    protected Object[] getArray(final BasicBinder<?> binder, final ValueBinder<Object> elementBinder, final Object value, final WrapperOptions options) throws SQLException {
        final JdbcType elementJdbcType = ((ArrayJdbcType)binder.getJdbcType()).getElementJdbcType();
        final JavaType<Object> javaType = (JavaType<Object>)binder.getJavaType();
        if (elementJdbcType instanceof AggregateJdbcType) {
            final Object[] domainObjects = javaType.unwrap(value, Object[].class, options);
            final Object[] objects = new Object[domainObjects.length];
            for (int i = 0; i < domainObjects.length; ++i) {
                objects[i] = elementBinder.getBindValue(domainObjects[i], options);
            }
            return objects;
        }
        final TypeConfiguration typeConfiguration = options.getSessionFactory().getTypeConfiguration();
        final JdbcType underlyingJdbcType = typeConfiguration.getJdbcTypeRegistry().getDescriptor(elementJdbcType.getDefaultSqlTypeCode());
        final Class<?> preferredJavaTypeClass = elementJdbcType.getPreferredJavaTypeClass(options);
        Class<?> elementJdbcJavaTypeClass;
        if (preferredJavaTypeClass == null) {
            elementJdbcJavaTypeClass = underlyingJdbcType.getJdbcRecommendedJavaTypeMapping(null, null, typeConfiguration).getJavaTypeClass();
        }
        else {
            elementJdbcJavaTypeClass = preferredJavaTypeClass;
        }
        final Class<Object[]> arrayClass = (Class<Object[]>)Array.newInstance(elementJdbcJavaTypeClass, 0).getClass();
        return javaType.unwrap(value, arrayClass, options);
    }
    
    protected <X> X getArray(final BasicExtractor<X> extractor, final java.sql.Array array, final WrapperOptions options) throws SQLException {
        if (array != null && this.getElementJdbcType() instanceof AggregateJdbcType) {
            final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)this.getElementJdbcType();
            final EmbeddableMappingType embeddableMappingType = aggregateJdbcType.getEmbeddableMappingType();
            final Object rawArray = array.getArray();
            final Object[] domainObjects = new Object[Array.getLength(rawArray)];
            for (int i = 0; i < domainObjects.length; ++i) {
                final Object[] aggregateRawValues = aggregateJdbcType.extractJdbcValues(Array.get(rawArray, i), options);
                final StructAttributeValues attributeValues = StructHelper.getAttributeValues(embeddableMappingType, aggregateRawValues, options);
                domainObjects[i] = StructHelper.instantiate(embeddableMappingType, attributeValues, options.getSessionFactory());
            }
            return extractor.getJavaType().wrap(domainObjects, options);
        }
        return extractor.getJavaType().wrap(array, options);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaTypeDescriptor) {
        final ValueBinder<Object> elementBinder = this.elementJdbcType.getBinder(((BasicPluralJavaType)javaTypeDescriptor).getElementJavaType());
        return new BasicBinder<X>(javaTypeDescriptor, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setArray(index, this.getArray(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final java.sql.Array arr = this.getArray(value, options);
                try {
                    st.setObject(name, arr, 2003);
                }
                catch (final SQLException ex) {
                    throw new HibernateException("JDBC driver does not support named parameters for setArray. Use positional.", ex);
                }
            }
            
            @Override
            public Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
                return ((ArrayJdbcType)this.getJdbcType()).getArray(this, elementBinder, value, options);
            }
            
            private java.sql.Array getArray(final X value, final WrapperOptions options) throws SQLException {
                final ArrayJdbcType arrayJdbcType = (ArrayJdbcType)this.getJdbcType();
                final Object[] objects = arrayJdbcType.getArray(this, elementBinder, value, options);
                final SharedSessionContractImplementor session = options.getSession();
                final String typeName = arrayJdbcType.getElementTypeName(this.getJavaType(), session);
                return session.getJdbcCoordinator().getLogicalConnection().getPhysicalConnection().createArrayOf(typeName, objects);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaTypeDescriptor) {
        return new BasicExtractor<X>(javaTypeDescriptor, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return ArrayJdbcType.this.getArray((BasicExtractor<X>)this, rs.getArray(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return ArrayJdbcType.this.getArray((BasicExtractor<X>)this, statement.getArray(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return ArrayJdbcType.this.getArray((BasicExtractor<X>)this, statement.getArray(name), options);
            }
        };
    }
    
    @Override
    public String getFriendlyName() {
        return "ARRAY";
    }
    
    @Override
    public String toString() {
        return "ArrayTypeDescriptor(" + this.getElementJdbcType().toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && this.getClass() == o.getClass() && this.getElementJdbcType().equals(((ArrayJdbcType)o).getElementJdbcType());
    }
    
    @Override
    public int hashCode() {
        return this.getJdbcTypeCode() + 31 * this.getElementJdbcType().hashCode();
    }
}
