// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.JdbcBindingLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;

public abstract class BasicBinder<J> implements ValueBinder<J>, Serializable
{
    private final JavaType<J> javaType;
    private final JdbcType jdbcType;
    
    public JavaType<J> getJavaType() {
        return this.javaType;
    }
    
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    public BasicBinder(final JavaType<J> javaType, final JdbcType jdbcType) {
        this.javaType = javaType;
        this.jdbcType = jdbcType;
    }
    
    @Override
    public final void bind(final PreparedStatement st, final J value, final int index, final WrapperOptions options) throws SQLException {
        if (value == null) {
            if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
                JdbcBindingLogging.logNullBinding(index, this.jdbcType.getDefaultSqlTypeCode());
            }
            this.doBindNull(st, index, options);
        }
        else {
            if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
                JdbcBindingLogging.logBinding(index, this.jdbcType.getDefaultSqlTypeCode(), this.getJavaType().extractLoggableRepresentation(value));
            }
            this.doBind(st, value, index, options);
        }
    }
    
    @Override
    public final void bind(final CallableStatement st, final J value, final String name, final WrapperOptions options) throws SQLException {
        if (value == null) {
            if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
                JdbcBindingLogging.logNullBinding(name, this.jdbcType.getDefaultSqlTypeCode());
            }
            this.doBindNull(st, name, options);
        }
        else {
            if (JdbcBindingLogging.LOGGER.isTraceEnabled()) {
                JdbcBindingLogging.logBinding(name, this.jdbcType.getDefaultSqlTypeCode(), this.getJavaType().extractLoggableRepresentation(value));
            }
            this.doBind(st, value, name, options);
        }
    }
    
    @Override
    public Object getBindValue(final J value, final WrapperOptions options) throws SQLException {
        final Class<?> preferredJavaTypeClass = this.jdbcType.getPreferredJavaTypeClass(options);
        return (preferredJavaTypeClass == null) ? value : this.getJavaType().unwrap(value, preferredJavaTypeClass, options);
    }
    
    protected void doBindNull(final PreparedStatement st, final int index, final WrapperOptions options) throws SQLException {
        st.setNull(index, this.jdbcType.getJdbcTypeCode());
    }
    
    protected void doBindNull(final CallableStatement st, final String name, final WrapperOptions options) throws SQLException {
        st.setNull(name, this.jdbcType.getJdbcTypeCode());
    }
    
    protected abstract void doBind(final PreparedStatement p0, final J p1, final int p2, final WrapperOptions p3) throws SQLException;
    
    protected abstract void doBind(final CallableStatement p0, final J p1, final String p2, final WrapperOptions p3) throws SQLException;
}
