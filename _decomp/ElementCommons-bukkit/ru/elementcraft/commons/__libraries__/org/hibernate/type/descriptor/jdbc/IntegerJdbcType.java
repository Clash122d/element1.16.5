// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterNumericData;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class IntegerJdbcType implements JdbcType
{
    public static final IntegerJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 4;
    }
    
    @Override
    public String getFriendlyName() {
        return "INTEGER";
    }
    
    @Override
    public String toString() {
        return "IntegerTypeDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(Integer.class);
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterNumericData<T>(javaType, Integer.class);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return Integer.class;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setInt(index, javaType.unwrap(value, Integer.class, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setInt(name, javaType.unwrap(value, Integer.class, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return javaType.wrap(rs.getInt(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getInt(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return javaType.wrap(statement.getInt(name), options);
            }
        };
    }
    
    static {
        INSTANCE = new IntegerJdbcType();
    }
}
