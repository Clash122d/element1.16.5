// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.UUID;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.UUIDJdbcType;

public class PostgreSQLUUIDJdbcType extends UUIDJdbcType
{
    public static final PostgreSQLUUIDJdbcType INSTANCE;
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, this.getJdbcType().getJdbcTypeCode(), "uuid");
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, this.getJdbcType().getJdbcTypeCode(), "uuid");
            }
            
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
    
    static {
        INSTANCE = new PostgreSQLUUIDJdbcType();
    }
}
