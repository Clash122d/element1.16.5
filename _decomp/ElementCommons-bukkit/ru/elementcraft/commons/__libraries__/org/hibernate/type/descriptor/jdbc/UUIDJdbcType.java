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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterUUIDData;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;

public class UUIDJdbcType implements JdbcType
{
    public static final UUIDJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 1111;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3000;
    }
    
    @Override
    public String toString() {
        return "UUIDJdbcType";
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return UUID.class;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterUUIDData<T>(javaType);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, this.getJavaType().unwrap(value, UUID.class, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, this.getJavaType().unwrap(value, UUID.class, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap((Object)rs.getObject(paramIndex, (Class<X>)UUID.class), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap((Object)statement.getObject(index, (Class<X>)UUID.class), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap((Object)statement.getObject(name, (Class<X>)UUID.class), options);
            }
        };
    }
    
    static {
        INSTANCE = new UUIDJdbcType();
    }
}
