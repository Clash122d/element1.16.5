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
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class ObjectJdbcType implements JdbcType
{
    public static final ObjectJdbcType INSTANCE;
    private final int jdbcTypeCode;
    
    public ObjectJdbcType(final int jdbcTypeCode) {
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    @Override
    public String toString() {
        return "ObjectTypeDescriptor(" + this.jdbcTypeCode;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        if (Serializable.class.isAssignableFrom(javaType.getJavaTypeClass())) {
            return VarbinaryJdbcType.INSTANCE.getBinder(javaType);
        }
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, value, ObjectJdbcType.this.jdbcTypeCode);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, value, ObjectJdbcType.this.jdbcTypeCode);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (Serializable.class.isAssignableFrom(javaType.getJavaTypeClass())) {
            return VarbinaryJdbcType.INSTANCE.getExtractor(javaType);
        }
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return (X)rs.getObject(paramIndex);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return (X)statement.getObject(index);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return (X)statement.getObject(name);
            }
        };
    }
    
    static {
        INSTANCE = new ObjectJdbcType(2000);
    }
}
