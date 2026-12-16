// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.BasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import oracle.jdbc.OracleConnection;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.SqlTypedJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ArrayJdbcType;

public class OracleArrayJdbcType extends ArrayJdbcType implements SqlTypedJdbcType
{
    private final String typeName;
    private final String upperTypeName;
    
    public OracleArrayJdbcType(final JdbcType elementJdbcType, final String typeName) {
        super(elementJdbcType);
        this.typeName = typeName;
        this.upperTypeName = ((typeName == null) ? null : typeName.toUpperCase(Locale.ROOT));
    }
    
    @Override
    public String getSqlTypeName() {
        return this.typeName;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaTypeDescriptor) {
        return null;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaTypeDescriptor) {
        final ValueBinder<Object> elementBinder = this.getElementJdbcType().getBinder(((BasicPluralJavaType)javaTypeDescriptor).getElementJavaType());
        return new BasicBinder<X>(javaTypeDescriptor, this) {
            private String typeName(final WrapperOptions options) {
                return (OracleArrayJdbcType.this.upperTypeName == null) ? OracleArrayJdbcType.getTypeName(options, (BasicPluralJavaType)this.getJavaType(), (ArrayJdbcType)this.getJdbcType()).toUpperCase(Locale.ROOT) : OracleArrayJdbcType.this.upperTypeName;
            }
            
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, 2003, this.typeName(options));
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, 2003, this.typeName(options));
            }
            
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setArray(index, this.getBindValue(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final Array arr = this.getBindValue(value, options);
                try {
                    st.setObject(name, arr, 2003);
                }
                catch (final SQLException ex) {
                    throw new HibernateException("JDBC driver does not support named parameters for setArray. Use positional.", ex);
                }
            }
            
            @Override
            public Array getBindValue(final X value, final WrapperOptions options) throws SQLException {
                final Object[] objects = ((OracleArrayJdbcType)this.getJdbcType()).getArray(this, elementBinder, value, options);
                final String arrayTypeName = this.typeName(options);
                final OracleConnection oracleConnection = options.getSession().getJdbcCoordinator().getLogicalConnection().getPhysicalConnection().unwrap(OracleConnection.class);
                try {
                    return oracleConnection.createOracleArray(arrayTypeName, (Object)objects);
                }
                catch (final Exception e) {
                    throw new HibernateException("Couldn't create a java.sql.Array", e);
                }
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaTypeDescriptor) {
        return new BasicExtractor<X>(javaTypeDescriptor, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return (X)ArrayJdbcType.this.getArray((BasicExtractor<Object>)this, rs.getArray(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return (X)ArrayJdbcType.this.getArray((BasicExtractor<Object>)this, statement.getArray(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return (X)ArrayJdbcType.this.getArray((BasicExtractor<Object>)this, statement.getArray(name), options);
            }
        };
    }
    
    static String getTypeName(final WrapperOptions options, final BasicPluralJavaType<?> containerJavaType, final ArrayJdbcType arrayJdbcType) {
        final Dialect dialect = options.getSessionFactory().getJdbcServices().getDialect();
        return getTypeName(containerJavaType.getElementJavaType(), arrayJdbcType.getElementJdbcType(), dialect);
    }
    
    static String getTypeName(final BasicType<?> elementType, final Dialect dialect) {
        final BasicValueConverter<?, ?> converter = elementType.getValueConverter();
        if (converter != null) {
            String simpleName;
            if (converter instanceof JpaAttributeConverter) {
                simpleName = ((JpaAttributeConverter)converter).getConverterJavaType().getJavaTypeClass().getSimpleName();
            }
            else {
                simpleName = converter.getClass().getSimpleName();
            }
            return dialect.getArrayTypeName(simpleName, null, null);
        }
        return getTypeName(elementType.getJavaTypeDescriptor(), elementType.getJdbcType(), dialect);
    }
    
    static String getTypeName(final JavaType<?> elementJavaType, final JdbcType elementJdbcType, final Dialect dialect) {
        String simpleName;
        if (elementJavaType.getJavaTypeClass().isArray()) {
            simpleName = dialect.getArrayTypeName(elementJavaType.getJavaTypeClass().getComponentType().getSimpleName(), null, null);
        }
        else if (elementJdbcType instanceof StructJdbcType) {
            simpleName = ((StructJdbcType)elementJdbcType).getStructTypeName();
        }
        else {
            final Class<?> preferredJavaTypeClass = elementJdbcType.getPreferredJavaTypeClass(null);
            if (preferredJavaTypeClass == elementJavaType.getJavaTypeClass()) {
                simpleName = elementJavaType.getJavaTypeClass().getSimpleName();
            }
            else if (preferredJavaTypeClass.isArray()) {
                simpleName = elementJavaType.getJavaTypeClass().getSimpleName() + dialect.getArrayTypeName(preferredJavaTypeClass.getComponentType().getSimpleName(), null, null);
            }
            else {
                simpleName = elementJavaType.getJavaTypeClass().getSimpleName() + preferredJavaTypeClass.getSimpleName();
            }
        }
        return dialect.getArrayTypeName(simpleName, null, null);
    }
    
    @Override
    public void addAuxiliaryDatabaseObjects(final JavaType<?> javaType, final Size columnSize, final Database database, final TypeConfiguration typeConfiguration) {
        final JdbcType elementJdbcType = this.getElementJdbcType();
        if (elementJdbcType instanceof StructJdbcType) {
            return;
        }
        final Dialect dialect = database.getDialect();
        final BasicPluralJavaType<?> pluralJavaType = (BasicPluralJavaType)javaType;
        final JavaType<?> elementJavaType = pluralJavaType.getElementJavaType();
        final String arrayTypeName = (this.typeName == null) ? getTypeName(elementJavaType, elementJdbcType, dialect) : this.typeName;
        final String elementType = typeConfiguration.getDdlTypeRegistry().getTypeName(elementJdbcType.getDdlTypeCode(), dialect.getSizeStrategy().resolveSize(elementJdbcType, elementJavaType, columnSize.getPrecision(), columnSize.getScale(), columnSize.getLength()), new BasicTypeImpl<Object>(elementJavaType, elementJdbcType));
        final UserDefinedArrayType userDefinedArrayType = database.getDefaultNamespace().createUserDefinedArrayType(Identifier.toIdentifier(arrayTypeName), name -> new UserDefinedArrayType("orm", database.getDefaultNamespace(), name));
        userDefinedArrayType.setArraySqlTypeCode(this.getDdlTypeCode());
        userDefinedArrayType.setElementTypeName(elementType);
        userDefinedArrayType.setElementSqlTypeCode(elementJdbcType.getDefaultSqlTypeCode());
        userDefinedArrayType.setArrayLength((columnSize.getArrayLength() == null) ? 127 : columnSize.getArrayLength());
    }
    
    @Override
    public void registerOutParameter(final CallableStatement callableStatement, final String name) throws SQLException {
        callableStatement.registerOutParameter(name, 2003, this.upperTypeName);
    }
    
    @Override
    public void registerOutParameter(final CallableStatement callableStatement, final int index) throws SQLException {
        callableStatement.registerOutParameter(index, 2003, this.upperTypeName);
    }
    
    @Override
    public String getExtraCreateTableInfo(final JavaType<?> javaType, final String columnName, final String tableName, final Database database) {
        return this.getElementJdbcType().getExtraCreateTableInfo(((BasicPluralJavaType)javaType).getElementJavaType(), columnName, tableName, database);
    }
    
    @Override
    public String getFriendlyName() {
        return this.typeName;
    }
    
    @Override
    public String toString() {
        return "OracleArrayTypeDescriptor(" + this.typeName;
    }
}
