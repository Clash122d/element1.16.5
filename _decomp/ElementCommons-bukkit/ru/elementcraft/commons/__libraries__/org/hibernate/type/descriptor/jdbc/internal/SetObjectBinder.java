// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;

public class SetObjectBinder<T> extends BasicBinder<T>
{
    private final Class<?> baseClass;
    private final int jdbcTypeCode;
    
    public SetObjectBinder(final JavaType<T> javaType, final JdbcType jdbcType, final Class<?> baseClass, final int jdbcTypeCode) {
        super(javaType, jdbcType);
        this.baseClass = baseClass;
        this.jdbcTypeCode = jdbcTypeCode;
    }
    
    @Override
    protected void doBind(final PreparedStatement st, final T value, final int index, final WrapperOptions options) throws SQLException {
        st.setObject(index, this.normalize(value, options), this.jdbcTypeCode);
    }
    
    protected Object normalize(final T value, final WrapperOptions options) {
        return this.getJavaType().unwrap(value, this.baseClass, options);
    }
    
    @Override
    protected void doBind(final CallableStatement st, final T value, final String name, final WrapperOptions options) throws SQLException {
        st.setObject(name, this.normalize(value, options), this.jdbcTypeCode);
    }
    
    @Override
    protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
        st.setNull(index, this.jdbcTypeCode);
    }
    
    @Override
    protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
        st.setNull(name, this.jdbcTypeCode);
    }
}
