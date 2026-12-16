// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import org.postgresql.util.PGobject;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class PostgreSQLInetJdbcType implements JdbcType
{
    @Override
    public int getJdbcTypeCode() {
        return 1111;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3002;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return null;
    }
    
    protected <X> X fromString(final String string, final JavaType<X> javaType, final WrapperOptions options) {
        String host;
        if (string == null) {
            host = null;
        }
        else {
            final int slashIndex = string.lastIndexOf(47);
            if (slashIndex == -1) {
                host = string;
            }
            else {
                host = string.substring(0, slashIndex);
            }
        }
        return javaType.wrap(host, options);
    }
    
    protected <X> String toString(final X value, final JavaType<X> javaType, final WrapperOptions options) {
        return javaType.unwrap(value, String.class, options);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final String stringValue = PostgreSQLInetJdbcType.this.toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType("inet");
                holder.setValue(stringValue);
                st.setObject(index, holder);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final String stringValue = PostgreSQLInetJdbcType.this.toString(value, this.getJavaType(), options);
                final PGobject holder = new PGobject();
                holder.setType("inet");
                holder.setValue(stringValue);
                st.setObject(name, holder);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getObject(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(name), options);
            }
            
            private X getObject(final Object object, final WrapperOptions options) throws SQLException {
                if (object == null) {
                    return null;
                }
                return PostgreSQLInetJdbcType.this.fromString(object.toString(), this.getJavaType(), options);
            }
        };
    }
}
