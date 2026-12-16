// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class ObjectNullResolvingJdbcType extends ObjectJdbcType
{
    public static final ObjectNullResolvingJdbcType INSTANCE;
    
    public ObjectNullResolvingJdbcType(final int jdbcTypeCode) {
        super(jdbcTypeCode);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        if (Serializable.class.isAssignableFrom(javaType.getJavaTypeClass())) {
            return VarbinaryJdbcType.INSTANCE.getBinder(javaType);
        }
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
                st.setNull(index, st.getParameterMetaData().getParameterType(index));
            }
            
            @Override
            protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
                st.setNull(name, 2000);
            }
            
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, value, ObjectNullResolvingJdbcType.this.getJdbcTypeCode());
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, value, ObjectNullResolvingJdbcType.this.getJdbcTypeCode());
            }
        };
    }
    
    static {
        INSTANCE = new ObjectNullResolvingJdbcType(2000);
    }
}
